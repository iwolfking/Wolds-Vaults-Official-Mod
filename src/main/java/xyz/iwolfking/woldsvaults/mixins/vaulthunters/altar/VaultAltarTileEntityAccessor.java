package xyz.iwolfking.woldsvaults.mixins.vaulthunters.altar;

import iskallia.vault.block.entity.VaultAltarTileEntity;
import net.minecraft.server.level.ServerLevel;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Invoker;

@Mixin(value = VaultAltarTileEntity.class, remap = false)
public interface VaultAltarTileEntityAccessor {
    @Invoker
    void invokeResetAltar(ServerLevel level);
}
