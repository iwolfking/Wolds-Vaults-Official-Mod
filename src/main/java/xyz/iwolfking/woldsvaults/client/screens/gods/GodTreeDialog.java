package xyz.iwolfking.woldsvaults.client.screens.gods;

import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.vertex.PoseStack;
import iskallia.vault.client.gui.component.ScrollableContainer;
import iskallia.vault.client.gui.helper.FontHelper;
import iskallia.vault.client.gui.helper.Renderable;
import iskallia.vault.client.gui.helper.UIHelper;
import iskallia.vault.client.gui.screen.player.legacy.tab.split.spi.AbstractDialog;
import iskallia.vault.core.vault.influence.VaultGod;
import iskallia.vault.init.ModConfigs;
import iskallia.vault.init.ModSounds;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.GuiComponent;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.renderer.GameRenderer;
import net.minecraft.locale.Language;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.ComponentUtils;
import net.minecraft.network.chat.FormattedText;
import net.minecraft.network.chat.HoverEvent;
import net.minecraft.network.chat.MutableComponent;
import net.minecraft.network.chat.Style;
import net.minecraft.network.chat.TextColor;
import net.minecraft.network.chat.TextComponent;
import net.minecraft.util.FormattedCharSequence;
import xyz.iwolfking.woldsvaults.client.screens.greed.GreedTheme;
import xyz.iwolfking.woldsvaults.gods.ClientGodNodePreviews;
import xyz.iwolfking.woldsvaults.gods.GodAlignmentData;
import xyz.iwolfking.woldsvaults.gods.GodCarryover;
import xyz.iwolfking.woldsvaults.gods.GodLevels;
import xyz.iwolfking.woldsvaults.gods.event.GodAltarXpHandler;
import xyz.iwolfking.woldsvaults.gods.node.GodNodePreviews;
import xyz.iwolfking.woldsvaults.network.NetworkHandler;
import xyz.iwolfking.woldsvaults.gods.network.ServerboundUnlockGodNodeMessage;
import iskallia.vault.config.entry.SkillStyle;
import net.minecraft.resources.ResourceLocation;
import xyz.iwolfking.woldsvaults.gods.node.GodNode;
import xyz.iwolfking.woldsvaults.gods.node.GodNodeRegistry;
import xyz.iwolfking.woldsvaults.gods.node.GodNodeType;
import xyz.iwolfking.woldsvaults.gods.node.GodTreeModel;

import java.awt.Rectangle;
import java.util.HashSet;
import java.util.List;
import java.util.OptionalInt;
import java.util.Set;

import javax.annotation.Nullable;
import xyz.iwolfking.woldsvaults.api.core.WoldLogger;

/**
 * The right-hand pane of the gods tab: the selected node's name, standing, description and unlock
 * button, or the god's summary when nothing is selected. Descriptions come from
 * {@code ModConfigs.SKILL_DESCRIPTIONS}, keyed by effect id.
 */
public class GodTreeDialog extends AbstractDialog<GodTreeScreen> {
    protected static final int COLOR_MUTED = 0xC4C4C4;
    private static final int TEXT_PADDING = 10;
    private static final int LINE_HEIGHT = 10;
    private static final int TEXT_COLOR = 0xFF192022;
    private static final int VALUE_COLOR = 0xFFAA00;
    private static final Set<String> WARNED_FORMULAS = new HashSet<>();

    protected final GodTreeView view;
    protected VaultGod god;
    protected String selectedNodeId;
    protected GodNode selectedNode;
    private MutableComponent descriptionContentComponent;
    private List<FormattedCharSequence> renderedLines = List.of();

    private static final class DescriptionContainer extends ScrollableContainer {
        DescriptionContainer(Renderable renderer) {
            super(renderer);
        }

        int scrollOffset() {
            return this.yOffset;
        }

        boolean hasBounds() {
            return this.bounds != null;
        }
    }

    public GodTreeDialog(GodTreeScreen parentScreen, GodTreeView view, VaultGod god) {
        super(parentScreen);
        this.view = view;
        this.god = god;
    }

