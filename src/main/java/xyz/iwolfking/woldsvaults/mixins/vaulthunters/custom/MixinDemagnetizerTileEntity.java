package xyz.iwolfking.woldsvaults.mixins.vaulthunters.custom;

import iskallia.vault.block.entity.DemagnetizerTileEntity;
import net.minecraft.world.entity.Entity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import xyz.iwolfking.woldsvaults.blocks.tiles.SuppressorTileEntity;

@Mixin(value = DemagnetizerTileEntity.class, remap = false)
public class MixinDemagnetizerTileEntity {
    @Inject(method = "hasDemagnetizerAround", at = @At(value = "HEAD"), cancellable = true)
    private static void checkUniversalSuppressor(Entity entity, CallbackInfoReturnable<Boolean> cir) {
        if(entity.getLevel().dimension().getRegistryName().getNamespace().equals("the_vault")) {
            cir.setReturnValue(false);
            return;
        }

        if(SuppressorTileEntity.isSuppressionActiveAround(entity, SuppressorTileEntity.SuppressorType.MAGNET)) {
            cir.setReturnValue(true);
            return;
        }
    }
}
