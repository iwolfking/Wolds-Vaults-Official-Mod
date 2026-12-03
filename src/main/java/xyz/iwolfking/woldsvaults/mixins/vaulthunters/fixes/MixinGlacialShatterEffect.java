package xyz.iwolfking.woldsvaults.mixins.vaulthunters.fixes;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import iskallia.vault.effect.GlacialShatterEffect;
import iskallia.vault.event.ActiveFlags;
import iskallia.vault.event.ActiveFlagsCheck;
import iskallia.vault.init.ModEffects;
import iskallia.vault.util.ServerScheduler;
import iskallia.vault.util.damage.AttackScaleHelper;
import iskallia.vault.util.damage.CritHelper;
import net.minecraft.core.particles.BlockParticleOption;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.level.block.Blocks;
import net.minecraftforge.event.entity.living.LivingHurtEvent;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Overwrite;
import org.spongepowered.asm.mixin.injection.At;
import xyz.iwolfking.woldsvaults.api.util.HealthDamageBudget;
import xyz.iwolfking.woldsvaults.events.WoldActiveFlags;
import xyz.iwolfking.woldsvaults.spellcraft.scope.ChainScope;

@Mixin(value = GlacialShatterEffect.class, remap = false)
public class MixinGlacialShatterEffect {
    /**
     * @author iwolfking
     * @reason Make Glacial Shatter do 1/4 of Boss health
     */
    @Overwrite
    public static void on(LivingHurtEvent event) {
        if (ChainScope.active()) {
            return;
        }
        if (event.getEntity() instanceof Mob mob) {
            if (ActiveFlags.IS_AOE_ATTACKING.isSet()
            || ActiveFlags.IS_TOTEM_ATTACKING.isSet()
            || ActiveFlags.IS_CHARMED_ATTACKING.isSet()
            || ActiveFlags.IS_DOT_ATTACKING.isSet()
            || ActiveFlags.IS_REFLECT_ATTACKING.isSet()
            || ActiveFlags.IS_EFFECT_ATTACKING.isSet()
            || WoldActiveFlags.IS_LIGHTNING_FIEND_ATTACKING.isSet()) {
                return;
            }

            if (event.getSource().getEntity() instanceof ServerPlayer player) {
                if (ActiveFlagsCheck.checkIfFullSwingAttack() && !ActiveFlags.IS_CHAINING_ATTACKING.isSet()) {
                    if (CritHelper.getCrit(player) || AttackScaleHelper.getLastAttackScale(player) < 1.0F) {
                        return;
                    }
                }

                MobEffectInstance effectInstance = mob.getEffect(ModEffects.GLACIAL_SHATTER);
                if (effectInstance != null) {
                    ServerScheduler.INSTANCE.schedule(1, () -> {
                        Entity entity = event.getEntity();
                        if (event.getEntity() != null) {
                            BlockParticleOption particle = new BlockParticleOption(ParticleTypes.BLOCK, Blocks.PACKED_ICE.defaultBlockState());
                            ((ServerLevel) event.getEntity().getLevel()).sendParticles(particle, entity.position().x, entity.position().y + mob.getBbHeight() / 2.0F, entity.position().z, 200, mob.getBbWidth() / 2.0F, mob.getBbHeight() / 2.0F, mob.getBbWidth() / 2.0F, 1.5);
                            event.getEntity().getLevel().playSound(null, event.getEntity(), SoundEvents.GLASS_BREAK, SoundSource.BLOCKS, 1.0F, 0.75F);
                            if (HealthDamageBudget.covers(mob)) {
                                ActiveFlags.IS_GLACIAL_SHATTER_ATTACKING.runIfNotSet(() -> {
                                    woldsvaults$budgetedShatter(player, mob);
                                });
                                if (event.getEntity().isAlive()) {
                                    event.getEntityLiving().removeEffect(ModEffects.GLACIAL_SHATTER);
                                }
                            } else {
                                ActiveFlags.IS_GLACIAL_SHATTER_ATTACKING.runIfNotSet(() -> {
                                    event.getEntity().hurt(DamageSource.playerAttack(player), ((Mob) event.getEntity()).getMaxHealth() * 1.5F);
                                });
                            }

                        }
                    });
                }
            }

        }
    }

    @WrapOperation(method = {"lambda$trigger$0", "lambda$trigger$1"}, at = @At(value = "INVOKE", target = "Lnet/minecraft/world/entity/Mob;hurt(Lnet/minecraft/world/damagesource/DamageSource;F)Z", remap = true))
    private static boolean woldsvaults$budgetTriggeredShatter(Mob mob, DamageSource source, float amount, Operation<Boolean> original) {
        if (HealthDamageBudget.covers(mob) && source.getEntity() instanceof LivingEntity attacker) {
            woldsvaults$budgetedShatter(attacker, mob);
            return true;
        }
        return original.call(mob, source, amount);
    }

    /** Deals a shatter to a boss or elite: a quarter of its maximum health, drawn from its health damage budget. */
    private static void woldsvaults$budgetedShatter(LivingEntity attacker, Mob mob) {
        HealthDamageBudget.deal(attacker, mob, mob.getMaxHealth() * 0.25F);
    }
}
