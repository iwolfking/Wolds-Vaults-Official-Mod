package xyz.iwolfking.woldsvaults.client.screens.gods;

import com.mojang.blaze3d.vertex.PoseStack;
import iskallia.vault.core.vault.influence.VaultGod;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.TextComponent;
import net.minecraft.util.FormattedCharSequence;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraftforge.registries.ForgeRegistries;
import xyz.iwolfking.woldsvaults.client.screens.VanillaContainerStyle;
import xyz.iwolfking.woldsvaults.gods.container.SacrificeAltarContainer;
import xyz.iwolfking.woldsvaults.gods.network.ClientboundSacrificeMenuMessage;
import xyz.iwolfking.woldsvaults.gods.network.ServerboundRequestSacrificeMenuMessage;
import xyz.iwolfking.woldsvaults.gods.network.ServerboundSelectSacrificeGodMessage;
import xyz.iwolfking.woldsvaults.network.NetworkHandler;

import javax.annotation.Nullable;
import java.awt.Rectangle;
import java.util.ArrayList;
import java.util.List;

/**
 * The Greed Cauldron's sacrificial-altar menu: pick the god, read the current gate's item list with live progress,
 * and offer items through the slot beside it or by shift-clicking them in the inventory. Polls the server once a
 * second for progress.
 */
public class SacrificeAltarScreen extends AbstractContainerScreen<SacrificeAltarContainer> {
    private static final int PANEL_WIDTH = SacrificeAltarContainer.ALTAR_WIDTH;
    private static final int PANEL_HEIGHT = SacrificeAltarContainer.ALTAR_HEIGHT;
    private static final int PLATE_WIDTH = 55;
    private static final int PLATE_HEIGHT = 30;
    private static final int PLATE_GAP = 5;
    private static final int FOOTER_MARGIN = 16;
    private static final int HINT_LINE_HEIGHT = 7;
    private static final float HINT_SCALE = 0.75F;
    private static final int LIST_COLUMNS = 2;
    private static final int ROW_HEIGHT = 16;
    private static final int LIST_TOP = 68;
    private static final int TOOLTIP_WIDTH = 200;
    private static final int BORDER = 0xFF3B3347;
    private static final int BACKGROUND = 0xF0121016;
    private static final int TITLE = 0xFFE8DFF5;
    private static final int MUTED = 0xFF9A93A8;
    private static final int FAINT = 0xFF7A7488;
    private static final int PLATE_IDLE = 0x28FFFFFF;
    private static final int PLATE_HOVER = 0x40FFFFFF;
    private static final int PLATE_NAME = 0xFFBBB3C8;
    private static final int COMPLETE = 0xFF7BE87B;
    private static final int AMOUNT = 0xFFE0DCE8;
    private static final int LABEL = 0xFF404040;
    private static final String OFFER_LABEL = "Offering";
    private static final String OFFER_HINT = "Items the offering still needs go into the cauldron at once. Shift-click items in your inventory to offer them.";
    private static final String DEPOSIT_HINT = "Offer items in the slot, or by pipe, hopper or tossed item. Offerings cannot be taken back.";
    private static final String REDSTONE_HINT = "Power the cauldron with redstone to perform the sacrifice.";

    @Nullable
    private ClientboundSacrificeMenuMessage data;
    private int pollTicks;
    private int scrollRow;
    private ItemStack hoveredEntry = ItemStack.EMPTY;

    public SacrificeAltarScreen(SacrificeAltarContainer menu, Inventory inventory, Component title) {
        super(menu, inventory, title);
        this.imageWidth = SacrificeAltarContainer.INVENTORY_PANEL_LEFT + SacrificeAltarContainer.INVENTORY_PANEL_WIDTH;
        this.imageHeight = PANEL_HEIGHT;
    }

    /** Hands a fresh snapshot to the open altar screen; does nothing when none is open. */
    public static void refresh(ClientboundSacrificeMenuMessage message) {
        if (Minecraft.getInstance().screen instanceof SacrificeAltarScreen open) {
            open.data = message;
        }
    }

