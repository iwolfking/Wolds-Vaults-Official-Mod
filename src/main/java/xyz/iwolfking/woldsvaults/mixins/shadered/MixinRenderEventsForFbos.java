package xyz.iwolfking.woldsvaults.mixins.shadered;

import com.noodlegamer76.shadered.event.RenderEventsForFbos;
import me.fallenbreath.conditionalmixin.api.annotation.Condition;
import me.fallenbreath.conditionalmixin.api.annotation.Restriction;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import xyz.iwolfking.woldsvaults.api.data.WoldConstants;
import xyz.iwolfking.woldsvaults.integration.shadered.ShaderedEffects;

@Restriction(
        require = {
                @Condition(type = Condition.Type.MOD, value = WoldConstants.SHADERED_MOD)
        }
)
@Mixin(value = RenderEventsForFbos.class, remap = false)
public abstract class MixinRenderEventsForFbos {

    /**
     * Skips every level stage pass while Shadered's effects are off: the sky stage framebuffer passes, skybox
     * bindings, light uploads and mirror reflections, and the cutout stage infinity panels and mirror surfaces. The
     * shader pack check before it still runs.
     */
    @Inject(method = "levelRenderEvent", at = @At(value = "INVOKE", target = "Lcom/noodlegamer76/shadered/client/renderer/SkyblockRenderer;preRender()V"), cancellable = true)
    private static void woldsvaults$skipStagePasses(CallbackInfo ci) {
        if (ShaderedEffects.disabled()) {
            ci.cancel();
        }
    }

    /** Skips the passes drawn after block entities (sky blocks and filter blocks) while Shadered's effects are off. */
    @Inject(method = "afterBlockEntities", at = @At("HEAD"), cancellable = true)
    private static void woldsvaults$skipBlockEntityPasses(CallbackInfo ci) {
        if (ShaderedEffects.disabled()) {
            ci.cancel();
        }
    }

    /**
     * Skips the end of level passes (glass, debug outlines, shader pack overlays) while Shadered's effects are off,
     * and clears the lights and filters Shadered left in the game's shaders.
     */
    @Inject(method = "levelRenderLastEvent", at = @At("HEAD"), cancellable = true)
    private static void woldsvaults$skipLevelLastPasses(CallbackInfo ci) {
        if (ShaderedEffects.disabled()) {
            ShaderedEffects.clearShaderState();
            ci.cancel();
        }
    }
}
