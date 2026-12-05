package xyz.iwolfking.woldsvaults.blocks.containers;

import com.mojang.blaze3d.platform.InputConstants;
import com.mojang.blaze3d.vertex.PoseStack;
import iskallia.vault.client.gui.framework.ScreenRenderers;
import iskallia.vault.client.gui.framework.ScreenTextures;
import iskallia.vault.client.gui.framework.element.LabelElement;
import iskallia.vault.client.gui.framework.element.NineSliceElement;
import iskallia.vault.client.gui.framework.element.ProgressElement;
import iskallia.vault.client.gui.framework.element.SlotsElement;
import iskallia.vault.client.gui.framework.render.ScreenTooltipRenderer;
import iskallia.vault.client.gui.framework.screen.AbstractElementContainerScreen;
import iskallia.vault.client.gui.framework.spatial.Spatials;
import iskallia.vault.client.gui.framework.text.LabelTextStyle;
import iskallia.vault.client.gui.screen.options.ui.OptionsCanvas;
import iskallia.vault.client.gui.screen.options.ui.OptionsInput;
import java.util.List;
import net.minecraft.client.Minecraft;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.MutableComponent;
import net.minecraft.network.chat.Style;
import net.minecraft.world.entity.player.Inventory;
import org.jetbrains.annotations.NotNull;
import xyz.iwolfking.woldsvaults.api.lib.ScrapFilterPanelBridge;

public class VaultSalvagerScreen extends AbstractElementContainerScreen<VaultSalvagerContainer> {
    private static final int PANEL_WIDTH = 172;
    private static final int PANEL_HEIGHT = 136;

    private final Inventory playerInventory;

    private final OptionsCanvas scrapCanvas = new OptionsCanvas();
    private final OptionsInput scrapInput = new OptionsInput();
    private final ScrapFilterPanelBridge scrapPanel = createScrapPanel(this.scrapCanvas, this.scrapInput);

    public VaultSalvagerScreen(VaultSalvagerContainer container, Inventory inventory, Component title) {
        super(container, inventory, title, ScreenRenderers.getImmediate(), ScreenTooltipRenderer::create);
        this.playerInventory = inventory;
        this.setGuiSize(Spatials.size(176, 165));
        this.addElement(new NineSliceElement<>(this.getGuiSpatial(), ScreenTextures.DEFAULT_WINDOW_BACKGROUND)).layout((screen, gui, parent, world) -> world.translateXY(gui).size(Spatials.copy(gui)));
        this.addElement(new LabelElement<>(Spatials.positionXY(8, 7), (this.getMenu()).getTileEntity().getDisplayName().copy().withStyle(Style.EMPTY.withColor(-12632257)), LabelTextStyle.defaultStyle()).layout((screen, gui, parent, world) -> world.translateXY(gui)));
        MutableComponent inventoryName = inventory.getDisplayName().copy();
        inventoryName.withStyle(Style.EMPTY.withColor(-12632257));
        this.addElement(new LabelElement<>(Spatials.positionXY(8, 71), inventoryName, LabelTextStyle.defaultStyle()).layout((screen, gui, parent, world) -> world.translateXY(gui)));
        this.addElement(new SlotsElement<>(this).layout((screen, gui, parent, world) -> world.positionXY(gui)));
        this.addElement(new ProgressElement<>(Spatials.positionXY(16, 50), ScreenTextures.PROGRESS_ARROW, this.getMenu().getTileEntity()::getProgressPercent).layout((screen, gui, parent, world) -> world.translateXY(gui)));
    }

    private static ScrapFilterPanelBridge createScrapPanel(OptionsCanvas canvas, OptionsInput input) {
        try {
            Class<?> clazz = Class.forName("iskallia.vault.client.gui.screen.block.recycler.ScrapFilterPanel");
            var ctor = clazz.getDeclaredConstructor(OptionsCanvas.class, OptionsInput.class);
            ctor.setAccessible(true);
            ScrapFilterPanelBridge bridge = (ScrapFilterPanelBridge) ctor.newInstance(canvas, input);
            bridge.woldsvaults$init(canvas, input);
            return bridge;
        } catch (Exception e) {
            throw new IllegalStateException("Failed to create ScrapFilterPanel", e);
        }
    }

    private float scrapPanelX() {
        float rightX = this.leftPos + this.imageWidth + 4.0F;
        if (rightX + PANEL_WIDTH <= this.width - 4.0F) {
            return rightX;
        }
        return Math.max(4.0F, this.leftPos - PANEL_WIDTH - 4.0F);
    }

    private float scrapPanelY() {
        return this.topPos + 4.0F;
    }

    @Override
    public void render(@NotNull PoseStack poseStack, int mouseX, int mouseY, float partialTick) {
        this.scrapCanvas.beginFrame(ScreenRenderers.getImmediate(), poseStack);
        this.scrapInput.beginFrame(mouseX, mouseY);

        super.render(poseStack, mouseX, mouseY, partialTick);

        this.scrapPanel.woldsvaults$draw(this.scrapPanelX(), this.scrapPanelY(), this.scrapInput.now());

        this.scrapCanvas.endFrame();
        this.scrapInput.endFrame();

        OptionsInput.Hit hovered = this.scrapInput.hovered();
        if (hovered != null && hovered.tooltip() != null && this.scrapInput.hoveredForMs() >= 320L && !this.scrapInput.isMouseDown()) {
            List<Component> tooltip = hovered.tooltip().get();
            if (!tooltip.isEmpty()) {
                this.renderComponentTooltip(poseStack, tooltip, mouseX, mouseY);
            }
        }
    }

    @Override
    public boolean mouseClicked(double mouseX, double mouseY, int button) {
        if (this.scrapInput.mousePressed(mouseX, mouseY, button)) {
            return true;
        }
        return super.mouseClicked(mouseX, mouseY, button);
    }

    @Override
    public boolean mouseReleased(double mouseX, double mouseY, int button) {
        if (this.scrapInput.mouseReleased(mouseX, mouseY, button)) {
            return true;
        }
        return super.mouseReleased(mouseX, mouseY, button);
    }

    @Override
    public void mouseMoved(double mouseX, double mouseY) {
        this.scrapInput.mouseMoved(mouseX, mouseY);
        super.mouseMoved(mouseX, mouseY);
    }

    @Override
    public boolean mouseDragged(double mouseX, double mouseY, int button, double dragX, double dragY) {
        this.scrapInput.mouseMoved(mouseX, mouseY);
        return super.mouseDragged(mouseX, mouseY, button, dragX, dragY);
    }

    @Override
    protected void renderBg(PoseStack poseStack, float v, int i, int i1) {

    }

    @Override
    public boolean keyPressed(int pKeyCode, int pScanCode, int pModifiers) {
        InputConstants.Key key = InputConstants.getKey(pKeyCode, pScanCode);
        if (pKeyCode != 256 && !Minecraft.getInstance().options.keyInventory.isActiveAndMatches(key)) {
            return super.keyPressed(pKeyCode, pScanCode, pModifiers);
        } else {
            this.onClose();
            return true;
        }
    }
}