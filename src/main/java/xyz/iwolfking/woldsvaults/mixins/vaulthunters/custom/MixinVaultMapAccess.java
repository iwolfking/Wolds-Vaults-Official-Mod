package xyz.iwolfking.woldsvaults.mixins.vaulthunters.custom;

import iskallia.vault.client.map.VaultMapAccess;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(value = VaultMapAccess.class, remap = false)
public class MixinVaultMapAccess {
    @Inject(method = "findLock", at = @At("HEAD"), cancellable = true)
    private static void removeLock(CallbackInfoReturnable<VaultMapAccess.Lock> cir) {
        cir.setReturnValue(VaultMapAccess.Lock.NONE);
    }
}

