package xyz.iwolfking.woldsvaults.integration.shadered;

import com.noodlegamer76.shadered.client.renderer.SkyblockRenderer;
import com.noodlegamer76.shadered.client.util.shader.lights.LightUploader;
import net.minecraft.client.Minecraft;
import xyz.iwolfking.woldsvaults.api.core.WoldLogger;
import xyz.iwolfking.woldsvaults.init.ModOptions;

/**
 * Client switch for Shadered's shader effects. While it is off, Shadered blocks draw their plain block textures and
 * Shadered skips its framebuffer passes, mirror reflections, panel animations and point lights.
 */
public final class ShaderedEffects {
    private static volatile boolean shaderStateStale = true;

    private ShaderedEffects() {
    }

    /** Whether the player has turned Shadered's effects off. */
    public static boolean disabled() {
        return !ModOptions.SHADERED_EFFECTS.getValue();
    }

    /** Rebuilds the loaded chunks so Shadered blocks switch between their shader look and their plain textures. */
    public static void onToggle(boolean enabled) {
        shaderStateStale = true;
        Minecraft minecraft = Minecraft.getInstance();
        if (minecraft.level != null) {
            WoldLogger.debug("Shadered effects turned {}", enabled ? "on" : "off");
            minecraft.levelRenderer.allChanged();
        }
    }

    /**
     * Clears the point lights and screen filters Shadered last uploaded into the game's shaders. Runs once after the
     * effects turn off, because Shadered only refreshes them from the passes that are now skipped.
     */
    public static void clearShaderState() {
        if (!shaderStateStale) {
            return;
        }
        shaderStateStale = false;
        LightUploader.clearLights();
        LightUploader.uploadToShaders();
        SkyblockRenderer.setLitShaderFiltersEnabled(false);
    }
}
