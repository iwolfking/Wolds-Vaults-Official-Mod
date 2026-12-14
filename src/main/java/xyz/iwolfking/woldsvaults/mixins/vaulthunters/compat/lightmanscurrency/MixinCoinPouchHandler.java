package xyz.iwolfking.woldsvaults.mixins.vaulthunters.compat.lightmanscurrency;

import iskallia.vault.item.CoinPouchItem;
import net.minecraft.core.NonNullList;
import net.minecraft.world.item.ItemStack;
import net.minecraftforge.items.ItemStackHandler;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(value = CoinPouchItem.Handler.class, remap = false)
public abstract class MixinCoinPouchHandler extends ItemStackHandler {

    public MixinCoinPouchHandler(int size) {
        super(size);
    }

    @Inject(method = "<init>", at = @At("RETURN"))
    private void woldsvaults$initExtraSlots(ItemStack delegate, CallbackInfo ci) {
        ItemStack[] contained = CoinPouchItem.getContainedStacks(delegate);
        int targetSize = Math.max(this.stacks.size(), contained.length);

        if (this.stacks.size() != targetSize) {
            NonNullList<ItemStack> resized = NonNullList.withSize(targetSize, ItemStack.EMPTY);
            for (int i = 0; i < Math.min(this.stacks.size(), targetSize); i++) {
                resized.set(i, this.stacks.get(i));
            }
            this.stacks = resized;
        }

        for (int i = 8; i < contained.length && i < this.stacks.size(); i++) {
            ItemStack stack = contained[i];
            this.stacks.set(i, stack == null ? ItemStack.EMPTY : stack.copy());
        }
    }
}