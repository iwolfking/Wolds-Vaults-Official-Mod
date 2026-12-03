package xyz.iwolfking.woldsvaults.blocks.containers.weaving;

import com.mojang.blaze3d.platform.InputConstants;
import com.mojang.blaze3d.vertex.PoseStack;
import iskallia.vault.client.gui.framework.ScreenRenderers;
import iskallia.vault.client.gui.framework.ScreenTextures;
import iskallia.vault.client.gui.overlay.VaultBarOverlay;
import iskallia.vault.client.gui.screen.options.ui.OptionsCanvas;
import iskallia.vault.client.gui.screen.options.ui.OptionsInput;
import iskallia.vault.client.gui.screen.options.ui.OptionsWidgets;
import iskallia.vault.gear.crafting.recipe.VaultForgeRecipe;
import iskallia.vault.init.ModNetwork;
import iskallia.vault.network.message.VaultForgeRequestCraftMessage;
import iskallia.vault.util.InventoryUtil;
import java.util.List;
import javax.annotation.Nullable;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.components.EditBox;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.TextComponent;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.inventory.Slot;
import net.minecraft.world.item.ItemStack;
import xyz.iwolfking.woldsvaults.api.client.ui.WoldForgeRecipeGrid;

public class WeavingStationScreen extends AbstractContainerScreen<WeavingStationContainer> implements WoldForgeRecipeGrid.Host {
    private static final int GUI_WIDTH = 176;
    private static final int GUI_HEIGHT = 173;
    private static final int LABEL_INK = 4210752;

    private final Inventory playerInventory;
    private final OptionsCanvas canvas = new OptionsCanvas();
    private final OptionsInput input = new OptionsInput();
    private final OptionsWidgets widgets = new OptionsWidgets(this.canvas, this.input);
    private final WoldForgeRecipeGrid recipeGrid = new WoldForgeRecipeGrid(this.canvas, this.input, this.widgets);

    @Nullable
    private VaultForgeRecipe selectedRecipe;
    @Nullable
    private EditBox levelBox;
    @Nullable
    private Component hoveredTooltip;
    private int lastMouseX;
    private int lastMouseY;

    public WeavingStationScreen(WeavingStationContainer container, Inventory inventory, Component title) {
        super(container, inventory, title);
        this.playerInventory = inventory;
        this.imageWidth = GUI_WIDTH;
        this.imageHeight = GUI_HEIGHT;
        this.inventoryLabelY = GUI_HEIGHT - 93;
    }

    @Override
    protected void init() {
        super.init();
        this.levelBox = new EditBox(this.font, this.leftPos + 143, this.topPos + 18, 26, 12, new TextComponent("Level"));
        this.levelBox.setMaxLength(3);
        this.levelBox.setValue(String.valueOf(VaultBarOverlay.vaultLevel));
        this.levelBox.setFilter(value -> {
            if (value.isEmpty()) {
                return true;
            }
            try {
                int parsed = Integer.parseInt(value);
                return parsed >= 0 && parsed <= VaultBarOverlay.vaultLevel && parsed <= VaultBarOverlay.maxLevel;
            } catch (NumberFormatException ignored) {
                return false;
            }
        });
        this.levelBox.setVisible(false);
        this.addRenderableWidget(this.levelBox);
    }

    @Override
    protected void containerTick() {
        super.containerTick();
        if (this.levelBox != null && this.levelBox.isVisible()) {
            this.levelBox.tick();
        }
    }

    @Override
    protected void renderBg(PoseStack poseStack, float partialTick, int mouseX, int mouseY) {
        this.lastMouseX = mouseX;
        this.lastMouseY = mouseY;
        this.hoveredTooltip = null;

        this.input.beginFrame(mouseX, mouseY);
        this.canvas.beginFrame(ScreenRenderers.getImmediate(), poseStack);

        this.canvas.nineSlice(ScreenTextures.DEFAULT_WINDOW_BACKGROUND, this.leftPos, this.topPos, this.imageWidth, this.imageHeight);
        this.canvas.text(this.title.getString(), this.leftPos + 8.0F, this.topPos + 7.0F, LABEL_INK, false);
        this.canvas.text(this.playerInventoryTitle.getString(), this.leftPos + this.inventoryLabelX, this.topPos + this.inventoryLabelY, LABEL_INK, false);

        for (Slot slot : this.menu.slots) {
            this.canvas.sprite(
                    ScreenTextures.INSET_ITEM_SLOT_BACKGROUND,
                    this.leftPos + slot.x - 1,
                    this.topPos + slot.y - 1
            );
        }

        List<VaultForgeRecipe> recipes = WoldForgeRecipeGrid.loadRecipes(this.menu);
        this.recipeGrid.draw(this, this.leftPos + 8.0F, this.topPos + 66.0F, 160.0F, 78.0F, recipes, this.selectedRecipe);

        boolean canCraftSelected = this.selectedRecipe != null && this.canCraft(this.selectedRecipe);
        this.widgets.button("weaving:craft", "Craft", this.leftPos + 118.0F, this.topPos + 44.0F, 50.0F, 16.0F)
                .disabled(!canCraftSelected)
                .onClick(this::triggerCraft)
                .draw();

        this.canvas.endFrame();
        this.input.endFrame();
    }

