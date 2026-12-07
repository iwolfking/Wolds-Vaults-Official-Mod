package xyz.iwolfking.woldsvaults.mixins.vaulthunters.accessors;

import iskallia.vault.block.entity.BossRunePillarTileEntity;
import iskallia.vault.core.world.data.entity.PartialEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;
import org.spongepowered.asm.mixin.gen.Invoker;

@Mixin(value = BossRunePillarTileEntity.class, remap = false)
public interface BossRunePillarTileEntityAccessor {
    @Accessor("runeMinimum")
    int getRuneMinimum();

    @Accessor("runeMinimum")
    void setRuneMinimum(int runeMinimum);

    @Accessor("boss")
    void setBoss(PartialEntity boss);

    @Invoker("refreshFuryMinimum")
    void invokeRefreshFuryMinimum();
}