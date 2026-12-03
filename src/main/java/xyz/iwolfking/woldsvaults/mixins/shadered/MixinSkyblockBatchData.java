package xyz.iwolfking.woldsvaults.mixins.shadered;

import com.noodlegamer76.shadered.client.util.skyblock.SkyblockBatchData;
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
@Mixin(value = SkyblockBatchData.class, remap = false)
public abstract class MixinSkyblockBatchData {

    /**
     * Drops sky emitter and filter block draws queued while Shadered's effects are off. Only the skipped passes empty
     * this queue, so it would otherwise grow every frame.
     */
    @Inject(method = "add", at = @At("HEAD"), cancellable = true)
    private void woldsvaults$dropWhileDisabled(CallbackInfo ci) {
        if (ShaderedEffects.disabled()) {
            ci.cancel();
        }
    }
}
