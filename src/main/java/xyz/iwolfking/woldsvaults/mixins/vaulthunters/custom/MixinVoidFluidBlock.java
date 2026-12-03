package xyz.iwolfking.woldsvaults.mixins.vaulthunters.custom;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import iskallia.vault.fluid.block.VoidFluidBlock;
import iskallia.vault.world.data.DownedPlayerManager;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.effect.MobEffectInstance;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import xyz.iwolfking.woldsvaults.config.VoidLiquidConfig;
import xyz.iwolfking.woldsvaults.fluids.VoidLiquidDrain;

@Mixin(value = VoidFluidBlock.class)
public class MixinVoidFluidBlock {
    @Inject(method = "affectPlayer", at = @At("HEAD"), cancellable = true, remap = false)
    private static void drainOnlyWhileInside(ServerPlayer player, CallbackInfo ci) {
        VoidLiquidConfig config = VoidLiquidConfig.installed();
        if (config != null) {
            VoidLiquidDrain.affect(player, config);
            ci.cancel();
        }
    }

    @WrapOperation(method = "affectPlayer", at = @At(value = "INVOKE", target = "Lnet/minecraft/server/level/ServerPlayer;addEffect(Lnet/minecraft/world/effect/MobEffectInstance;)Z", ordinal = 0))
    private static boolean cancelTimeAccelerationIfDowned(ServerPlayer instance, MobEffectInstance mobEffectInstance, Operation<Boolean> original) {
        if(DownedPlayerManager.isPlayerDowned(instance)) {
            return false;
        }

        return original.call(instance, mobEffectInstance);
    }
}
