package xyz.iwolfking.woldsvaults.mixins.vaulthunters.custom.vault_forge;

import iskallia.vault.config.recipe.ForgeRecipeType;
import iskallia.vault.container.VaultForgeContainer;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import xyz.iwolfking.woldsvaults.client.init.ModVaultForgeTabs;
import xyz.iwolfking.woldsvaults.init.ModForgeRecipeTypes;

@Mixin(targets = "iskallia.vault.client.gui.screen.block.forge.ForgeStock", remap = false)
public class MixinForgeStock {
    @Inject(method = "tabOf", at = @At("HEAD"), cancellable = true)
    private static void woldsVaults$mapWeavingTab(ForgeRecipeType type, CallbackInfoReturnable<VaultForgeContainer.Tab> cir) {
        if (type == ModForgeRecipeTypes.WEAVING) {
            cir.setReturnValue(ModVaultForgeTabs.WEAVING);
        }
    }
}