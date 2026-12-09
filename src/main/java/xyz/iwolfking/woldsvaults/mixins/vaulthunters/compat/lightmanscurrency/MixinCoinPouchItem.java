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
    private static final String TOTAL_COIN_VALUE_KEY = "TotalCoinValue";
    @Unique
    private static final String PALLADIUM_KEY = "PalladiumStackSize";
    @Unique
    private static final String IRIDIUM_KEY = "IridiumStackSize";
    @Unique
    private static final int MAX_INT_STACK = 2147483582;

    @Invoker("readInventoryTag")
    static CompoundTag woldsvaults$readInventoryTag(ItemStack pouch) {
        throw new AssertionError();
    }

    @Unique
    private static long woldsvaults$multiplierForSlot(int slot) {
        return switch (slot) {
            case 0 -> 1L;
            case 1 -> 9L;
            case 2 -> 81L;
            case 3 -> 729L;
            case 8 -> 6561L;
            case 9 -> 59049L;
            default -> 0L;
        };
    }

    @Unique
    private static long woldsvaults$getTotalBronze(CompoundTag invTag) {
        if (invTag.contains(TOTAL_COIN_VALUE_KEY)) {
            return Math.max(0L, invTag.getLong(TOTAL_COIN_VALUE_KEY));
        }

        long bronze = Math.max(0L, invTag.getInt("BronzeStackSize"));
        long palladium = Math.max(0L, invTag.getInt(PALLADIUM_KEY));
        long iridium = Math.max(0L, invTag.getInt(IRIDIUM_KEY));
        return bronze + palladium * 6561L + iridium * 59049L;
    }

    @Unique
    private static void woldsvaults$writeAllCoinTiers(CompoundTag invTag, long totalBronze) {
        long clampedTotal = Math.max(0L, totalBronze);
        invTag.putLong(TOTAL_COIN_VALUE_KEY, clampedTotal);
        invTag.putInt("BronzeStackSize", (int) Math.min(MAX_INT_STACK, clampedTotal));
        invTag.putInt("SilverStackSize", (int) Math.min(MAX_INT_STACK, clampedTotal / 9L));
        invTag.putInt("GoldStackSize", (int) Math.min(MAX_INT_STACK, clampedTotal / 81L));
        invTag.putInt("PlatinumStackSize", (int) Math.min(MAX_INT_STACK, clampedTotal / 729L));
        invTag.putInt(PALLADIUM_KEY, (int) Math.min(MAX_INT_STACK, clampedTotal / 6561L));
        invTag.putInt(IRIDIUM_KEY, (int) Math.min(MAX_INT_STACK, clampedTotal / 59049L));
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
        long totalBronze = woldsvaults$getTotalBronze(invTag);

        ItemStack[] expanded = new ItemStack[10];
        System.arraycopy(original, 0, expanded, 0, Math.min(original.length, 8));
        expanded[0] = new ItemStack(iskallia.vault.init.ModBlocks.BRONZE_COIN_PILE, (int) Math.min(MAX_INT_STACK, totalBronze));
        expanded[1] = new ItemStack(iskallia.vault.init.ModBlocks.SILVER_COIN_PILE, (int) Math.min(MAX_INT_STACK, totalBronze / 9L));
        expanded[2] = new ItemStack(iskallia.vault.init.ModBlocks.GOLD_COIN_PILE, (int) Math.min(MAX_INT_STACK, totalBronze / 81L));
        expanded[3] = new ItemStack(iskallia.vault.init.ModBlocks.PLATINUM_COIN_PILE, (int) Math.min(MAX_INT_STACK, totalBronze / 729L));
        expanded[8] = new ItemStack(ModBlocks.VAULT_PALLADIUM_PILE, (int) Math.min(MAX_INT_STACK, totalBronze / 6561L));
        expanded[9] = new ItemStack(ModBlocks.VAULT_IRIDIUM_PILE, (int) Math.min(MAX_INT_STACK, totalBronze / 59049L));
        return expanded;
    }

    @ModifyReturnValue(method = "slotLimit", at = @At("RETURN"))
    private static int woldsvaults$extraSlotLimit(int original, @Local(argsOnly = true) int slot) {
        if (slot == 8 || slot == 9) {
            return MAX_INT_STACK;
        }
        return original;
    }

    @ModifyReturnValue(method = "isEmptyPouch", at = @At("RETURN"))
    private static boolean woldsvaults$checkExtraSlotsEmpty(boolean original, @Local(argsOnly = true) ItemStack pouch) {
        if (!original) {
            return false;
        }
        CompoundTag invTag = woldsvaults$readInventoryTag(pouch);
        return woldsvaults$getTotalBronze(invTag) == 0L;
    }

    @Inject(method = "writeContainedCount", at = @At("HEAD"), cancellable = true)
    private static void woldsvaults$writeAllCoinCounts(CompoundTag invTag, int slot, int count, CallbackInfo ci) {
        long mult = woldsvaults$multiplierForSlot(slot);
        if (mult > 0L) {
            long currentTotal = woldsvaults$getTotalBronze(invTag);
            long remainder = currentTotal % mult;
            long safeCount = Math.max(0L, count);
            long newTotal = remainder + safeCount * mult;
            woldsvaults$writeAllCoinTiers(invTag, newTotal);
            ci.cancel();
        }
    }
}