    @Override
    public OptionsInput.Hit tooltip(OptionsInput.Hit hit, VaultForgeRecipe recipe, boolean canCraft) {
        return hit.tooltip(() -> List.of(new TextComponent(recipe.getDisplayOutput(0).getHoverName().getString())));
    }

    @Override
    public void render(PoseStack poseStack, int mouseX, int mouseY, float partialTick) {
        this.renderBackground(poseStack);
        super.render(poseStack, mouseX, mouseY, partialTick);
        this.renderTooltip(poseStack, mouseX, mouseY);

        OptionsInput.Hit hovered = this.input.hovered();
        if (hovered != null && hovered.tooltip() != null) {
            List<Component> lines = hovered.tooltip().get();
            if (lines != null && !lines.isEmpty()) {
                this.renderComponentTooltip(poseStack, lines, mouseX, mouseY);
            }
        }
    }

    @Override
    public boolean canCraft(VaultForgeRecipe recipe) {
        if (this.menu.getTile() == null) {
            return false;
        }
        List<ItemStack> missing = InventoryUtil.getMissingInputs(
                recipe.getInputs(),
                this.playerInventory,
                this.menu.getTile().getInventory()
        );
        return missing.isEmpty();
    }

    @Override
    public void select(VaultForgeRecipe recipe, boolean canCraft, String widgetId, float x, float y) {
        this.selectedRecipe = recipe;
        if (this.levelBox != null) {
            boolean showLevel = recipe.usesLevel();
            this.levelBox.setVisible(showLevel);
            if (!showLevel) {
                this.levelBox.setValue(String.valueOf(VaultBarOverlay.vaultLevel));
            }
        }
    }

    private void triggerCraft() {
        if (this.selectedRecipe == null) {
            return;
        }
        ModNetwork.CHANNEL.sendToServer(
                new VaultForgeRequestCraftMessage(this.selectedRecipe.getId(), this.getCraftedLevel(), Screen.hasShiftDown())
        );
    }

    private int getCraftedLevel() {
        int maxAllowed = Math.min(VaultBarOverlay.vaultLevel, VaultBarOverlay.maxLevel);
        if (this.levelBox == null || !this.levelBox.isVisible() || this.levelBox.getValue().isEmpty()) {
            return maxAllowed;
        }
        try {
            return Mth.clamp(Integer.parseInt(this.levelBox.getValue()), 0, maxAllowed);
        } catch (NumberFormatException ignored) {
            return maxAllowed;
        }
    }

    @Override
    public boolean mouseClicked(double mouseX, double mouseY, int button) {
        if (this.levelBox != null && this.levelBox.isVisible() && this.levelBox.mouseClicked(mouseX, mouseY, button)) {
            this.setFocused(this.levelBox);
            return true;
        }
        if (this.input.mousePressed(mouseX, mouseY, button)) {
            return true;
        }
        return super.mouseClicked(mouseX, mouseY, button);
    }

    @Override
    public boolean mouseReleased(double mouseX, double mouseY, int button) {
        if (this.input.mouseReleased(mouseX, mouseY, button)) {
            return true;
        }
        return super.mouseReleased(mouseX, mouseY, button);
    }

    @Override
    public void mouseMoved(double mouseX, double mouseY) {
        this.input.mouseMoved(mouseX, mouseY);
        super.mouseMoved(mouseX, mouseY);
    }

    @Override
    public boolean mouseScrolled(double mouseX, double mouseY, double delta) {
        int wheelUp = delta > 0.0 ? 1 : (delta < 0.0 ? -1 : 0);
        if (wheelUp != 0 && this.input.mouseScrolled(mouseX, mouseY, wheelUp)) {
            return true;
        }
        return super.mouseScrolled(mouseX, mouseY, delta);
    }

    @Override
    public boolean keyPressed(int keyCode, int scanCode, int modifiers) {
        if (this.levelBox != null && this.levelBox.isVisible() && this.levelBox.isFocused()) {
            if (this.levelBox.keyPressed(keyCode, scanCode, modifiers)) {
                return true;
            }
        }
        InputConstants.Key key = InputConstants.getKey(keyCode, scanCode);
        if (Minecraft.getInstance().options.keyInventory.isActiveAndMatches(key)) {
            if (this.levelBox == null || !this.levelBox.isFocused()) {
                this.onClose();
                return true;
            }
        }
        return super.keyPressed(keyCode, scanCode, modifiers);
    }

    @Override
    public boolean charTyped(char codePoint, int modifiers) {
        if (this.levelBox != null && this.levelBox.isVisible() && this.levelBox.isFocused()) {
            return this.levelBox.charTyped(codePoint, modifiers);
        }
        return super.charTyped(codePoint, modifiers);
    }
}