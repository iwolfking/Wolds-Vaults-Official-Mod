package xyz.iwolfking.woldsvaults.mixins.vaulthunters.compat.lightmanscurrency;

import com.llamalad7.mixinextras.injector.ModifyReturnValue;
import com.llamalad7.mixinextras.sugar.Local;
import iskallia.vault.item.CoinPouchItem;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.gen.Invoker;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import xyz.iwolfking.woldsvaults.init.ModBlocks;

@Mixin(value = CoinPouchItem.class, remap = false)
public class MixinCoinPouchItem {

    @Unique
    private static final String PALLADIUM_KEY = "PalladiumStackSize";
    @Unique
    private static final String IRIDIUM_KEY = "IridiumStackSize";
    @Unique
    private static final int MAX_POUCH_STACK = 2147483582;

    @Invoker("contentsOf")
    static CompoundTag woldsvaults$contentsOf(ItemStack pouch) {
        throw new AssertionError();
    }

    @Invoker("readInventoryTag")
    static CompoundTag woldsvaults$readInventoryTag(ItemStack pouch) {
        throw new AssertionError();
    }

    @Inject(method = "getPouchSlotIndex", at = @At("HEAD"), cancellable = true)
    private static void woldsvaults$getExtraPouchSlotIndex(Item item, CallbackInfoReturnable<Integer> cir) {
        if (item == ModBlocks.VAULT_PALLADIUM_PILE.asItem()) {
            cir.setReturnValue(8);
        } else if (item == ModBlocks.VAULT_IRIDIUM_PILE.asItem()) {
            cir.setReturnValue(9);
        }
    }

    @ModifyReturnValue(method = "getContainedStacks", at = @At("RETURN"))
    private static ItemStack[] woldsvaults$appendExtraContainedStacks(
            ItemStack[] original,
            @Local(argsOnly = true) ItemStack pouch
    ) {
        CompoundTag invTag = woldsvaults$readInventoryTag(pouch);
        int palladium = invTag.getInt(PALLADIUM_KEY);
        int iridium = invTag.getInt(IRIDIUM_KEY);

        ItemStack[] expanded = new ItemStack[10];
        System.arraycopy(original, 0, expanded, 0, Math.min(original.length, 8));
        expanded[8] = new ItemStack(ModBlocks.VAULT_PALLADIUM_PILE, palladium);
        expanded[9] = new ItemStack(ModBlocks.VAULT_IRIDIUM_PILE, iridium);
        return expanded;
    }

    @ModifyReturnValue(method = "slotLimit", at = @At("RETURN"))
    private static int woldsvaults$extraSlotLimit(int original, @Local(argsOnly = true) int slot) {
        if (slot == 8) {
            return MAX_POUCH_STACK;
        } else if (slot == 9) {
            return MAX_POUCH_STACK / 9;
        }
        return original;
    }

    @ModifyReturnValue(method = "isEmptyPouch", at = @At("RETURN"))
    private static boolean woldsvaults$checkExtraSlotsEmpty(boolean original, @Local(argsOnly = true) ItemStack pouch) {
        if (!original) {
            return false;
        }
        CompoundTag invTag = woldsvaults$readInventoryTag(pouch);
        return invTag.getInt(PALLADIUM_KEY) == 0 && invTag.getInt(IRIDIUM_KEY) == 0;
    }

    @Inject(method = "writeContainedCount", at = @At("HEAD"), cancellable = true)
    private static void woldsvaults$writeExtraContainedCount(CompoundTag invTag, int slot, int count, CallbackInfo ci) {
        if (slot == 8 || slot == 9) {
            int clampedCount = Math.max(0, Math.min(slot == 8 ? MAX_POUCH_STACK : MAX_POUCH_STACK / 9, count));
            long currentTotalPalladium = (long) invTag.getInt(PALLADIUM_KEY) + (long) invTag.getInt(IRIDIUM_KEY) * 9L;
            long newTotalPalladium;

            if (slot == 8) {
                newTotalPalladium = clampedCount;
            } else {
                long remainderPalladium = currentTotalPalladium % 9L;
                newTotalPalladium = remainderPalladium + (long) clampedCount * 9L;
            }

            newTotalPalladium = Math.max(0L, Math.min((long) MAX_POUCH_STACK, newTotalPalladium));
            invTag.putInt(PALLADIUM_KEY, (int) newTotalPalladium);
            invTag.putInt(IRIDIUM_KEY, (int) (newTotalPalladium / 9L));
            ci.cancel();
        }
    }
}