    public void setGod(VaultGod god) {
        this.god = god;
        this.selectedNodeId = null;
        this.update();
    }

    public void setSelectedNode(String nodeId) {
        this.selectedNodeId = nodeId;
        this.update();
    }

    @Nullable
    private ResourceLocation selectedIcon() {
        if (this.selectedNode == null) {
            return null;
        }
        SkillStyle style = GodNodeRegistry.tree(this.god).map(tree -> tree.getStyle(this.selectedNode.id())).orElse(null);
        return style == null ? null : style.icon;
    }

    @Override
    public void update() {
        GodTreeModel tree = GodCharting.isCharted(this.view, this.god) ? GodNodeRegistry.tree(this.god).orElse(null) : null;
        this.selectedNode = tree != null && this.selectedNodeId != null ? tree.getNode(this.selectedNodeId) : null;
        if (this.selectedNode == null) {
            this.selectedNodeId = null;
            this.learnButton = null;
            this.descriptionContentComponent = this.buildGodSummary();
            this.descriptionComponent = new DescriptionContainer(this::renderDescriptions);
            return;
        }
        boolean unlocked = this.view.isTreeNodePurchased(this.god, this.selectedNodeId);
        boolean reachable = tree.isPurchasable(this.selectedNodeId,
                id -> this.view.isTreeNodePurchased(this.god, id));
        boolean hasPoints = this.view.getUnspentPoints(this.god) > 0;
        String buttonText;
        boolean buttonActive;
        if (!this.selectedNode.enabled()) {
            buttonText = "Coming Soon";
            buttonActive = false;
        } else if (unlocked) {
            buttonText = "Unlocked";
            buttonActive = false;
        } else if (!reachable) {
            buttonText = "Locked";
            buttonActive = false;
        } else if (!hasPoints) {
            buttonText = "No God Points";
            buttonActive = false;
        } else {
            buttonText = "Unlock";
            buttonActive = true;
        }
        this.learnButton = new Button(0, 0, 0, 0, new TextComponent(buttonText), button -> this.unlockNode(), Button.NO_TOOLTIP);
        this.learnButton.active = buttonActive;
        this.descriptionComponent = new DescriptionContainer(this::renderDescriptions);
        this.descriptionContentComponent = this.buildNodeDescription(unlocked);
    }

    /** Rebuilds the selected node's text in place - after a preview answer - without resetting the scroll. */
    public void refreshPreview() {
        if (this.selectedNode != null) {
            this.descriptionContentComponent = this.buildNodeDescription(
                    this.view.isTreeNodePurchased(this.god, this.selectedNodeId));
        }
    }

    /** The effect id the dialog is showing, for the screen's preview polling, or null for the god summary. */
    @Nullable
    public String selectedEffectId() {
        return this.selectedNode == null ? null : this.selectedNode.ledgerKey();
    }

    protected MutableComponent buildNodeDescription(boolean unlocked) {
        MutableComponent description = this.withPreview(
                ModConfigs.SKILL_DESCRIPTIONS.getDescriptionFor(this.selectedNode.ledgerKey()).copy());
        GodNodeType type = this.selectedNode.type();
        int transferSlot = this.transferSlotOf(this.selectedNode);
        if (this.selectedNode.enabled() && !this.isCharmActive()) {
            if (type == GodNodeType.MINOR && transferSlot >= 0) {
                description.append(new TextComponent("\n\nCarried by transfer slot "
                        + GreedTheme.roman(transferSlot + 1) + " - applies while " + this.god.getName()
                        + " is not your active god.")
                        .setStyle(Style.EMPTY.withColor(TextColor.fromRgb(GodTreeTheme.STATUS_GOOD & 0xFFFFFF))));
            } else if (type == GodNodeType.MINOR || type == GodNodeType.MAJOR) {
                description.append(new TextComponent("\n\nOnly functions while a "
                        + this.god.getName() + " charm is equipped.")
                        .setStyle(Style.EMPTY.withColor(TextColor.fromRgb(0xFF7A6A))));
            } else if ((type == GodNodeType.STAT || type == GodNodeType.ROOT) && unlocked) {
                description.append(new TextComponent("\n\nCarrying over at 25% while "
                        + this.god.getName() + " is not your active god.")
                        .setStyle(Style.EMPTY.withColor(TextColor.fromRgb(0x999999))));
            }
        }
        if (type == GodNodeType.MINOR && unlocked && this.selectedNode.enabled() && this.view.isLive()) {
            description.append(new TextComponent(transferSlot >= 0
                    ? "\n\nRight-click this star to move it to another transfer slot or take it out."
                    : "\n\nRight-click this star to put it in a transfer slot.")
                    .setStyle(Style.EMPTY.withColor(TextColor.fromRgb(0x999999))));
        }
        return description;
    }

