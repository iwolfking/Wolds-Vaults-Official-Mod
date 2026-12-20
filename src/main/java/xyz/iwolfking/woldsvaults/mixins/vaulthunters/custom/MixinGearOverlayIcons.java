package xyz.iwolfking.woldsvaults.mixins.vaulthunters.custom;

import com.llamalad7.mixinextras.sugar.Local;
import iskallia.vault.client.gui.helper.GearOverlayIcons;
import iskallia.vault.gear.VaultGearState;
import iskallia.vault.gear.attribute.VaultGearModifier;
import iskallia.vault.gear.data.GearDataCache;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.ItemStack;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import xyz.iwolfking.woldsvaults.init.ModAffixCategories;
import xyz.iwolfking.woldsvaults.init.ModGearAttributes;

import java.util.List;

@Mixin(value = GearOverlayIcons.class, remap = false)
public class MixinGearOverlayIcons {
    @Inject(method = "of", at = @At("RETURN"))
    private static void addEtchedIcon(ItemStack stack, CallbackInfoReturnable<List<ResourceLocation>> cir, @Local(name = "cache") GearDataCache cache){
        if (cache.getState() == VaultGearState.UNIDENTIFIED && cache.hasAttribute(ModGearAttributes.IS_ETCHED)) {
            ResourceLocation icon = ModAffixCategories.ETCHING.getOverlayIcon();
            if (icon != null) {
                cir.getReturnValue().add(icon);
            }
        }
    }
}
