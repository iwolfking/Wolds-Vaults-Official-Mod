package xyz.iwolfking.woldsvaults.mixins.vaulthunters.compat.lightmanscurrency;

import iskallia.vault.container.inventory.CoinPouchContainer;
import iskallia.vault.container.oversized.OverSizedSlotContainer;
import iskallia.vault.container.slot.CompactingSlot;
import iskallia.vault.init.ModSlotIcons;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.MenuType;
import net.minecraft.world.inventory.Slot;
import net.minecraftforge.items.IItemHandler;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import xyz.iwolfking.woldsvaults.init.ModBlocks;
import xyz.iwolfking.woldsvaults.mixins.accessors.SlotAccessor;

@Mixin(value = CoinPouchContainer.class, remap = false)
public abstract class MixinCoinPouchContainer extends OverSizedSlotContainer {

    @Unique
    private static final int SHIFT_X = 24;
    @Unique
    private static final int COIN_ROW_Y = 20;

    protected MixinCoinPouchContainer(MenuType<?> menuType, int id, Player player) {
        super(menuType, id, player);
    }

    @Inject(method = "initSlots", at = @At("RETURN"))
    private void woldsvaults$adjustSlotsAndAddPalladiumAndIridium(
            IItemHandler playerInvHandler,
            IItemHandler pouchHandler,
            CallbackInfo ci
    ) {
        if (pouchHandler.getSlots() <= 9) {
            return;
        }

        CompactingSlot goldSlot = null;
        CompactingSlot platSlot = null;

        for (Slot slot : this.slots) {
            if (slot instanceof CompactingSlot cs) {
                SlotAccessor cSlot = (SlotAccessor) cs;
                cSlot.setX(cSlot.getX() - SHIFT_X);

                if (cs.y == COIN_ROW_Y) {
                    if (cs.getSlotIndex() == 2) {
                        goldSlot = cs;
                    } else if (cs.getSlotIndex() == 3) {
                        platSlot = cs;
                    }
                }
            }
        }

        int extraBaseX = 20 + (4 * 24);
        CompactingSlot palladiumSlot = (CompactingSlot) this.addSlot(
                new CompactingSlot(
                        pouchHandler,
                        8,
                        extraBaseX,
                        COIN_ROW_Y,
                        (CoinPouchContainer) (Object) this,
                        ModBlocks.VAULT_PALLADIUM_PILE.asItem(),
                        ModSlotIcons.COINS_NO_ITEM
                )
        );
        CompactingSlot iridiumSlot = (CompactingSlot) this.addSlot(
                new CompactingSlot(
                        pouchHandler,
                        9,
                        extraBaseX + 24,
                        COIN_ROW_Y,
                        (CoinPouchContainer) (Object) this,
                        ModBlocks.VAULT_IRIDIUM_PILE.asItem(),
                        ModSlotIcons.COINS_NO_ITEM
                )
        );

        palladiumSlot.setupSlots(platSlot, iridiumSlot);
        iridiumSlot.setupSlots(palladiumSlot, null);

        if (platSlot != null && goldSlot != null) {
            platSlot.setupSlots(goldSlot, palladiumSlot);
        }
    }
}