    /** Swaps a live formula for the server's last resolved value, with the worked math as hover text. */
    private MutableComponent withPreview(MutableComponent description) {
        String effectId = this.selectedNode.ledgerKey();
        ClientGodNodePreviews.Preview preview = this.view.isLive() ? ClientGodNodePreviews.get(effectId).orElse(null) : null;
        if (preview == null) {
            return description;
        }
        HoverEvent hover = new HoverEvent(HoverEvent.Action.SHOW_TEXT, GodNodePreviews.hoverText(preview.lines()));
        MutableComponent value = new TextComponent(GodNodePreviews.percentText(preview.multiplier()));
        MutableComponent result = description;
        boolean replaced = false;
        if (preview.formulaText().equals(description.getContents())) {
            result = value.setStyle(description.getStyle().withHoverEvent(hover));
            for (Component sibling : description.getSiblings()) {
                result.append(sibling);
            }
            replaced = true;
        } else {
            List<Component> siblings = description.getSiblings();
            for (int i = 0; i < siblings.size(); i++) {
                Component sibling = siblings.get(i);
                if (preview.formulaText().equals(sibling.getContents())) {
                    siblings.set(i, value.setStyle(sibling.getStyle().withHoverEvent(hover)));
                    replaced = true;
                    break;
                }
            }
        }
        if (!replaced) {
            if (WARNED_FORMULAS.add(effectId)) {
                WoldLogger.error("God node '{}' answered a live preview for formula '{}' but its description "
                        + "does not contain that text; showing the value after the description instead.",
                        effectId, preview.formulaText());
            }
            result.append(new TextComponent(" Currently ").setStyle(Style.EMPTY.withColor(TextColor.fromRgb(0xDDDDDD))))
                    .append(value.setStyle(Style.EMPTY.withColor(TextColor.fromRgb(GodTreeTheme.accent(this.god) & 0xFFFFFF))
                            .withHoverEvent(hover)))
                    .append(new TextComponent(".").setStyle(Style.EMPTY.withColor(TextColor.fromRgb(0xDDDDDD))));
        }
        result.append(new TextComponent(" (Hover the bonus percentage for math logic)")
                .setStyle(Style.EMPTY.withColor(TextColor.fromRgb(0x999999))));
        return result;
    }

    /** The transfer slot carrying a node, or -1; only a learned minor in an unlocked slot counts. */
    protected int transferSlotOf(GodNode node) {
        if (node.type() != GodNodeType.MINOR) {
            return -1;
        }
        int slot = this.view.findMinorTransferSlot(this.god, node.ledgerKey());
        return slot >= 0 && this.view.isMinorTransferLive(this.god, slot) ? slot : -1;
    }

