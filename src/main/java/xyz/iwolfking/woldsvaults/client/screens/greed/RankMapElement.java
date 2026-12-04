package xyz.iwolfking.woldsvaults.client.screens.greed;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.math.Vector3f;
import iskallia.vault.client.gui.framework.element.spi.AbstractSpatialElement;
import iskallia.vault.client.gui.framework.element.spi.IRenderedElement;
import iskallia.vault.client.gui.framework.render.Tooltips;
import iskallia.vault.client.gui.framework.render.spi.IElementRenderer;
import iskallia.vault.client.gui.framework.render.spi.ITooltipRenderer;
import iskallia.vault.client.gui.framework.spatial.Spatials;
import iskallia.vault.client.gui.framework.spatial.spi.ISpatial;
import iskallia.vault.core.vault.influence.VaultGod;
import net.minecraft.Util;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.GuiComponent;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.Style;
import net.minecraft.network.chat.TranslatableComponent;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.Mth;
import net.minecraft.world.item.TooltipFlag;
import org.jetbrains.annotations.NotNull;
import xyz.iwolfking.woldsvaults.WoldsVaults;
import xyz.iwolfking.woldsvaults.client.screens.gods.GodConstellationLines;
import xyz.iwolfking.woldsvaults.client.screens.gods.GodDrawing;
import xyz.iwolfking.woldsvaults.client.screens.gods.GodTreeTheme;
import xyz.iwolfking.woldsvaults.medallions.GreedMedallionTier;
import xyz.iwolfking.woldsvaults.milestones.MilestoneRankLadder;
import xyz.iwolfking.woldsvaults.milestones.trials.GreedTrial;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;

/**
 * The Ranks tab: every greed rank as a star on a constellation the player climbs from the bottom. A band's first rank
 * is a large star with the band's title and medallion beside it, its other ranks small stars to the left and right,
 * and Legend a ringed star at the top with one more star above it for every rank past Legend. Each band sits in its
 * own god's sky and stars (blue, green, yellow, red, then Wold's purple for Legend), drawn with the god tree's star
 * sheets and lines. Hovering a star shows what the rank unlocks.
 */
public class RankMapElement extends AbstractSpatialElement<RankMapElement> implements IRenderedElement {
    private static final int SMALL_OFFSET = 50;
    private static final int SIZE_BAND = 32;
    private static final int SIZE_LEGEND = 44;
    private static final int SIZE_SMALL = 22;
    private static final int SIZE_BEYOND = 18;
    private static final int GAP_TO_SMALL = 36;
    private static final int GAP_SMALL = 30;
    private static final int GAP_TO_BAND = 40;
    private static final int GAP_TO_LEGEND = 50;
    private static final int GAP_TO_BEYOND = 42;
    private static final int PAD_TOP = 30;
    private static final int PAD_BOTTOM = 26;
    private static final int LABEL_GAP = 4;
    private static final int MEDALLION_X = 3;
    private static final int MEDALLION_SIZE = 20;
    private static final int TITLE_X = 26;
    private static final int RULE_PITCH = 3;
    private static final int DIAMOND_SIZE = 7;
    private static final int HOVER_SLACK = 2;
    private static final float FOCUS = 0.6F;
    private static final float TAU = (float) (Math.PI * 2.0D);

    private static final ResourceLocation DECORATIONS = WoldsVaults.id("textures/gui/gods/decorations.png");
    private static final ResourceLocation GLOW = WoldsVaults.id("textures/gui/gods/decoration_glow.png");
    private static final int DECORATIONS_W = 256, DECORATIONS_H = 128, DECORATION = 32, GLOW_SIZE = 64;
    private static final int SPARKLE_U = 32, SPARKLE_V = 0;
    private static final int DIAMOND_U = 128, DIAMOND_V = 0;
    private static final int RING_DOUBLE_U = 32, RING_DOUBLE_V = 32;
    private static final int RING_DASHED_U = 64, RING_DASHED_V = 32;
    private static final int CURRENT_RING = 0xFFFFE2A0;
    private static final int STATUS_NEXT = 0xFFFFFFFF;

