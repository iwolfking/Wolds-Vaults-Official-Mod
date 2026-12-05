package xyz.iwolfking.woldsvaults.blocks.containers;

import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.vertex.PoseStack;
import iskallia.vault.client.gui.framework.ScreenTextures;
import iskallia.vault.client.gui.screen.options.ui.OptionsCanvas;
import iskallia.vault.client.gui.screen.options.ui.OptionsInput;
import iskallia.vault.client.gui.screen.options.ui.OptionsWidgets;
import iskallia.vault.client.gui.style.GuiStyle;
import iskallia.vault.client.gui.style.GuiStylePalette;
import iskallia.vault.client.gui.style.GuiStyleTextures;
import iskallia.vault.init.ModConfigs;
import iskallia.vault.util.StringUtils;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.TextComponent;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.player.Inventory;
import org.jetbrains.annotations.NotNull;
import xyz.iwolfking.woldsvaults.blocks.tiles.SuppressorTileEntity;
import xyz.iwolfking.woldsvaults.init.ModNetwork;
import xyz.iwolfking.woldsvaults.network.message.SuppressorUpdateMessage;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class SuppressorScreen extends AbstractContainerScreen<SuppressorContainer> {

    private static final int MIN_RANGE = 1;
    private static final int MAX_RANGE = 64;

    private final OptionsCanvas canvas = new OptionsCanvas();
    private final OptionsInput input = new OptionsInput();
    private final OptionsWidgets widgets = new OptionsWidgets(this.canvas, this.input);
    private final Map<SuppressorTileEntity.SuppressorType, Integer> pendingRanges = new HashMap<>();

    public SuppressorScreen(SuppressorContainer menu, Inventory playerInventory, Component title) {
        super(menu, playerInventory, title);
        this.imageWidth = 216;
        this.imageHeight = 166;
    }

    private int textColor(String role, boolean darkSurface) {
        int color = ModConfigs.COLORS.getColor(role).getValue();
        GuiStylePalette palette = darkSurface ? GuiStyle.DARK.getPalette() : GuiStyleTextures.activeStyle().getPalette();
        return palette == null ? color : palette.readableOnPanel(color);
    }

    private boolean panelShadow() {
        return GuiStyleTextures.activeStyle().isDark();
    }

    private int effectiveRange(SuppressorTileEntity.SuppressorType type) {
        return this.pendingRanges.getOrDefault(type, this.menu.getRange(type));
    }

    private void sendUpdate(
            SuppressorTileEntity.SuppressorType type,
            boolean enabled,
            int range,
            SuppressorTileEntity.RedstoneMode redstoneMode
    ) {
        int clamped = Mth.clamp(range, MIN_RANGE, MAX_RANGE);
        ModNetwork.CHANNEL.sendToServer(
                new SuppressorUpdateMessage(this.menu.getBlockPos(), type, enabled, clamped, redstoneMode)
        );
    }

    @Override
    protected void renderBg(@NotNull PoseStack poseStack, float partialTick, int mouseX, int mouseY) {
        RenderSystem.setShaderColor(1.0F, 1.0F, 1.0F, 1.0F);
        this.renderBackground(poseStack);
        this.canvas.nineSlice(ScreenTextures.DEFAULT_WINDOW_BACKGROUND, this.leftPos, this.topPos, this.imageWidth, this.imageHeight);
    }

    @Override
    protected void renderLabels(@NotNull PoseStack poseStack, int mouseX, int mouseY) {
    }

    private void drawContent() {
        int titleColor = this.textColor("text", false);
        boolean shadow = this.panelShadow();

        this.canvas.text(this.title.getString(), this.leftPos + 8, this.topPos + 7, titleColor, shadow);

        int startX = this.leftPos + 12;
        int startY = this.topPos + 22;
        int rowHeight = 24;
        int toggleX = this.leftPos + 104;
        int sliderX = this.leftPos + 130;
        float sliderWidth = 74.0F;

        SuppressorTileEntity.SuppressorType[] types = SuppressorTileEntity.SuppressorType.values();
        SuppressorTileEntity.RedstoneMode redstoneMode = this.menu.getRedstoneMode();

        for (int i = 0; i < types.length; i++) {
            SuppressorTileEntity.SuppressorType type = types[i];
            int y = startY + (i * rowHeight);
            boolean enabled = this.menu.isEnabled(type);
            int range = this.effectiveRange(type);
            float fraction = (float) (range - MIN_RANGE) / (float) (MAX_RANGE - MIN_RANGE);

            String rawLabel = type.getTitle();
            String label = this.canvas.fitText(rawLabel, toggleX - startX - 6);
            this.canvas.text(label, startX, y + 6, titleColor, shadow);

            this.widgets.toggle("suppressor:toggle:" + type.name(), enabled, toggleX, y + 5.5F)
                    .tooltip(() -> List.of(new TextComponent(rawLabel + ": " + (enabled ? "Enabled" : "Disabled"))))
                    .onClick(() -> this.sendUpdate(type, !enabled, range, redstoneMode))
                    .draw();

            this.widgets.slider("suppressor:range:" + type.name(), fraction, "Range: " + range, sliderX, y, sliderWidth)
                    .tooltip(() -> List.of(
                            new TextComponent(rawLabel + " Range"),
                            new TextComponent("Drag, scroll, or right-click to adjust (" + MIN_RANGE + "–" + MAX_RANGE + ")")
                    ))
                    .onDrag(value -> {
                        int nextRange = MIN_RANGE + (int) Math.round(value * (MAX_RANGE - MIN_RANGE));
                        this.pendingRanges.put(type, nextRange);
                    })
                    .onRelease(() -> {
                        Integer dragged = this.pendingRanges.remove(type);
                        if (dragged != null) {
                            this.sendUpdate(type, enabled, dragged, redstoneMode);
                        }
                    })
                    .onNudge(delta -> {
                        int nextRange = Mth.clamp(range + delta, MIN_RANGE, MAX_RANGE);
                        if (nextRange != range) {
                            this.sendUpdate(type, enabled, nextRange, redstoneMode);
                        }
                    })
                    .onRightClick(() -> {
                        if (range != MIN_RANGE) {
                            this.sendUpdate(type, enabled, MIN_RANGE, redstoneMode);
                        }
                    })
                    .draw();
        }

        int redstoneY = startY + (types.length * rowHeight) + 2;
        String redstoneLabel = this.canvas.fitText("Redstone", toggleX - startX - 6);
        this.canvas.text(redstoneLabel, startX, redstoneY + 6, titleColor, shadow);

        float cycleX = toggleX;
        float cycleWidth = (this.leftPos + this.imageWidth - 12.0F) - cycleX;
        this.widgets.cycle("suppressor:redstone", redstoneMode.getLabel(), cycleX, redstoneY, cycleWidth)
                .tooltip(() -> List.of(
                        new TextComponent("Redstone: " + redstoneMode.getLabel()),
                        new TextComponent("Click left/right, right-click, or scroll to cycle")
                ))
                .onStep(this::stepRedstoneMode)
                .draw();
    }

    @Override
    public void render(@NotNull PoseStack poseStack, int mouseX, int mouseY, float delta) {
        this.canvas.beginFrame(null, poseStack);
        this.input.beginFrame(mouseX, mouseY);

        super.render(poseStack, mouseX, mouseY, delta);
        this.drawContent();

        this.canvas.endFrame();
        this.input.endFrame();

        OptionsInput.Hit hovered = this.input.hovered();
        if (hovered != null && hovered.tooltip() != null && this.input.hoveredForMs() >= 320L && !this.input.isMouseDown()) {
            List<Component> tooltip = hovered.tooltip().get();
            if (!tooltip.isEmpty()) {
                this.renderComponentTooltip(poseStack, tooltip, mouseX, mouseY);
            }
        }
    }

    @Override
    public boolean mouseClicked(double mouseX, double mouseY, int button) {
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
    public boolean mouseDragged(double mouseX, double mouseY, int button, double dragX, double dragY) {
        this.input.mouseMoved(mouseX, mouseY);
        return super.mouseDragged(mouseX, mouseY, button, dragX, dragY);
    }

    @Override
    public boolean mouseScrolled(double mouseX, double mouseY, double delta) {
        int dir = Double.compare(delta, 0.0);
        if (this.input.mouseScrolled(mouseX, mouseY, dir)) {
            return true;
        }
        return super.mouseScrolled(mouseX, mouseY, delta);
    }

    private void stepRedstoneMode(int direction) {
        SuppressorTileEntity.SuppressorType firstType = SuppressorTileEntity.SuppressorType.values()[0];
        boolean enabled = this.menu.isEnabled(firstType);
        int range = this.effectiveRange(firstType);
        SuppressorTileEntity.RedstoneMode current = this.menu.getRedstoneMode();
        SuppressorTileEntity.RedstoneMode[] modes = SuppressorTileEntity.RedstoneMode.values();
        SuppressorTileEntity.RedstoneMode next = modes[Math.floorMod(current.ordinal() + direction, modes.length)];
        this.sendUpdate(firstType, enabled, range, next);
    }
}