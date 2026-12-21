package xyz.iwolfking.woldsvaults.mixins.fruitbag;

import com.shiftthedev.vaultfruitbag.config.VFBConfig;
import com.shiftthedev.vaultfruitbag.helpers.FruitBagHelper;
import com.shiftthedev.vaultfruitbag.items.FruitBagItem;
import iskallia.vault.block.entity.SpiritExtractorTileEntity;
import iskallia.vault.config.SpiritConfig;
import iskallia.vault.gear.marks.GearMarks;
import net.minecraft.world.item.ItemStack;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(value = SpiritExtractorTileEntity.RecoveryCost.class, remap = false)
public abstract class MixinRecoveryCost {
    @Shadow
    protected abstract int getItemCost(SpiritConfig.LevelCost cost, ItemStack item);

    @Inject(
            method = {"getItemCost"},
            at = {@At("RETURN")},
            cancellable = true
    )
    private void getItemCost_fruitbag(SpiritConfig.LevelCost cost, ItemStack item, CallbackInfoReturnable<Integer> cir) {
        int totalItemCost = (Integer)cir.getReturnValue();
        if (GearMarks.isSoulbound(item) && item.getItem() instanceof FruitBagItem && VFBConfig.FRUITS_COST.get() != VFBConfig.CostType.NO_COST) {
            int fruitsTotalCost = 0;

            for(ItemStack fruit : FruitBagHelper.getFruitStacksInBag(item)) {
                if (!fruit.isEmpty()) {
                    fruit.getOrCreateTag().putBoolean("bag", true);
                    fruitsTotalCost = this.getItemCost(cost, fruit);
                    if (fruitsTotalCost > 0) {
                        if (VFBConfig.FRUITS_COST.get() == VFBConfig.CostType.PER_STACK) {
                            totalItemCost += fruitsTotalCost;
                        } else {
                            totalItemCost += fruitsTotalCost * fruit.getCount();
                        }
                    }

                    fruit.getOrCreateTag().remove("bag");
                }
            }
        }

        cir.setReturnValue(totalItemCost);
    }
}
