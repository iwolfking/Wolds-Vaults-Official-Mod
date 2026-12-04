package xyz.iwolfking.woldsvaults.client.screens.greed;

import com.mojang.blaze3d.platform.GlStateManager;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.gui.GuiComponent;
import net.minecraft.client.renderer.GameRenderer;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.Mth;
import xyz.iwolfking.woldsvaults.WoldsVaults;
import xyz.iwolfking.woldsvaults.client.screens.gods.GodTreeTheme;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Random;

/**
 * The night sky behind the rank map, built from the god tree backdrop's textures: three drifting star layers, each
 * band's haze clouds around its stars, a few galaxies and twinkling stars. Placement is fixed by a seed, so the sky
 * holds still between rebuilds.
 */
final class RankMapSky {
    private static final String DIR = "textures/gui/gods/backdrop/";
    private static final ResourceLocation NEBULA = WoldsVaults.id(DIR + "clouds_nebula_neutral.png");
    private static final ResourceLocation GALAXIES = WoldsVaults.id(DIR + "galaxies.png");
    private static final ResourceLocation SPRITES = WoldsVaults.id(DIR + "star_sprites.png");
    private static final Layer[] LAYERS = {
            new Layer(WoldsVaults.id(DIR + "stars_far.png"), 64, 0.45F, 0.6F),
            new Layer(WoldsVaults.id(DIR + "stars_mid.png"), 64, 0.55F, 1.4F),
            new Layer(WoldsVaults.id(DIR + "stars_near.png"), 128, 0.6F, 2.4F)};
    private static final int CLOUD_SHEET_W = 384, CLOUD_CELL = 128;
    private static final int GALAXY_SHEET_W = 224, GALAXY_CELL = 32, GALAXY_TYPES = 7;
    private static final int SPRITE_SHEET_W = 128, SPRITE_SHEET_H = 80, SPRITE_CELL = 16;
    private static final float BAND_HAZE_ALPHA = 0.24F, NEBULA_ALPHA = 0.10F, GALAXY_ALPHA = 0.75F;
    private static final long SEED = 7L;
    private static final float TAU = (float) (Math.PI * 2.0D);

    private record Layer(ResourceLocation texture, int size, float alpha, float drift) {}

    private record Cloud(ResourceLocation texture, int cell, float x, float y, float scale, float alpha, float phase) {}

    private record Sprite(ResourceLocation texture, int textureW, int textureH, int u, int v, int size, float x, float y,
                          float alpha, float phase) {}

    private final int width;
    private final int height;
    private final List<Cloud> clouds = new ArrayList<>();
    private final List<Sprite> sprites = new ArrayList<>();

    /** {@code bandHazes} maps each band's haze texture to the y of the band's first star. */
    RankMapSky(int width, int height, Map<ResourceLocation, Float> bandHazes) {
        this.width = width;
        this.height = height;
        Random random = new Random(SEED);
        for (Map.Entry<ResourceLocation, Float> band : bandHazes.entrySet()) {
            for (int cell = 0; cell < 3; cell++) {
                this.clouds.add(new Cloud(band.getKey(), cell, (random.nextFloat() * 1.2F - 0.1F) * width,
                        band.getValue() - 40.0F + (random.nextFloat() - 0.5F) * 60.0F, 1.6F + random.nextFloat() * 0.8F,
                        BAND_HAZE_ALPHA, random.nextFloat()));
            }
        }
        for (int k = 0; k < height / 140; k++) {
            this.clouds.add(new Cloud(NEBULA, k % 3, random.nextFloat() * width, random.nextFloat() * height,
                    1.2F + random.nextFloat() * 0.6F, NEBULA_ALPHA, random.nextFloat()));
        }
        for (int k = 0; k < 4; k++) {
            this.sprites.add(new Sprite(GALAXIES, GALAXY_SHEET_W, GALAXY_CELL, random.nextInt(GALAXY_TYPES) * GALAXY_CELL, 0,
                    GALAXY_CELL, 10 + random.nextFloat() * (width - 50), random.nextFloat() * height, GALAXY_ALPHA, -1.0F));
        }
        for (int k = 0; k < height / 45; k++) {
            this.sprites.add(new Sprite(SPRITES, SPRITE_SHEET_W, SPRITE_SHEET_H, (3 + random.nextInt(5)) * SPRITE_CELL,
                    random.nextInt(5) * SPRITE_CELL, SPRITE_CELL, random.nextFloat() * (width - SPRITE_CELL),
                    random.nextFloat() * (height - SPRITE_CELL), 1.0F, random.nextFloat()));
        }
    }