    /** One band of the ladder, in the colours of the god whose sky it climbs through. */
    private enum Band {
        SCAVENGER(GodTreeTheme.starSheetNeutral(), 0xFFDADAE6, 0xFF5C5C6A, 0xFF26262E, "clouds_haze_neutral"),
        LOOTER(VaultGod.TENOS),
        HUNTER(VaultGod.VELARA),
        MASTER(VaultGod.WENDARR),
        CHAMPION(VaultGod.IDONA),
        LEGEND(WoldsVaults.id("textures/gui/greed/stars_wold.png"), 0xFFC79BFF, 0xFF5B3D87, 0xFF2A1B40,
                "clouds_nebula_neutral");

        private final ResourceLocation sheet;
        private final int accent;
        private final int accentDim;
        private final int accentDeep;
        private final ResourceLocation haze;

        Band(VaultGod god) {
            this(GodTreeTheme.starSheet(god), GodTreeTheme.accent(god), GodTreeTheme.accentDim(god),
                    GodTreeTheme.accentDeep(god), "clouds_haze_" + god.getName().toLowerCase(Locale.ROOT));
        }

        Band(ResourceLocation sheet, int accent, int accentDim, int accentDeep, String haze) {
            this.sheet = sheet;
            this.accent = accent;
            this.accentDim = accentDim;
            this.accentDeep = accentDeep;
            this.haze = WoldsVaults.id("textures/gui/gods/backdrop/" + haze + ".png");
        }

        static Band of(int rank) {
            int index = MilestoneRankLadder.BAND_NAMES.indexOf(MilestoneRankLadder.getBandName(
                    Math.min(rank, MilestoneRankLadder.LEGEND_RANK)));
            return index < 0 ? LEGEND : values()[index];
        }
    }

    private record Star(int rank, int x, int y, int size, int column, Band band) {
        boolean beyondLegend() {
            return this.rank > MilestoneRankLadder.LEGEND_RANK;
        }

        boolean opensBand() {
            return !this.beyondLegend() && (MilestoneRankLadder.isBandJump(this.rank) || this.rank == MilestoneRankLadder.FIRST_RANK);
        }
    }

    private final int currentRank;
    private final int layoutWidth;
    private final int mapHeight;
    private final List<Star> stars = new ArrayList<>();
    private final RankMapSky sky;
    private boolean visible = true;

    /** A map {@code width} wide at (x, y); stars and labels keep inside {@code layoutWidth}, clear of the scroll bar. */
    public RankMapElement(int x, int y, int z, int width, int layoutWidth, int currentRank) {
        super(Spatials.positionXYZ(x, y, z).size(width, mapHeight()));
        this.currentRank = currentRank;
        this.layoutWidth = layoutWidth;
        this.mapHeight = mapHeight();
        this.layout();
        Map<ResourceLocation, Float> hazes = new LinkedHashMap<>();
        for (Star star : this.stars) {
            if (star.opensBand() || star.rank() == MilestoneRankLadder.LEGEND_RANK) {
                hazes.put(star.band().haze, (float) star.y());
            }
        }
        this.sky = new RankMapSky(width, this.mapHeight, hazes);
        this.tooltip(this::hoverTooltip);
    }

    /** Each star's height above the first one, from Scavenger 1 to the star past Legend. */
    private static List<Integer> rises() {
        List<Integer> rises = new ArrayList<>();
        int rise = 0;
        for (int rank = MilestoneRankLadder.FIRST_RANK; rank <= MilestoneRankLadder.LEGEND_RANK + 1; rank++) {
            if (rank > MilestoneRankLadder.FIRST_RANK) {
                rise += rank == MilestoneRankLadder.LEGEND_RANK ? GAP_TO_LEGEND
                        : rank > MilestoneRankLadder.LEGEND_RANK ? GAP_TO_BEYOND
                        : MilestoneRankLadder.isBandJump(rank) ? GAP_TO_BAND
                        : MilestoneRankLadder.getTierInBand(rank) == 2 ? GAP_TO_SMALL : GAP_SMALL;
            }
            rises.add(rise);
        }
        return rises;
    }

