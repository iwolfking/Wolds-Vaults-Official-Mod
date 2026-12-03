package xyz.iwolfking.woldsvaults.mixins.shadered;

import com.noodlegamer76.shadered.client.util.shader.lights.LightUploader;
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
@Mixin(value = LightUploader.class, remap = false)
public abstract class MixinLightUploader {

    /**
     * Drops light bulb lights queued while Shadered's effects are off. Only the skipped sky stage empties this queue,
     * so it would otherwise grow every frame.
     */
    @Inject(method = "addLight", at = @At("HEAD"), cancellable = true)
    private static void woldsvaults$dropWhileDisabled(CallbackInfo ci) {
        if (ShaderedEffects.disabled()) {
            ci.cancel();
        }
    }
}