    private MutableComponent buildGodSummary() {
        int level = this.view.getLevel(this.god);
        long xp = this.view.getXp(this.god);
        long nextXp = GodLevels.xpForLevel(level + 1);
        int unspent = this.view.getUnspentPoints(this.god);
        int accent = GodTreeTheme.accent(this.god) & 0xFFFFFF;
        MutableComponent desc = new TextComponent("");
        desc.append(new TextComponent(this.god.getName() + ", " + this.god.getTitle() + "\n\n")
                .setStyle(Style.EMPTY.withColor(TextColor.fromRgb(accent))));
        desc.append(line("Level ", String.valueOf(level), accent));
        desc.append(line("Experience ", String.format("%,d / %,d", xp, nextXp), accent));
        desc.append(line("Unspent God Points ", String.valueOf(unspent), accent));
        if (this.isCharmActive()) {
            desc.append(new TextComponent("Active - " + this.god.getName() + " charm equipped\n")
                    .setStyle(Style.EMPTY.withColor(TextColor.fromRgb(accent))));
        } else {
            desc.append(new TextComponent("Not active - no " + this.god.getName() + " charm equipped\n")
                    .setStyle(Style.EMPTY.withColor(TextColor.fromRgb(0x999999))));
        }
        desc.append(new TextComponent("\n"));
        if (!GodCharting.isCharted(this.view, this.god)) {
            desc.append(new TextComponent("Their constellation is uncharted. Reach "
                    + GodCharting.reputationRequired() + " reputation with " + this.god.getName()
                    + " to see it.\n\n")
                    .setStyle(Style.EMPTY.withColor(TextColor.fromRgb(accent))));
        }
        int body = 0xDDDDDD;
        desc.append(colored("The Tree of ", body)).append(colored(this.god.getName(), accent))
                .append(colored(", the god of " + domain(this.god) + ". Complete god altars or run god maps aligned with "
                        + "this god to earn ", body))
                .append(colored(this.god.getName(), accent))
                .append(colored(" experience. You must complete the sacrifice at the Greed Cauldron to benefit from god "
                        + "maps, and an additional offering is required for each level up. Leveling up with a god grants "
                        + "god points for that tree, which can be spent to gain powerful gameplay altering nodes.\n\n"
                        + "To activate a god tree, you must equip a god charm aligned with that god. Minor and Major nodes "
                        + "will only function while a god's tree is active, and stat nodes will apply at "
                        + Math.round(GodCarryover.FOREIGN_TREE_SCALE * 100.0F) + "% efficiency if another god's charm is "
                        + "equipped instead. You also gain "
                        + Math.round((GodAlignmentData.GOD_CHARM_XP_MULTIPLIER - 1.0D) * 100.0D) + "% more experience "
                        + "for a given god while wearing their charm, from all sources.", body));
        OptionalInt altars = this.view.totalAltarCompletions();
        if (altars.isPresent()) {
            desc.append(altarBoostLine(altars.getAsInt(), body));
        }
        return desc;
    }

    /** "Current cumulative altar xp boost: xN", the multiplier hovering its formula with the player's altar count. */
    private static MutableComponent altarBoostLine(int altars, int body) {
        double multiplier = GodAltarXpHandler.altarRepeatMultiplier(altars);
        String scale = formatNumber(GodLevels.altarRepeatScale());
        MutableComponent formula = new TextComponent("cbrt((" + scale + " + altars) / " + scale + ")\n")
                .setStyle(Style.EMPTY.withColor(TextColor.fromRgb(VALUE_COLOR)));
        formula.append(colored("Altars completed across all gods: ", body))
                .append(colored(String.format("%,d", altars), VALUE_COLOR))
                .append(colored("\nEvery god altar gives its base experience times this multiplier.", body));
        HoverEvent hover = new HoverEvent(HoverEvent.Action.SHOW_TEXT, formula);
        return colored("\n\nCurrent cumulative altar xp boost: ", body)
                .append(new TextComponent(String.format("x%.2f", multiplier))
                        .setStyle(Style.EMPTY.withColor(TextColor.fromRgb(VALUE_COLOR)).withHoverEvent(hover)));
    }

    private static String formatNumber(double value) {
        return value == Math.rint(value) ? String.valueOf((long) value) : String.valueOf(value);
    }

    private static String domain(VaultGod god) {
        return switch (god) {
            case IDONA -> "battle";
            case VELARA -> "life";
            case TENOS -> "loot";
            case WENDARR -> "time";
        };
    }

    private static MutableComponent colored(String text, int color) {
        return new TextComponent(text).setStyle(Style.EMPTY.withColor(TextColor.fromRgb(color)));
    }

    private boolean isCharmActive() {
        return this.view.isCharmActive(this.god);
    }