    private static int mapHeight() {
        List<Integer> rises = rises();
        return rises.get(rises.size() - 1) + PAD_TOP + PAD_BOTTOM;
    }

    private void layout() {
        List<Integer> rises = rises();
        int centre = this.layoutWidth / 2;
        for (int i = 0; i < rises.size(); i++) {
            int rank = MilestoneRankLadder.FIRST_RANK + i;
            int starY = this.mapHeight - PAD_BOTTOM - rises.get(i);
            Band band = Band.of(rank);
            if (rank > MilestoneRankLadder.LEGEND_RANK) {
                this.stars.add(new Star(rank, centre, starY, SIZE_BEYOND, GodTreeTheme.STAR_COLUMN_STAT, band));
            } else if (rank == MilestoneRankLadder.LEGEND_RANK) {
                this.stars.add(new Star(rank, centre, starY, SIZE_LEGEND, GodTreeTheme.STAR_COLUMN_ROOT, band));
            } else if (rank == MilestoneRankLadder.FIRST_RANK || MilestoneRankLadder.isBandJump(rank)) {
                this.stars.add(new Star(rank, centre, starY, SIZE_BAND, GodTreeTheme.STAR_COLUMN_MAJOR, band));
            } else {
                int side = MilestoneRankLadder.getTierInBand(rank) == 2 ? -SMALL_OFFSET : SMALL_OFFSET;
                this.stars.add(new Star(rank, centre + side, starY, SIZE_SMALL, GodTreeTheme.STAR_COLUMN_MINOR, band));
            }
        }
    }

    /** The scroll value that puts the player's own star a little below the middle of a {@code viewHeight} view. */
    public float scrollFor(int viewHeight) {
        int range = this.mapHeight - viewHeight;
        if (range <= 0) {
            return 0.0F;
        }
        Star own = this.stars.get(Math.min(this.stars.size(), Math.max(1, this.currentRank)) - 1);
        return Mth.clamp((own.y() - viewHeight * FOCUS) / range, 0.0F, 1.0F);
    }

    private int row(Star star) {
        if (star.rank() == this.currentRank || star.beyondLegend() && this.currentRank > MilestoneRankLadder.LEGEND_RANK) {
            return GodTreeTheme.STAR_ROW_SELECTED;
        }
        if (star.rank() < this.currentRank) {
            return GodTreeTheme.STAR_ROW_UNLOCKED;
        }
        return star.rank() == this.currentRank + 1 ? GodTreeTheme.STAR_ROW_AVAILABLE : GodTreeTheme.STAR_ROW_LOCKED;
    }

    private boolean reached(Star star) {
        return star.beyondLegend() ? this.currentRank > MilestoneRankLadder.LEGEND_RANK : star.rank() <= this.currentRank;
    }

    @Override
    public void setVisible(boolean visible) {
        this.visible = visible;
    }

    @Override
    public boolean isVisible() {
        return this.visible;
    }

    @Override
    public void render(IElementRenderer renderer, @NotNull PoseStack poseStack, int mouseX, int mouseY, float partialTick) {
        ISpatial world = this.getWorldSpatial();
        int x = world.x();
        int y = world.y();
        int top = 0;
        int bottom = Minecraft.getInstance().getWindow().getGuiScaledHeight();
        float seconds = (Util.getMillis() % 3_600_000L) / 1000.0F;
        poseStack.pushPose();
        poseStack.translate(0.0D, 0.0D, world.z());
        this.sky.render(poseStack, x, y, seconds, top, bottom);
        for (Star star : this.stars) {
            this.drawGlow(poseStack, x, y, star, seconds);
        }
        this.drawLines(poseStack, x, y);
        for (Star star : this.stars) {
            int size = star.size();
            GodDrawing.starFrame(poseStack, star.band().sheet, star.column(), this.row(star),
                    x + star.x() - size / 2, y + star.y() - size / 2, size, 1.0F);
            this.drawOrnaments(poseStack, x, y, star, seconds);
        }
        Font font = Minecraft.getInstance().font;
        poseStack.translate(0.0D, 0.0D, 1.0D);
        for (Star star : this.stars) {
            this.drawLabels(poseStack, font, x, y, star);
        }
        poseStack.popPose();
    }

