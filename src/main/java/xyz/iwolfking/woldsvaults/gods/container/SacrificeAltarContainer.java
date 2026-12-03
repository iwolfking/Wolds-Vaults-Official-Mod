package xyz.iwolfking.woldsvaults.gods.container;

import net.minecraft.core.BlockPos;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.Container;
import net.minecraft.world.SimpleContainer;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.Slot;
import net.minecraft.world.item.ItemStack;
import xyz.iwolfking.woldsvaults.gods.sacrifice.SacrificeAltarLogic;
import xyz.iwolfking.woldsvaults.init.ModContainers;

/**
 * The Greed Cauldron's altar menu: one offering slot and the player's inventory. Whatever the owner's current
 * sacrifice gate still needs goes into the cauldron as soon as it lands in the slot, or straight from the inventory
 * on shift-click. Anything else waits in the slot and goes back to the player when the menu closes.
 */
public class SacrificeAltarContainer extends AbstractContainerMenu {
    public static final int ALTAR_WIDTH = 240;
    public static final int ALTAR_HEIGHT = 212;
    public static final int PANEL_GAP = 4;
    public static final int INVENTORY_PANEL_LEFT = ALTAR_WIDTH + PANEL_GAP;
    public static final int INVENTORY_PANEL_WIDTH = 176;
    public static final int INVENTORY_PANEL_HEIGHT = 134;
    public static final int INVENTORY_PANEL_TOP = (ALTAR_HEIGHT - INVENTORY_PANEL_HEIGHT) / 2;
    public static final int SLOT_LEFT = INVENTORY_PANEL_LEFT + 8;
    public static final int OFFER_LABEL_Y = INVENTORY_PANEL_TOP + 6;
    public static final int OFFER_Y = INVENTORY_PANEL_TOP + 18;
    public static final int INVENTORY_LABEL_Y = INVENTORY_PANEL_TOP + 40;
    public static final int INVENTORY_Y = INVENTORY_PANEL_TOP + 52;
    public static final int HOTBAR_Y = INVENTORY_Y + 58;
    public static final int OFFER_SLOT = 0;
    private static final double REACH_SQUARED = 64.0D;

    private final BlockPos pos;
    private final Container offer = new SimpleContainer(1);

    public SacrificeAltarContainer(int windowId, Inventory playerInventory, BlockPos pos) {
        super(ModContainers.SACRIFICE_ALTAR_CONTAINER, windowId);
        this.pos = pos;
        this.addSlot(new OfferSlot(this.offer, playerInventory.player, pos, SLOT_LEFT, OFFER_Y));
        for (int row = 0; row < 3; row++) {
            for (int col = 0; col < 9; col++) {
                this.addSlot(new Slot(playerInventory, col + row * 9 + 9, SLOT_LEFT + col * 18, INVENTORY_Y + row * 18));
            }
        }
        for (int col = 0; col < 9; col++) {
            this.addSlot(new Slot(playerInventory, col, SLOT_LEFT + col * 18, HOTBAR_Y));
        }
    }

    public static SacrificeAltarContainer client(int windowId, Inventory playerInventory, FriendlyByteBuf buffer) {
        return new SacrificeAltarContainer(windowId, playerInventory, buffer.readBlockPos());
    }

    /**
     * Shift-click from the offering slot returns its stack to the inventory. Shift-click from the inventory offers
     * the stack: the server takes what the gate still needs and the rest stays where it was.
     */
    @Override
    public ItemStack quickMoveStack(Player player, int index) {
        Slot slot = this.slots.get(index);
        if (slot == null || !slot.hasItem()) {
            return ItemStack.EMPTY;
        }
        ItemStack stack = slot.getItem();
        if (index == OFFER_SLOT) {
            ItemStack copy = stack.copy();
            if (!this.moveItemStackTo(stack, OFFER_SLOT + 1, this.slots.size(), true)) {
                return ItemStack.EMPTY;
            }
            if (stack.isEmpty()) {
                slot.set(ItemStack.EMPTY);
            } else {
                slot.setChanged();
            }
            return copy;
        }
        if (player instanceof ServerPlayer serverPlayer) {
            int accepted = SacrificeAltarLogic.offer(serverPlayer, this.pos, stack);
            if (accepted > 0) {
                stack.shrink(accepted);
                slot.setChanged();
            }
        }
        return ItemStack.EMPTY;
    }

    @Override
    public boolean stillValid(Player player) {
        return SacrificeAltarLogic.isOwner(player.level, this.pos, player)
                && player.distanceToSqr(this.pos.getX() + 0.5D, this.pos.getY() + 0.5D, this.pos.getZ() + 0.5D) <= REACH_SQUARED;
    }

    @Override
    public void removed(Player player) {
        super.removed(player);
        this.clearContainer(player, this.offer);
    }

    private static class OfferSlot extends Slot {
        private final Player player;
        private final BlockPos pos;

        OfferSlot(Container container, Player player, BlockPos pos, int x, int y) {
            super(container, 0, x, y);
            this.player = player;
            this.pos = pos;
        }

        @Override
        public void setChanged() {
            super.setChanged();
            ItemStack stack = this.getItem();
            if (stack.isEmpty() || !(this.player instanceof ServerPlayer serverPlayer)) {
                return;
            }
            int accepted = SacrificeAltarLogic.offer(serverPlayer, this.pos, stack);
            if (accepted > 0) {
                stack.shrink(accepted);
                if (stack.isEmpty()) {
                    this.container.setItem(this.getContainerSlot(), ItemStack.EMPTY);
                }
            }
        }
    }
}
