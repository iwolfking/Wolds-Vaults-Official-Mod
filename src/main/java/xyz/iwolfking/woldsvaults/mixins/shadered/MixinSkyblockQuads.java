package xyz.iwolfking.woldsvaults.mixins.shadered;

import com.noodlegamer76.shadered.client.skyblock.SkyblockQuads;
import me.fallenbreath.conditionalmixin.api.annotation.Condition;
import me.fallenbreath.conditionalmixin.api.annotation.Restriction;
import net.minecraft.client.renderer.block.model.BakedQuad;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import xyz.iwolfking.woldsvaults.api.data.WoldConstants;
import xyz.iwolfking.woldsvaults.integration.shadered.ShaderedEffects;

@Restriction(
        require = {
                @Condition(type = Condition.Type.MOD, value = WoldConstants.SHADERED_MOD)
        }
)
@Mixin(value = SkyblockQuads.class, remap = false)
public abstract class MixinSkyblockQuads {

    /**
     * Gives sky block quads no sky marker while Shadered's effects are off, so chunks and items draw them with their
     * plain block texture and normal light.
     */
    @Inject(method = {"markerLight", "itemMarkerLight"}, at = @At("HEAD"), cancellable = true)
    private static void woldsvaults$plainQuads(BakedQuad quad, CallbackInfoReturnable<Integer> cir) {
        if (ShaderedEffects.disabled()) {
            cir.setReturnValue(SkyblockQuads.NOT_SKYBLOCK);
        }
    }
}