    private void drawGlow(PoseStack poseStack, int x, int y, Star star, float seconds) {
        int row = this.row(star);
        float strength;
        float radius;
        if (row == GodTreeTheme.STAR_ROW_SELECTED) {
            strength = 0.55F + 0.2F * Mth.sin(seconds * TAU / 2.0F);
            radius = star.size() * 1.2F;
        } else if (row == GodTreeTheme.STAR_ROW_AVAILABLE) {
            strength = 0.2F + 0.2F * (0.5F + 0.5F * Mth.sin(seconds * TAU / 2.0F));
            radius = star.size();
        } else if (row == GodTreeTheme.STAR_ROW_UNLOCKED && star.size() >= SIZE_BAND) {
            strength = 0.3F;
            radius = star.size();
        } else {
            return;
        }
        int argb = (int) (strength * 255.0F) << 24 | star.band().accent & 0xFFFFFF;
        RankMapSky.blit(poseStack, GLOW, GLOW_SIZE, GLOW_SIZE, 0, 0, GLOW_SIZE, GLOW_SIZE, x + star.x() - radius,
                y + star.y() - radius, radius * 2.0F, radius * 2.0F, argb, true);
    }

    private void drawLines(PoseStack poseStack, int x, int y) {
        List<GodConstellationLines.Segment> segments = new ArrayList<>();
        for (int i = 0; i + 1 < this.stars.size(); i++) {
            Star from = this.stars.get(i);
            Star to = this.stars.get(i + 1);
            float dx = to.x() - from.x();
            float dy = to.y() - from.y();
            float length = (float) Math.sqrt(dx * dx + dy * dy);
            float trimFrom = from.size() / 2.0F - 1.0F;
            float trimTo = to.size() / 2.0F - 1.0F;
            if (trimFrom + trimTo >= length) {
                continue;
            }
            float ux = dx / length;
            float uy = dy / length;
            GodConstellationLines.Glow glow = this.reached(to) ? GodConstellationLines.Glow.LIT
                    : this.reached(from) ? GodConstellationLines.Glow.WARM : GodConstellationLines.Glow.FAINT;
            Band band = from.band();
            segments.add(new GodConstellationLines.Segment(x + from.x() + ux * trimFrom, y + from.y() + uy * trimFrom,
                    x + to.x() - ux * trimTo, y + to.y() - uy * trimTo, from.rank() * 31 + to.rank(), glow,
                    band.accent, band.accentDim, band.accentDeep));
        }
        GodConstellationLines.renderSegments(poseStack, segments, 1.0F);
    }

