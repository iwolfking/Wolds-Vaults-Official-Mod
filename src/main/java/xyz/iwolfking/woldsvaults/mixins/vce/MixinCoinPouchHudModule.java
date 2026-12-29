package xyz.iwolfking.woldsvaults.mixins.vce;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.radimous.vaultcuriosenhancements.invhud.CoinPouchHudModule;
import iskallia.vault.client.data.ClientVaultPouchData;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.item.ItemStack;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;

import java.util.UUID;
import java.util.function.Supplier;

@Mixin(value = CoinPouchHudModule.class, remap = false)
public abstract class MixinCoinPouchHudModule {

    @Unique
    private static final String TOTAL_COIN_VALUE_KEY = "TotalCoinValue";
    @Unique
    private static final String PALLADIUM_KEY = "PalladiumStackSize";
    @Unique
    private static final String IRIDIUM_KEY = "IridiumStackSize";
    @Unique
    private static final int MAX_INT_STACK = 2147483582;

    @Shadow(remap = false)
    @Final
    private Supplier<ItemStack> pouchSupplier;

    @WrapOperation(
        method = {"renderModule*", "baseWidth*"},
        at = @At(
            value = "INVOKE",
            target = "Liskallia/vault/item/CoinPouchItem;getGoldAmount(Lnet/minecraft/world/entity/player/Inventory;)I"
        ),
        remap = false
    )
    private int woldsvaults$resolvePouchGoldForHud(Inventory inventory, Operation<Integer> original) {
        ItemStack pouchStack = this.pouchSupplier != null ? this.pouchSupplier.get() : ItemStack.EMPTY;
        if (pouchStack != null && !pouchStack.isEmpty()) {
            Integer resolved = woldsvaults$goldFromPouch(pouchStack);
            if (resolved != null) {
                return resolved;
            }
        }
        return original.call(inventory);
    }

    @Unique
    private static Integer woldsvaults$goldFromPouch(ItemStack pouch) {
        CompoundTag tag = pouch.getTag();
        if (tag != null && tag.hasUUID("Owner")) {
            UUID owner = tag.getUUID("Owner");
            CompoundTag contents = ClientVaultPouchData.contentsFor(owner);
            Integer fromContents = woldsvaults$goldFromTag(contents);
            if (fromContents != null) {
                return fromContents;
            }
        }

        return woldsvaults$goldFromTag(pouch.getTagElement("Inventory"));
    }

    @Unique
    private static Integer woldsvaults$goldFromTag(CompoundTag tag) {
        if (tag == null || tag.isEmpty()) {
            return null;
        }

        if (tag.contains(TOTAL_COIN_VALUE_KEY)) {
            long totalBronze = Math.max(0L, tag.getLong(TOTAL_COIN_VALUE_KEY));
            return (int) Math.min(MAX_INT_STACK, totalBronze / 81L);
        }

        long bronze = Math.max(0L, tag.getInt("BronzeStackSize"));
        long palladium = Math.max(0L, tag.getInt(PALLADIUM_KEY));
        long iridium = Math.max(0L, tag.getInt(IRIDIUM_KEY));
        long combinedBronze = bronze + palladium * 6561L + iridium * 59049L;
        if (combinedBronze > 0L) {
            return (int) Math.min(MAX_INT_STACK, combinedBronze / 81L);
        }

        if (tag.contains("GoldStackSize")) {
            return Math.max(0, tag.getInt("GoldStackSize"));
        }

        return null;
    }
}