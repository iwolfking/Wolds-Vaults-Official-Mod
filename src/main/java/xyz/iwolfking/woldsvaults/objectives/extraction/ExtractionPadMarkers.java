package xyz.iwolfking.woldsvaults.objectives.extraction;

import com.mojang.blaze3d.vertex.PoseStack;
import iskallia.vault.core.vault.ClientVaults;
import iskallia.vault.core.vault.influence.VaultGod;
import net.minecraft.client.Camera;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Font;
import net.minecraft.client.renderer.LightTexture;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.blockentity.BeaconRenderer;
import net.minecraft.core.BlockPos;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.TranslatableComponent;
import net.minecraft.world.phys.Vec3;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;
import net.minecraftforge.client.event.RenderLevelLastEvent;
import xyz.iwolfking.woldsvaults.api.core.WoldLogger;
import xyz.iwolfking.woldsvaults.config.ExtractionObjectiveConfig;
import xyz.iwolfking.woldsvaults.init.ModConfigs;
import xyz.iwolfking.woldsvaults.objectives.ExtractionObjective;

/**
 * Draws a beacon beam over every pad that still wants a rig, read from each site's synced pad markers: in the site
 * god's colour over the main pad and in the table's thumper colour over thumper pads. Close pads also get a label
 * telling the player to right click them with an extractor.
 */
@OnlyIn(Dist.CLIENT)
public final class ExtractionPadMarkers {
    private static final Component LABEL = new TranslatableComponent("hud.woldsvaults.extraction.pad_hint");
    private static final int LABEL_BACKGROUND = 0x40000000;

    private ExtractionPadMarkers() {
    }

    public static void onRenderLevel(RenderLevelLastEvent event) {
        Minecraft minecraft = Minecraft.getInstance();
        if (minecraft.player == null || minecraft.level == null) {
            return;
        }
        ExtractionObjective objective = ClientVaults.getActive().flatMap(ExtractionObjective::get).orElse(null);
        if (objective == null) {
            return;
        }
        ExtractionObjectiveConfig.PadMarkerEntry cfg = ModConfigs.EXTRACTION_OBJECTIVE.PAD_MARKERS;
        if (cfg == null) {
            return;
        }
        Camera camera = minecraft.gameRenderer.getMainCamera();
        Vec3 eye = camera.getPosition();
        double beamRange = cfg.beamRangeBlocks * cfg.beamRangeBlocks;
        double labelRange = cfg.labelRangeBlocks * cfg.labelRangeBlocks;
        PoseStack pose = event.getPoseStack();
        MultiBufferSource.BufferSource buffers = minecraft.renderBuffers().bufferSource();
        long gameTime = minecraft.level.getGameTime();
        Font font = minecraft.font;
        boolean drew = false;
        for (ExtractionSite site : objective.get(ExtractionObjective.SITES)) {
            if (!site.has(ExtractionSite.PAD_MARKERS)) {
                continue;
            }
            long[] markers = site.get(ExtractionSite.PAD_MARKERS);
            int thumperMask = site.has(ExtractionSite.PAD_MARKERS_THUMPER) ? site.get(ExtractionSite.PAD_MARKERS_THUMPER) : 0;
            float[] godColour = null;
            for (int i = 0; i < markers.length; i++) {
                BlockPos pad = BlockPos.of(markers[i]);
                Vec3 base = new Vec3(pad.getX(), pad.getY(), pad.getZ());
                double distance = eye.distanceToSqr(base.add(0.5D, 0.0D, 0.5D));
                if (distance > beamRange) {
                    continue;
                }
                boolean thumperPad = i < Integer.SIZE && (thumperMask & (1 << i)) != 0;
                if (!thumperPad && godColour == null) {
                    godColour = godColour(site);
                }
                float[] colour = thumperPad ? rgb(cfg.thumperBeamColour) : godColour;
                pose.pushPose();
                pose.translate(base.x - eye.x, base.y - eye.y, base.z - eye.z);
                BeaconRenderer.renderBeaconBeam(pose, buffers, BeaconRenderer.BEAM_LOCATION, event.getPartialTick(), 1.0F, gameTime,
                        0, cfg.beamHeightBlocks, colour, cfg.beamRadius, cfg.beamRadius * 1.25F);
                pose.popPose();
                if (distance <= labelRange) {
                    drawLabel(pose, buffers, font, camera, eye, base.add(0.5D, cfg.labelHeightBlocks, 0.5D), cfg.labelScale);
                }
                drew = true;
            }
        }
        if (drew) {
            buffers.endBatch();
        }
    }

    private static void drawLabel(PoseStack pose, MultiBufferSource buffers, Font font, Camera camera, Vec3 eye, Vec3 at, float scale) {
        pose.pushPose();
        pose.translate(at.x - eye.x, at.y - eye.y, at.z - eye.z);
        pose.mulPose(camera.rotation());
        pose.scale(-scale, -scale, scale);
        float x = -font.width(LABEL) / 2.0F;
        font.drawInBatch(LABEL, x, 0.0F, 0xFFFFFFFF, false, pose.last().pose(), buffers, false, LABEL_BACKGROUND, LightTexture.FULL_BRIGHT);
        pose.popPose();
    }

    private static float[] godColour(ExtractionSite site) {
        String name = site.get(ExtractionSite.GOD);
        VaultGod god = VaultGod.fromName(name);
        if (god == null) {
            WoldLogger.errorOnce("extraction_pad_beam_god_" + name, "Extraction site names god '{}', which does not exist; its main pad beam is white.", name);
            return rgb(0xFFFFFF);
        }
        return rgb(god.getColor());
    }

    private static float[] rgb(int colour) {
        return new float[]{((colour >> 16) & 0xFF) / 255.0F, ((colour >> 8) & 0xFF) / 255.0F, (colour & 0xFF) / 255.0F};
    }
}
