package xyz.iwolfking.woldsvaults.mixins.vaulthunters.custom;

import iskallia.vault.gear.attribute.type.VaultGearAttributeTypeMerger;
import iskallia.vault.gear.cloud.GearClouds;
import iskallia.vault.snapshot.AttributeSnapshotHelper;
import net.minecraft.world.entity.LivingEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(value = GearClouds.class, remap = false)
public class MixinGearClouds {
    @Inject(method = "getProcChanceBonus", at = @At("TAIL"), cancellable = true)
    private static void addEffectCloudBonusChance(LivingEntity entity, CallbackInfoReturnable<Float> cir) {
        float originalBonus = cir.getReturnValue();
        float increasedEffectCloudChance = AttributeSnapshotHelper.getInstance().getSnapshot(entity).getAttributeValue(xyz.iwolfking.woldsvaults.init.ModGearAttributes.INCREASED_EFFECT_CLOUD_CHANCE, VaultGearAttributeTypeMerger.floatSum());
        cir.setReturnValue(originalBonus + increasedEffectCloudChance);
    }
}
