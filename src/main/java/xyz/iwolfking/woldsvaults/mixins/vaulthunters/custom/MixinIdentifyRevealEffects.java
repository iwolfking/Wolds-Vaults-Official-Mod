package xyz.iwolfking.woldsvaults.mixins.vaulthunters.custom;

import iskallia.vault.client.gui.identify.IdentifyRevealEffects;
import iskallia.vault.gear.VaultGearRarity;
import iskallia.vault.init.ModSounds;
import net.minecraft.sounds.SoundEvent;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import xyz.iwolfking.woldsvaults.init.ModVaultGearRarities;

@Mixin(value = IdentifyRevealEffects.class, remap = false)
public class MixinIdentifyRevealEffects {
    @Inject(method = "pixelsFor", at = @At("HEAD"), cancellable = true)
    private static void pixelsForMythic(VaultGearRarity rarity, CallbackInfoReturnable<Integer> cir){
        if (rarity == ModVaultGearRarities.MYTHIC) {
            cir.setReturnValue(10);
        }
    }

    @Inject(method = "soundFor", at = @At("HEAD"), cancellable = true)
    private static void soundForMythic(VaultGearRarity rarity, CallbackInfoReturnable<SoundEvent> cir){
        if (rarity == ModVaultGearRarities.MYTHIC) {
            cir.setReturnValue(ModSounds.IDENTIFY_OMEGA);
        }
    }
}