    private static MutableComponent line(String label, String value, int accent) {
        return new TextComponent(label).setStyle(Style.EMPTY.withColor(TextColor.fromRgb(0xDDDDDD)))
                .append(new TextComponent(value + "\n").setStyle(Style.EMPTY.withColor(TextColor.fromRgb(accent))));
    }

    private void unlockNode() {
        if (this.selectedNodeId == null) {
            return;
        }
        Minecraft minecraft = Minecraft.getInstance();
        if (minecraft.player != null) {
            minecraft.player.playSound(ModSounds.SKILL_TREE_LEARN_SFX, 1.0F, 1.0F);
        }
        NetworkHandler.INSTANCE.sendToServer(new ServerboundUnlockGodNodeMessage(this.god, this.selectedNodeId));
    }

    private void renderDescriptions(PoseStack matrixStack, int mouseX, int mouseY, float partialTicks) {
        Rectangle bounds = this.descriptionComponent.getRenderableBounds();
        Font font = Minecraft.getInstance().font;
        MutableComponent text = this.descriptionContentComponent;
        List<FormattedText> lines = UIHelper.getLines(ComponentUtils.mergeStyles(text.copy(), text.getStyle()),
                bounds.width - 3 * TEXT_PADDING);
        this.renderedLines = Language.getInstance().getVisualOrder(lines);
        for (int i = 0; i < this.renderedLines.size(); i++) {
            font.draw(matrixStack, this.renderedLines.get(i), TEXT_PADDING, LINE_HEIGHT * i + TEXT_PADDING, TEXT_COLOR);
        }
        this.descriptionComponent.setInnerHeight(this.renderedLines.size() * LINE_HEIGHT + 20);
        RenderSystem.enableDepthTest();
    }

    @Nullable
    public Style hoveredStyle(double mouseX, double mouseY) {
        if (this.bounds == null || !(this.descriptionComponent instanceof DescriptionContainer container)
                || !container.hasBounds()) {
            return null;
        }
        Rectangle renderable = container.getRenderableBounds();
        int originX = this.bounds.x + 5 + renderable.x + 1;
        int originY = this.bounds.y + 5 + renderable.y + 1;
        if (mouseX < originX || mouseY < originY || mouseX >= originX + renderable.width - 2
                || mouseY >= originY + renderable.height - 2) {
            return null;
        }
        int localX = (int) (mouseX - originX) - TEXT_PADDING;
        int localY = (int) (mouseY - originY) - TEXT_PADDING + container.scrollOffset();
        if (localX < 0 || localY < 0) {
            return null;
        }
        int line = localY / LINE_HEIGHT;
        if (line >= this.renderedLines.size()) {
            return null;
        }
        Style style = Minecraft.getInstance().font.getSplitter().componentStyleAtWidth(this.renderedLines.get(line), localX);
        return style != null && style.getHoverEvent() != null ? style : null;
    }

    @Override
    public void render(PoseStack matrixStack, int mouseX, int mouseY, float partialTicks) {
        if (this.bounds == null) {
            return;
        }
        if (this.descriptionComponent == null) {
            this.update();
        }
        super.render(matrixStack, mouseX, mouseY, partialTicks);
        this.renderBackground(matrixStack, mouseX, mouseY, partialTicks);
        matrixStack.pushPose();
        matrixStack.translate(this.bounds.x + 5, this.bounds.y + 5, 0.0D);
        this.renderHeading(matrixStack, mouseX, mouseY, partialTicks);
        this.descriptionComponent.setBounds(this.getDescriptionsBounds());
        this.descriptionComponent.render(matrixStack, mouseX, mouseY, partialTicks);
        this.renderFooter(matrixStack, mouseX, mouseY, partialTicks);
        matrixStack.popPose();
    }