    @Override
    protected void init() {
        super.init();
        if (this.data == null) {
            NetworkHandler.INSTANCE.sendToServer(new ServerboundRequestSacrificeMenuMessage());
        }
    }

    @Override
    protected void containerTick() {
        if (++this.pollTicks >= 20) {
            this.pollTicks = 0;
            NetworkHandler.INSTANCE.sendToServer(new ServerboundRequestSacrificeMenuMessage());
        }
    }

    @Override
    public void render(PoseStack pose, int mouseX, int mouseY, float partialTicks) {
        this.renderBackground(pose);
        super.render(pose, mouseX, mouseY, partialTicks);
        if (!this.hoveredEntry.isEmpty() && this.menu.getCarried().isEmpty()) {
            this.renderTooltip(pose, this.hoveredEntry, mouseX, mouseY);
        } else {
            this.renderTooltip(pose, mouseX, mouseY);
        }
    }

    @Override
    protected void renderBg(PoseStack pose, float partialTicks, int mouseX, int mouseY) {
        int x = this.leftPos;
        int y = this.topPos;
        fill(pose, x - 2, y - 2, x + PANEL_WIDTH + 2, y + PANEL_HEIGHT + 2, BORDER);
        fill(pose, x, y, x + PANEL_WIDTH, y + PANEL_HEIGHT, BACKGROUND);
        drawCenteredString(pose, this.font, this.title.getString(), x + PANEL_WIDTH / 2, y + 6, TITLE);
        this.hoveredEntry = ItemStack.EMPTY;
        if (this.data != null) {
            renderGodPlates(pose, mouseX, mouseY);
            renderSelectedGod(pose, mouseX, mouseY);
        }
        VanillaContainerStyle.panel(pose, x + SacrificeAltarContainer.INVENTORY_PANEL_LEFT, y + SacrificeAltarContainer.INVENTORY_PANEL_TOP,
                SacrificeAltarContainer.INVENTORY_PANEL_WIDTH, SacrificeAltarContainer.INVENTORY_PANEL_HEIGHT);
        VanillaContainerStyle.slots(pose, this.menu, x, y);
    }

    @Override
    protected void renderLabels(PoseStack pose, int mouseX, int mouseY) {
        this.font.draw(pose, OFFER_LABEL, SacrificeAltarContainer.SLOT_LEFT, SacrificeAltarContainer.OFFER_LABEL_Y, LABEL);
        this.font.draw(pose, this.playerInventoryTitle, SacrificeAltarContainer.SLOT_LEFT, SacrificeAltarContainer.INVENTORY_LABEL_Y, LABEL);
    }

    @Override
    protected void renderTooltip(PoseStack pose, int mouseX, int mouseY) {
        super.renderTooltip(pose, mouseX, mouseY);
        if (this.menu.getCarried().isEmpty() && this.hoveredSlot != null && !this.hoveredSlot.hasItem()
                && this.hoveredSlot.index == SacrificeAltarContainer.OFFER_SLOT) {
            this.renderTooltip(pose, this.font.split(new TextComponent(OFFER_HINT), TOOLTIP_WIDTH), mouseX, mouseY);
        }
    }

    private Rectangle plateBounds(int index) {
        int totalWidth = 4 * PLATE_WIDTH + 3 * PLATE_GAP;
        int startX = this.leftPos + (PANEL_WIDTH - totalWidth) / 2;
        return new Rectangle(startX + index * (PLATE_WIDTH + PLATE_GAP), this.topPos + 18, PLATE_WIDTH, PLATE_HEIGHT);
    }

