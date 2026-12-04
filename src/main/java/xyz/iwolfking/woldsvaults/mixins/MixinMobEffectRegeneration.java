package xyz.iwolfking.woldsvaults.mixins;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.llamalad7.mixinextras.sugar.Local;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.LivingEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import xyz.iwolfking.woldsvaults.api.core.WoldLogger;
import xyz.iwolfking.woldsvaults.api.data.WoldConstants;
import xyz.iwolfking.woldsvaults.config.RegenerationConfig;
import xyz.iwolfking.woldsvaults.init.ModConfigs;

@Mixin(MobEffect.class)
public abstract class MixinMobEffectRegeneration {

    /**
     * A player's Regeneration above the level where vanilla heals every tick heals more per tick: each level past it
     * adds the Regeneration table's {@code healPerExtraLevel}.
     */
    @WrapOperation(method = "applyEffectTick", at = @At(value = "INVOKE", ordinal = 0,
            target = "Lnet/minecraft/world/entity/LivingEntity;heal(F)V"))
    private void woldsvaults$scaleRegenerationPastEveryTick(LivingEntity entity, float amount, Operation<Void> original,
                                                            @Local(argsOnly = true) int amplifier) {
        int extraLevels = amplifier - WoldConstants.REGENERATION_EVERY_TICK_AMPLIFIER;
        if ((Object) this != MobEffects.REGENERATION || extraLevels <= 0 || !(entity instanceof ServerPlayer)) {
            original.call(entity, amount);
            return;
        }
        RegenerationConfig table = ModConfigs.REGENERATION;
        if (table == null) {
            WoldLogger.errorOnce("regeneration_table_missing",
                    "The regeneration table is not loaded; Regeneration above level {} heals at the vanilla rate",
                    WoldConstants.REGENERATION_EVERY_TICK_AMPLIFIER + 1);
            original.call(entity, amount);
            return;
        }
        original.call(entity, amount + extraLevels * table.healPerExtraLevel);
    }
}