    /** Draws the sky with its top-left at (x, y); only rows between {@code top} and {@code bottom} are drawn. */
    void render(PoseStack poseStack, int x, int y, float seconds, int top, int bottom) {
        GuiComponent.fill(poseStack, x, Math.max(y, top), x + this.width, Math.min(y + this.height, bottom),
                GodTreeTheme.SPACE_BACKGROUND);
        for (Layer layer : LAYERS) {
            this.tile(poseStack, layer, x, y, (seconds * layer.drift()) % layer.size(), top, bottom);
        }
        for (Cloud cloud : this.clouds) {
            float size = CLOUD_CELL * cloud.scale();
            float drift = Mth.sin((seconds / 9.0F + cloud.phase()) * TAU) * 3.0F;
            float cx = x + cloud.x() - size / 2.0F + drift;
            float cy = y + cloud.y() - size / 2.0F;
            if (cy + size < top || cy > bottom) {
                continue;
            }
            blit(poseStack, cloud.texture(), CLOUD_SHEET_W, CLOUD_CELL, cloud.cell() * CLOUD_CELL, 0, CLOUD_CELL, CLOUD_CELL,
                    cx, cy, size, size, alpha(cloud.alpha()), false);
        }
        for (Sprite sprite : this.sprites) {
            float sy = y + sprite.y();
            if (sy + sprite.size() < top || sy > bottom) {
                continue;
            }
            float alpha = sprite.phase() < 0.0F ? sprite.alpha()
                    : 0.35F + 0.65F * (0.5F + 0.5F * Mth.sin((seconds * 0.5F + sprite.phase()) * TAU));
            blit(poseStack, sprite.texture(), sprite.textureW(), sprite.textureH(), sprite.u(), sprite.v(), sprite.size(),
                    sprite.size(), x + sprite.x(), sy, sprite.size(), sprite.size(), alpha(alpha), false);
        }
    }

    private void tile(PoseStack poseStack, Layer layer, int x, int y, float offset, int top, int bottom) {
        int size = layer.size();
        for (int ty = 0; ty < this.height; ty += size) {
            int rows = Math.min(size, this.height - ty);
            if (y + ty + rows < top || y + ty > bottom) {
                continue;
            }
            for (float tx = -offset; tx < this.width; tx += size) {
                float left = Math.max(0.0F, tx);
                float right = Math.min(this.width, tx + size);
                if (right <= left) {
                    continue;
                }
                int u = (int) (left - tx);
                int columns = (int) (right - left);
                blit(poseStack, layer.texture(), size, size, u, 0, columns, rows, x + left, y + ty, columns, rows,
                        alpha(layer.alpha()), false);
            }
        }
    }

    private static int alpha(float alpha) {
        return (int) (Mth.clamp(alpha, 0.0F, 1.0F) * 255.0F) << 24 | 0xFFFFFF;
    }

    /**
     * Draws a region of a texture stretched to {@code w} x {@code h} at a fractional position, multiplied by
     * {@code argb}; {@code additive} lights what is under it instead of covering it.
     */
    static void blit(PoseStack poseStack, ResourceLocation texture, int textureW, int textureH, int u, int v,
                     int regionW, int regionH, float x, float y, float w, float h, int argb, boolean additive) {
        if (regionW <= 0 || regionH <= 0) {
            return;
        }
        RenderSystem.setShader(GameRenderer::getPositionTexShader);
        RenderSystem.setShaderTexture(0, texture);
        RenderSystem.setShaderColor((argb >> 16 & 0xFF) / 255.0F, (argb >> 8 & 0xFF) / 255.0F, (argb & 0xFF) / 255.0F,
                (argb >>> 24) / 255.0F);
        RenderSystem.enableBlend();
        if (additive) {
            RenderSystem.blendFunc(GlStateManager.SourceFactor.SRC_ALPHA, GlStateManager.DestFactor.ONE);
        } else {
            RenderSystem.defaultBlendFunc();
        }
        poseStack.pushPose();
        poseStack.translate(x, y, 0.0D);
        poseStack.scale(w / regionW, h / regionH, 1.0F);
        GuiComponent.blit(poseStack, 0, 0, regionW, regionH, u, v, regionW, regionH, textureW, textureH);
        poseStack.popPose();
        RenderSystem.defaultBlendFunc();
        RenderSystem.setShaderColor(1.0F, 1.0F, 1.0F, 1.0F);
    }
}