    private void renderHeading(PoseStack matrixStack, int mouseX, int mouseY, float partialTicks) {
        String heading;
        String subText;
        int headingColor;
        int subColor;
        int accent = GodTreeTheme.accent(this.god) & 0xFFFFFF;
        if (this.selectedNode == null) {
            heading = this.god.getName();
            subText = "Level " + this.view.getLevel(this.god);
            headingColor = accent;
            subColor = COLOR_MUTED;
        } else {
            boolean unlocked = this.view.isTreeNodePurchased(this.god, this.selectedNodeId);
            boolean functional = this.selectedNode.type() == GodNodeType.MINOR
                    || this.selectedNode.type() == GodNodeType.MAJOR;
            heading = this.selectedNode.name();
            headingColor = unlocked ? accent : 0xFFFFFF;
            int transferSlot = this.transferSlotOf(this.selectedNode);
            if (!this.selectedNode.enabled()) {
                subText = "Coming Soon";
                subColor = COLOR_MUTED;
            } else if (unlocked && transferSlot >= 0) {
                subText = "Unlocked - Transfer slot " + GreedTheme.roman(transferSlot + 1);
                subColor = accent;
            } else if (unlocked && functional && !this.isCharmActive()) {
                subText = "Unlocked - Inactive";
                subColor = COLOR_MUTED;
            } else if (unlocked) {
                subText = "Unlocked";
                subColor = accent;
            } else if (GodNodeRegistry.tree(this.god).map(tree -> tree.isPurchasable(this.selectedNodeId,
                    id -> this.view.isTreeNodePurchased(this.god, id))).orElse(false)) {
                int cost = this.selectedNode.cost();
                subText = "Available - " + cost + (cost == 1 ? " God Point" : " God Points");
                subColor = COLOR_MUTED;
            } else {
                subText = "Locked";
                subColor = COLOR_MUTED;
            }
        }
        UIHelper.renderContainerBorder(this, matrixStack, this.getHeadingBounds(), 14, 44, 2, 2, 2, 2, 0xFF8B8B8B);
        matrixStack.pushPose();
        matrixStack.translate(10.0D, 0.0D, 0.0D);
        RenderSystem.setShader(GameRenderer::getPositionTexShader);
        RenderSystem.setShaderColor(1.0F, 1.0F, 1.0F, 1.0F);
        if (this.selectedNode == null) {
            GodTreeTheme.godIcon(this.god).blit(matrixStack, 0, 11, 0, 16, 16);
        } else if (this.selectedIcon() != null) {
            boolean unlocked = this.view.isTreeNodePurchased(this.god, this.selectedNodeId);
            RenderSystem.setShaderTexture(0, this.selectedIcon());
            RenderSystem.setShaderColor(1.0F, 1.0F, 1.0F, unlocked ? 1.0F : 0.6F);
            GuiComponent.blit(matrixStack, 0, 11, 0.0F, 0.0F, 16, 16, 16, 16);
            RenderSystem.setShaderColor(1.0F, 1.0F, 1.0F, 1.0F);
        } else {
            GodTreeTheme.godIcon(this.god).blit(matrixStack, 0, 11, 0, 16, 16);
        }
        int textOffsetX = 22;
        matrixStack.pushPose();
        matrixStack.translate(textOffsetX, 13.0D, 0.0D);
        FontHelper.drawTextComponent(matrixStack,
                new TextComponent(heading).setStyle(Style.EMPTY.withColor(TextColor.fromRgb(headingColor))), false);
        matrixStack.translate(0.0D, 10.0D, 0.0D);
        FontHelper.drawTextComponent(matrixStack, this.headingSubText(subText, subColor), false);
        matrixStack.popPose();
        matrixStack.popPose();
    }

    /** The heading's second line, drawn under the name. */
    protected Component headingSubText(String text, int color) {
        return new TextComponent(text).setStyle(Style.EMPTY.withColor(TextColor.fromRgb(color)));
    }

    private void renderFooter(PoseStack matrixStack, int mouseX, int mouseY, float partialTicks) {
        if (this.selectedNode != null && this.learnButton != null) {
            int containerX = mouseX - this.bounds.x - 5;
            int containerY = mouseY - this.bounds.y - 5;
            this.learnButton.render(matrixStack, containerX, containerY, partialTicks);
        }
    }

    public boolean mouseReleased(double screenX, double screenY, int button) {
        return false;
    }
}
