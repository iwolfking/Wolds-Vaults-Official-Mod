package xyz.iwolfking.woldsvaults.mixins.vaulthunters.custom;

import iskallia.vault.block.entity.CrystalWorkbenchTileEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Constant;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyConstant;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import xyz.iwolfking.woldsvaults.init.ModItems;
import xyz.iwolfking.woldsvaults.items.GreedMedallionItem;
import xyz.iwolfking.woldsvaults.items.lib.IVaultCrystalModifier;

@Mixin(value = CrystalWorkbenchTileEntity.class, remap = false)
public class MixinCrystalWorkbenchTileEntity {
    @Unique
    private static final int MEDALLION_SLOT = 6;

    @Unique
    private ItemStack woldsvaults$medallionBeforeCraft = ItemStack.EMPTY;

    /** Grows the unique-ingredient inventory from six slots to seven, for the greed medallion. */
    @ModifyConstant(method = "<init>", constant = @Constant(intValue = 6))
    private int addMedallionSlot(int uniqueIngredientCount) {
        return uniqueIngredientCount + 1;
    }

    @Inject(method = "lambda$new$2", at = @At(value = "HEAD"), cancellable = true)
    private static void addAdditionalUniqueIngredients(Integer slot, ItemStack stack, CallbackInfoReturnable<Boolean> cir) {
        if(slot == 4) {
            cir.setReturnValue(stack.is(ModItems.LAYOUT_MANIPULATOR));
        }
        else if(slot == 5) {
            cir.setReturnValue(stack.getItem() instanceof IVaultCrystalModifier);
        }
        else if(slot == MEDALLION_SLOT) {
            cir.setReturnValue(stack.getItem() instanceof GreedMedallionItem);
        }
    }

    /** Records the medallion slot before a craft takes the workbench's ingredients. */
    @Inject(method = "consumeResources", at = @At("HEAD"))
    private void rememberMedallion(Player player, CallbackInfo ci) {
        this.woldsvaults$medallionBeforeCraft = this.woldsvaults$self().getUniqueIngredients().getItem(MEDALLION_SLOT).copy();
    }

    /** Puts the medallion back before the workbench recomputes its output: a medallion is never used up. */
    @Inject(method = "consumeResources", at = @At(value = "INVOKE",
            target = "Liskallia/vault/block/entity/CrystalWorkbenchTileEntity;updateExecutors()V"))
    private void keepMedallion(Player player, CallbackInfo ci) {
        if (this.woldsvaults$medallionBeforeCraft.getItem() instanceof GreedMedallionItem) {
            this.woldsvaults$self().getUniqueIngredients().setItem(MEDALLION_SLOT, this.woldsvaults$medallionBeforeCraft);
        }
        this.woldsvaults$medallionBeforeCraft = ItemStack.EMPTY;
    }

    @Unique
    private CrystalWorkbenchTileEntity woldsvaults$self() {
        return (CrystalWorkbenchTileEntity) (Object) this;
    }
}