    private void drawOrnaments(PoseStack poseStack, int x, int y, Star star, float seconds) {
        float cx = x + star.x();
        float cy = y + star.y();
        Band band = star.band();
        if (star.rank() == MilestoneRankLadder.LEGEND_RANK) {
            float ring = star.size() + 14.0F;
            int tint = (this.reached(star) ? band.accent : band.accentDim) & 0xFFFFFF | 0xCC000000;
            RankMapSky.blit(poseStack, DECORATIONS, DECORATIONS_W, DECORATIONS_H, RING_DOUBLE_U, RING_DOUBLE_V, DECORATION,
                    DECORATION, cx - ring / 2.0F, cy - ring / 2.0F, ring, ring, tint, false);
            for (int k = 0; k < 4; k++) {
                float angle = TAU / 8.0F + k * TAU / 4.0F + seconds * TAU / 64.0F;
                float alpha = 0.45F + 0.4F * Mth.sin((seconds / 2.0F + k / 4.0F) * TAU);
                float sparkle = 12.0F;
                RankMapSky.blit(poseStack, DECORATIONS, DECORATIONS_W, DECORATIONS_H, SPARKLE_U, SPARKLE_V, DECORATION,
                        DECORATION, cx + Mth.cos(angle) * (ring / 2.0F + 7.0F) - sparkle / 2.0F,
                        cy + Mth.sin(angle) * (ring / 2.0F + 7.0F) - sparkle / 2.0F, sparkle, sparkle,
                        (int) (Mth.clamp(alpha, 0.0F, 1.0F) * 255.0F) << 24 | band.accent & 0xFFFFFF, false);
            }
        }
        if (this.row(star) != GodTreeTheme.STAR_ROW_SELECTED) {
            return;
        }
        for (int k = 0; k < 2; k++) {
            float phase = (seconds / 2.0F + k * 0.5F) % 1.0F;
            float radius = star.size() / 2.0F + 2.0F + phase * 14.0F;
            int alpha = (int) (170.0F * (1.0F - phase));
            GodDrawing.ring(poseStack, cx, cy, radius + 0.5F, radius - 0.5F, alpha << 24 | band.accent & 0xFFFFFF);
        }
        float ring = star.size() + 12.0F;
        poseStack.pushPose();
        poseStack.translate(cx, cy, 0.0D);
        poseStack.mulPose(Vector3f.ZP.rotationDegrees(seconds * 30.0F));
        RankMapSky.blit(poseStack, DECORATIONS, DECORATIONS_W, DECORATIONS_H, RING_DASHED_U, RING_DASHED_V, DECORATION,
                DECORATION, -ring / 2.0F, -ring / 2.0F, ring, ring, CURRENT_RING, false);
        poseStack.popPose();
    }

    private void drawLabels(PoseStack poseStack, Font font, int x, int y, Star star) {
        boolean reached = this.reached(star);
        int row = this.row(star);
        Band band = star.band();
        int colour = reached ? band.accent : row == GodTreeTheme.STAR_ROW_AVAILABLE ? STATUS_NEXT : GreedTheme.TEXT_DIM;
        Component status = row == GodTreeTheme.STAR_ROW_SELECTED ? GreedTheme.langColored("ranks.your_rank", GreedTheme.GOLD)
                : row == GodTreeTheme.STAR_ROW_AVAILABLE ? GreedTheme.langColored("ranks.next", STATUS_NEXT) : null;
        boolean left = star.x() < this.layoutWidth / 2;
        int edge = star.size() / 2 + LABEL_GAP;
        int labelY = y + star.y() - (status == null ? 4 : 9);
        if (star.rank() != MilestoneRankLadder.LEGEND_RANK) {
            Component name = this.name(star).copy().setStyle(Style.EMPTY.withColor(colour));
            int width = font.width(name);
            font.drawShadow(poseStack, name, left ? x + star.x() - edge - width : x + star.x() + edge, labelY, colour);
        }
        if (status != null) {
            int width = font.width(status);
            int statusY = star.rank() == MilestoneRankLadder.LEGEND_RANK ? y + star.y() - 4 : labelY + 10;
            font.drawShadow(poseStack, status, left ? x + star.x() - edge - width : x + star.x() + edge, statusY, GreedTheme.GOLD);
        }
        if (star.opensBand() || star.rank() == MilestoneRankLadder.LEGEND_RANK) {
            this.drawBandTitle(poseStack, font, x, y, star, reached);
        }
    }

    private void drawBandTitle(PoseStack poseStack, Font font, int x, int y, Star star, boolean reached) {
        Band band = star.band();
        int centreY = y + star.y();
        RankMedallionElement.drawArt(poseStack, star.rank(), x + MEDALLION_X, centreY - MEDALLION_SIZE / 2, 0,
                MEDALLION_SIZE, reached ? 1.0F : 0.45F);
        String title = GreedTheme.lang("band." + MilestoneRankLadder.getBandName(star.rank())).getString()
                .toUpperCase(Locale.ROOT);
        int colour = reached ? band.accent : band.accentDim;
        font.drawShadow(poseStack, title, x + TITLE_X, centreY - 4, colour);
        int ruleStart = TITLE_X + font.width(title) + 5;
        int ruleEnd = star.x() - star.size() / 2 - DIAMOND_SIZE - 2;
        int ruleColour = reached ? (0x90 << 24 | band.accent & 0xFFFFFF) : band.accentDim;
        for (int dot = ruleStart; dot < ruleEnd; dot += RULE_PITCH) {
            GuiComponent.fill(poseStack, x + dot, centreY, x + dot + 1, centreY + 1, ruleColour);
        }
        RankMapSky.blit(poseStack, DECORATIONS, DECORATIONS_W, DECORATIONS_H, DIAMOND_U, DIAMOND_V, DECORATION, DECORATION,
                x + ruleEnd + 1, centreY - DIAMOND_SIZE / 2.0F, DIAMOND_SIZE, DIAMOND_SIZE,
                reached ? band.accent : band.accentDim, false);
    }

