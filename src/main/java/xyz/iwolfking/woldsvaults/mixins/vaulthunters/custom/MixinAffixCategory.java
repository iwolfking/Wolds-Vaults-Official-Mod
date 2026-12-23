package xyz.iwolfking.woldsvaults.mixins.vaulthunters.custom;

import iskallia.vault.gear.attribute.VaultGearModifier;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(value = VaultGearModifier.AffixCategory.class, remap = false)
public class MixinAffixCategory {
    @Inject(method = "canBeModified", at = @At("HEAD"))
    private void makeUnusualUnmodifiable(CallbackInfoReturnable<Boolean> cir){

    }
}
