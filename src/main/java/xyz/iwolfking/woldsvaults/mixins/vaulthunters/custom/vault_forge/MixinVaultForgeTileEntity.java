package xyz.iwolfking.woldsvaults.mixins.vaulthunters.custom.vault_forge;

import iskallia.vault.block.entity.VaultForgeTileEntity;
import iskallia.vault.config.recipe.ForgeRecipeType;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyArg;
import xyz.iwolfking.woldsvaults.init.ModForgeRecipeTypes;

import java.util.Arrays;

@Mixin(value = VaultForgeTileEntity.class, remap = false)
public class MixinVaultForgeTileEntity {
    @ModifyArg(
        method = "<init>(Lnet/minecraft/core/BlockPos;Lnet/minecraft/world/level/block/state/BlockState;)V",
        at = @At(
            value = "INVOKE",
            target = "Liskallia/vault/block/entity/base/ForgeRecipeTileEntity;<init>(Lnet/minecraft/world/level/block/entity/BlockEntityType;Lnet/minecraft/core/BlockPos;Lnet/minecraft/world/level/block/state/BlockState;I[Liskallia/vault/config/recipe/ForgeRecipeType;)V"
        ),
        index = 4
    )
    private static ForgeRecipeType[] woldsVaults$addWeavingRecipeType(ForgeRecipeType[] types) {
        ForgeRecipeType[] expanded = Arrays.copyOf(types, types.length + 1);
        expanded[types.length] = ModForgeRecipeTypes.WEAVING;
        return expanded;
    }
}