    private void renderGodPlates(PoseStack pose, int mouseX, int mouseY) {
        VaultGod[] gods = VaultGod.values();
        for (int i = 0; i < gods.length; i++) {
            VaultGod god = gods[i];
            Rectangle plate = plateBounds(i);
            boolean selected = this.data.selectedGod == god;
            boolean hovered = plate.contains(mouseX, mouseY);
            int accent = GodTreeTheme.pointsColor(god);
            fill(pose, plate.x, plate.y, plate.x + plate.width, plate.y + plate.height,
                    selected ? (accent & 0xFFFFFF) | 0x50000000 : (hovered ? PLATE_HOVER : PLATE_IDLE));
            if (selected) {
                fill(pose, plate.x, plate.y + plate.height - 2, plate.x + plate.width, plate.y + plate.height, (accent & 0xFFFFFF) | 0xFF000000);
            }
            GodTreeTheme.godIcon(god).blit(pose, plate.x + (plate.width - 16) / 2, plate.y + 2, 0, 16, 16);
            pose.pushPose();
            pose.scale(0.75F, 0.75F, 1.0F);
            String name = god.getName();
            float textX = (plate.x + plate.width / 2.0F) / 0.75F - this.font.width(name) / 2.0F;
            this.font.drawShadow(pose, name, textX, (plate.y + 20) / 0.75F, selected ? (accent & 0xFFFFFF) | 0xFF000000 : PLATE_NAME);
            pose.popPose();
        }
    }

    private void renderSelectedGod(PoseStack pose, int mouseX, int mouseY) {
        int x = this.leftPos;
        int y = this.topPos;
        VaultGod god = this.data.selectedGod;
        if (god == null) {
            drawCenteredString(pose, this.font, "Select the god to sacrifice toward.", x + PANEL_WIDTH / 2, y + 90, MUTED);
            return;
        }
        ClientboundSacrificeMenuMessage.GodSnapshot snapshot = this.data.gods.get(god);
        if (snapshot == null) {
            return;
        }
        int accent = (GodTreeTheme.pointsColor(god) & 0xFFFFFF) | 0xFF000000;
        if (snapshot.gateLabel == null) {
            drawCenteredString(pose, this.font, god.getName() + " demands no further sacrifices.", x + PANEL_WIDTH / 2, y + 90, accent);
            return;
        }
        drawCenteredString(pose, this.font, snapshot.gateLabel + "  -  " + god.getName(), x + PANEL_WIDTH / 2, y + 54, accent);
        boolean itemsComplete = snapshot.entries.stream().allMatch(entry -> entry.have() >= entry.required());
        String offering = itemsComplete ? "Offering complete." : "Offering incomplete.";
        String xpLine = snapshot.xpReady ? "God experience full." : "God experience not full.";
        int textLeft = x + FOOTER_MARGIN;
        int wrapWidth = PANEL_WIDTH - 2 * FOOTER_MARGIN;
        List<FormattedCharSequence> status = this.font.split(new TextComponent(offering + "  " + xpLine), wrapWidth);
        List<FormattedCharSequence> hints = new ArrayList<>();
        hints.addAll(this.font.split(new TextComponent(DEPOSIT_HINT), (int) (wrapWidth / HINT_SCALE)));
        hints.addAll(this.font.split(new TextComponent(REDSTONE_HINT), (int) (wrapWidth / HINT_SCALE)));
        int footerY = y + PANEL_HEIGHT - 10 - (status.size() * 10 + hints.size() * HINT_LINE_HEIGHT);

        int listTop = y + LIST_TOP;
        int totalRows = (snapshot.entries.size() + LIST_COLUMNS - 1) / LIST_COLUMNS;
        int fitRows = Math.max(1, (footerY - 4 - (listTop - 4)) / ROW_HEIGHT);
        boolean overflow = totalRows > fitRows;
        int visibleRows = overflow ? Math.max(1, fitRows - 1) : totalRows;
        this.scrollRow = Math.max(0, Math.min(this.scrollRow, totalRows - visibleRows));
        int columnWidth = (PANEL_WIDTH - 2 * FOOTER_MARGIN) / LIST_COLUMNS;
        for (int row = 0; row < visibleRows; row++) {
            for (int column = 0; column < LIST_COLUMNS; column++) {
                int i = (row + this.scrollRow) * LIST_COLUMNS + column;
                if (i >= snapshot.entries.size()) {
                    break;
                }
                ClientboundSacrificeMenuMessage.EntrySnapshot entry = snapshot.entries.get(i);
                int entryX = x + FOOTER_MARGIN + column * columnWidth;
                int entryY = listTop + row * ROW_HEIGHT;
                Item item = ForgeRegistries.ITEMS.getValue(entry.item());
                ItemStack stack = item == null ? ItemStack.EMPTY : new ItemStack(item);
                this.itemRenderer.renderGuiItem(stack, entryX, entryY - 4);
                boolean complete = entry.have() >= entry.required();
                String text = amountText(entry.have(), entry.required(), columnWidth - 24);
                this.font.drawShadow(pose, text, entryX + 20, entryY, complete ? COMPLETE : AMOUNT);
                if (new Rectangle(entryX, entryY - 4, columnWidth - 4, ROW_HEIGHT).contains(mouseX, mouseY) && !stack.isEmpty()) {
                    this.hoveredEntry = stack;
                }
            }
        }
        if (overflow) {
            String more = "Scroll for more  (" + (this.scrollRow + 1) + "-" + (this.scrollRow + visibleRows) + " of " + totalRows + " rows)";
            drawCenteredString(pose, this.font, more, x + PANEL_WIDTH / 2, listTop + visibleRows * ROW_HEIGHT, FAINT);
        }
        int statusColor = itemsComplete && snapshot.xpReady ? COMPLETE : MUTED;
        for (int i = 0; i < status.size(); i++) {
            this.font.drawShadow(pose, status.get(i), textLeft, footerY + i * 10, statusColor);
        }
        int hintTop = footerY + status.size() * 10 + 2;
        pose.pushPose();
        pose.scale(HINT_SCALE, HINT_SCALE, 1.0F);
        for (int i = 0; i < hints.size(); i++) {
            this.font.drawShadow(pose, hints.get(i), textLeft / HINT_SCALE, (hintTop + i * HINT_LINE_HEIGHT) / HINT_SCALE, FAINT);
        }
        pose.popPose();
    }

