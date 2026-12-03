package xyz.iwolfking.woldsvaults.client.screens.greed;

import com.mojang.blaze3d.platform.NativeImage;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.vertex.PoseStack;
import iskallia.vault.client.gui.framework.element.spi.AbstractSpatialElement;
import iskallia.vault.client.gui.framework.element.spi.IRenderedElement;
import iskallia.vault.client.gui.framework.render.spi.IElementRenderer;
import iskallia.vault.client.gui.framework.spatial.Spatials;
import iskallia.vault.client.gui.framework.spatial.spi.ISpatial;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiComponent;
import net.minecraft.client.renderer.GameRenderer;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.TextComponent;
import net.minecraft.resources.ResourceLocation;
import org.jetbrains.annotations.NotNull;
import xyz.iwolfking.woldsvaults.WoldsVaults;
import xyz.iwolfking.woldsvaults.medallions.GreedMedallionTier;
import xyz.iwolfking.woldsvaults.milestones.MilestoneRankLadder;

import java.io.IOException;
import java.io.InputStream;
import java.util.HashMap;
import java.util.Map;
import java.util.Optional;
import java.util.function.IntSupplier;
import xyz.iwolfking.woldsvaults.api.core.WoldLogger;

/**
 * The rank emblem on the main greed screen, blitting the medallion item art unfiltered; ranks past
 * Legend keep the Legend medallion. Missing art falls back to a drawn badge and logs the path once.
 */
public class RankMedallionElement extends AbstractSpatialElement<RankMedallionElement> implements IRenderedElement {
    private static final String TEXTURE_PREFIX = "textures/item/greed_medallion_";
    private static final Map<ResourceLocation, Integer> TEXTURE_SIZES = new HashMap<>();

    private final IntSupplier rank;
    private boolean visible = true;

    public RankMedallionElement(ISpatial spatial, IntSupplier rank) {
        super(spatial);
        this.rank = rank;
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
        int currentRank = this.rank.getAsInt();
        int size = Math.min(world.width(), world.height());
        if (!drawArt(poseStack, currentRank, world.x() + (world.width() - size) / 2,
                world.y() + (world.height() - size) / 2, world.z(), size, 1.0F)) {
            drawFallback(renderer, poseStack, world, currentRank);
        }
    }

    private static ResourceLocation resolveTexture(int rank) {
        Optional<GreedMedallionTier> tier = GreedMedallionTier.byRankIndex(Math.min(rank, MilestoneRankLadder.LEGEND_RANK));
        if (tier.isEmpty()) {
            return null;
        }
        ResourceLocation location = WoldsVaults.id(TEXTURE_PREFIX + tier.get().getPathName() + ".png");
        Integer cached = TEXTURE_SIZES.get(location);
        if (cached == null) {
            cached = probeTextureSize(location);
            TEXTURE_SIZES.put(location, cached);
            if (cached == 0) {
                WoldLogger.error("Greed rank medallion texture {} is missing or unreadable; drawing the fallback badge instead", location);
            }
        }
        return cached > 0 ? location : null;
    }

    private static int probeTextureSize(ResourceLocation location) {
        try (InputStream stream = Minecraft.getInstance().getResourceManager().getResource(location).getInputStream();
             NativeImage image = NativeImage.read(stream)) {
            return image.getWidth();
        } catch (IOException e) {
            return 0;
        }
    }

    /**
     * Draws a rank's medallion art at {@code size}, ranks past Legend using Legend's; returns false, drawing nothing,
     * when the art is missing.
     */
    static boolean drawArt(PoseStack poseStack, int rank, int x, int y, int z, int size, float alpha) {
        ResourceLocation texture = resolveTexture(rank);
        int textureSize = texture == null ? 0 : TEXTURE_SIZES.getOrDefault(texture, 0);
        if (textureSize <= 0) {
            return false;
        }
        RenderSystem.setShader(GameRenderer::getPositionTexShader);
        RenderSystem.setShaderColor(1.0F, 1.0F, 1.0F, alpha);
        RenderSystem.setShaderTexture(0, texture);
        RenderSystem.enableBlend();
        RenderSystem.defaultBlendFunc();
        poseStack.pushPose();
        poseStack.translate(0.0D, 0.0D, z);
        GuiComponent.blit(poseStack, x, y, size, size, 0.0F, 0.0F, textureSize, textureSize, textureSize, textureSize);
        poseStack.popPose();
        RenderSystem.setShaderColor(1.0F, 1.0F, 1.0F, 1.0F);
        return true;
    }

    private static void drawFallback(IElementRenderer renderer, PoseStack poseStack, ISpatial world, int rank) {
        int diameter = Math.min(world.width(), world.height());
        int radius = diameter / 2;
        int centerX = world.x() + world.width() / 2;
        int centerY = world.y() + world.height() / 2;
        drawDisc(renderer, poseStack, centerX, centerY, radius, world.z(), GreedTheme.GOLD);
        drawDisc(renderer, poseStack, centerX, centerY, radius - 2, world.z() + 1, GreedTheme.GOLD_DEEP);
        drawDisc(renderer, poseStack, centerX, centerY, radius - 3, world.z() + 2, GreedTheme.PLATE_DARK);
        Component glyph = new TextComponent(GreedTheme.rankMedallionGlyph(rank));
        Minecraft minecraft = Minecraft.getInstance();
        int textWidth = minecraft.font.width(glyph);
        poseStack.pushPose();
        poseStack.translate(0.0D, 0.0D, world.z() + 3.0D);
        minecraft.font.drawShadow(poseStack, glyph, centerX - textWidth / 2.0F, centerY - 4.0F, GreedTheme.GOLD);
        poseStack.popPose();
    }

    private static void drawDisc(IElementRenderer renderer, PoseStack poseStack, int centerX, int centerY, int radius, int z, int color) {
        if (radius <= 0) {
            return;
        }
        for (int dy = -radius; dy <= radius; dy++) {
            int half = (int) Math.floor(Math.sqrt((double) radius * radius - (double) dy * dy));
            if (half <= 0) {
                continue;
            }
            renderer.renderColoredQuad(poseStack, color,
                    Spatials.positionXYZ(centerX - half, centerY + dy, z).size(half * 2, 1));
        }
    }
}
