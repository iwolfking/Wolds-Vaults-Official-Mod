package xyz.iwolfking.woldsvaults.mixins.vaulthunters.fixes;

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
    @Inject(method = "soundFor", at = @At("HEAD"), cancellable = true)
    private static void fixMythicSounds(VaultGearRarity rarity, CallbackInfoReturnable<SoundEvent> cir) {
        if(rarity.equals(ModVaultGearRarities.MYTHIC)) {
            cir.setReturnValue(ModSounds.IDENTIFY_OMEGA);
        }
    }

    @Inject(method = "pixelsFor", at = @At("HEAD"), cancellable = true)
    private static void fixMythixPixels(VaultGearRarity rarity, CallbackInfoReturnable<Integer> cir) {
        if(rarity.equals(ModVaultGearRarities.MYTHIC)) {
            cir.setReturnValue(16);
        }
    }
}