    @Override
    public boolean mouseClicked(double mouseX, double mouseY, int button) {
        if (this.data != null) {
            VaultGod[] gods = VaultGod.values();
            for (int i = 0; i < gods.length; i++) {
                if (plateBounds(i).contains(mouseX, mouseY)) {
                    if (this.data.selectedGod != gods[i]) {
                        NetworkHandler.INSTANCE.sendToServer(new ServerboundSelectSacrificeGodMessage(gods[i]));
                    }
                    return true;
                }
            }
        }
        return super.mouseClicked(mouseX, mouseY, button);
    }

    @Override
    public boolean mouseScrolled(double mouseX, double mouseY, double delta) {
        if (mouseX >= this.leftPos && mouseX < this.leftPos + PANEL_WIDTH && mouseY >= this.topPos && mouseY < this.topPos + PANEL_HEIGHT) {
            this.scrollRow -= (int) Math.signum(delta);
            return true;
        }
        return super.mouseScrolled(mouseX, mouseY, delta);
    }

    private String amountText(long have, long required, int maxWidth) {
        String full = String.format("%,d / %,d", have, required);
        return this.font.width(full) <= maxWidth ? full : compact(have) + " / " + compact(required);
    }

    private static String compact(long value) {
        if (value >= 1_000_000L) {
            return String.format("%.1fM", value / 1_000_000.0D);
        }
        if (value >= 10_000L) {
            return String.format("%.1fk", value / 1_000.0D);
        }
        return String.format("%,d", value);
    }

    @Nullable
    public VaultGod selectedGod() {
        return this.data == null ? null : this.data.selectedGod;
    }
}
