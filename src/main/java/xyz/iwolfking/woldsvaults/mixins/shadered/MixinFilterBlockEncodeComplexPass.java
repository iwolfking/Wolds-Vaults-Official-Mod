package xyz.iwolfking.woldsvaults.mixins.shadered;

import com.noodlegamer76.shadered.client.renderer.complexpasses.FilterBlockEncodeComplexPass;
import me.fallenbreath.conditionalmixin.api.annotation.Condition;
import me.fallenbreath.conditionalmixin.api.annotation.Restriction;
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
@Mixin(value = FilterBlockEncodeComplexPass.class, remap = false)
public abstract class MixinFilterBlockEncodeComplexPass {

    /**
     * Reports no active filter blocks while Shadered's effects are off, so chunk shaders stop sampling the filter
     * texture the skipped pass last drew.
     */
    @Inject(method = "hasFilters", at = @At("HEAD"), cancellable = true)
    private void woldsvaults$noFiltersWhileDisabled(CallbackInfoReturnable<Boolean> cir) {
        if (ShaderedEffects.disabled()) {
            cir.setReturnValue(false);
        }
    }
}
