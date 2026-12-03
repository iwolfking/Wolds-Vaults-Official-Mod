package xyz.iwolfking.woldsvaults.api.util;

import gaia.entity.AbstractGaiaEntity;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import xyz.iwolfking.woldsvaults.api.core.WoldLogger;
import xyz.iwolfking.woldsvaults.events.HyperVaultEvents;

public class MaxHealthDamageHelper {

    /** The share of maximum health damage a target outside {@link HealthDamageBudget#covers} takes. */
    public static float getDamageReductionForType(LivingEntity target) {
        if(target instanceof AbstractGaiaEntity) {
            return 0.75F;
        }
        else {
            return 1.0F;
        }
    }


    public static void applyBleedDamage(MobEffectInstance instance, LivingEntity entity, Entity source) {
        if(entity.level.isClientSide || (source != null && source.level.isClientSide)) {
            return;
        }

        float raw = entity.getMaxHealth() * instance.getAmplifier() * 0.025F;
        float healthReduction = HealthDamageBudget.covers(entity)
                ? HealthDamageBudget.spend(entity, raw)
                : Math.max(raw * getDamageReductionForType(entity), instance.getAmplifier() + 1);

        if (!Float.isFinite(healthReduction) && HyperVaultEvents.isInHyperVault(entity)) {
            WoldLogger.error("HYPER NaN-guard: skipped a non-finite Bleed tick on {} (max health {}).",
                    entity.getType().getRegistryName(), entity.getMaxHealth());
            return;
        }

        entity.setHealth(entity.getHealth() - healthReduction);
        if (entity.isDeadOrDying()) {
            try {
                if(source instanceof Player player) {
                    entity.die(DamageSource.playerAttack(player));
                }
                else {
                    entity.die(DamageSource.MAGIC);
                }
            }
            catch (Exception e) {
                WoldLogger.error("Bleed death handling threw for {} at {}; the entity is left at zero health with death processing incomplete.", entity.getType().getRegistryName(), entity.blockPosition(), e);
            }
        }
    }

    public static float applyScaledMaxHealthDamageBonus(LivingEntity target, float original, float maxHealthPercent) {
        float raw = target.getMaxHealth() * maxHealthPercent;
        float bonus = HealthDamageBudget.covers(target)
                ? HealthDamageBudget.spend(target, raw)
                : raw * getDamageReductionForType(target);
        float result = original + bonus;
        if (!Float.isFinite(result) && HyperVaultEvents.isInHyperVault(target)) {
            WoldLogger.error("HYPER NaN-guard: non-finite reaving bonus against {} dropped (max health {}).",
                    target.getType().getRegistryName(), target.getMaxHealth());
            return Float.isFinite(original) ? original : 0.0F;
        }

        return result;
    }
}