    private Component name(Star star) {
        if (!star.beyondLegend()) {
            return GreedTheme.rankName(star.rank());
        }
        return GreedTheme.rankName(Math.max(this.currentRank, MilestoneRankLadder.LEGEND_RANK + 1));
    }

    private boolean hoverTooltip(ITooltipRenderer tooltipRenderer, PoseStack poseStack, int mouseX, int mouseY,
                                 TooltipFlag tooltipFlag) {
        ISpatial world = this.getWorldSpatial();
        Star hovered = null;
        for (Star star : this.stars) {
            float dx = mouseX - (world.x() + star.x());
            float dy = mouseY - (world.y() + star.y());
            float reach = star.size() / 2.0F + HOVER_SLACK;
            if (dx * dx + dy * dy <= reach * reach) {
                hovered = star;
            }
        }
        if (hovered == null) {
            return false;
        }
        List<Component> lines = this.hoverLines(hovered);
        return Tooltips.multi(() -> lines).onHoverTooltip(tooltipRenderer, poseStack, mouseX, mouseY, tooltipFlag);
    }

    private List<Component> hoverLines(Star star) {
        List<Component> lines = new ArrayList<>();
        int rank = star.beyondLegend() ? Math.max(this.currentRank, MilestoneRankLadder.LEGEND_RANK + 1) : star.rank();
        int row = this.row(star);
        lines.add(this.name(star).copy().setStyle(Style.EMPTY.withColor(star.band().accent)));
        if (row == GodTreeTheme.STAR_ROW_SELECTED) {
            lines.add(GreedTheme.langColored("ranks.your_rank", GreedTheme.GOLD));
        } else if (row == GodTreeTheme.STAR_ROW_AVAILABLE) {
            lines.add(GreedTheme.langColored("ranks.next_rank", STATUS_NEXT));
        } else if (row == GodTreeTheme.STAR_ROW_UNLOCKED) {
            lines.add(GreedTheme.langColored("ranks.unlocked", GreedPixelArt.GREEN));
        }
        lines.addAll(GreedTheme.wrap(new TranslatableComponent(GreedTheme.rankUnlockKey(rank))
                .setStyle(Style.EMPTY.withColor(GreedTheme.TEXT))));
        int costRank = star.beyondLegend() ? Math.max(this.currentRank + 1, MilestoneRankLadder.LEGEND_RANK + 1) : rank;
        if (costRank > this.currentRank) {
            lines.add(GreedTheme.langColored("ranks.cost", GreedTheme.TEXT_DIM,
                    GreedTheme.exact(MilestoneRankLadder.getThreshold(costRank))));
            GreedTrial trial = GreedTrial.forRank(costRank);
            if (trial == null) {
                lines.addAll(GreedTheme.wrap(GreedTheme.langColored("take_trial.none", GreedTheme.TEXT_DIM)));
            } else {
                lines.add(GreedTheme.langColored("ranks.trial", GreedTheme.TEXT_DIM, GreedTheme.lang(
                        trial.getKind() == GreedTrial.Kind.HYPER ? "ranks.trial.hyper" : "ranks.trial.vessel")));
            }
        }
        if (GreedMedallionTier.byRankIndex(rank).isPresent()) {
            lines.addAll(GreedTheme.wrap(GreedTheme.langColored("ranks.medallion", GreedTheme.TEXT_DIM,
                    GreedTheme.rankName(rank))));
        }
        return lines;
    }
}
