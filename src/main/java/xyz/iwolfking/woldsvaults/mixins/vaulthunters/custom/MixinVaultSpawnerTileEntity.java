package xyz.iwolfking.woldsvaults.mixins.vaulthunters.custom;

import iskallia.vault.block.entity.VaultSpawnerTileEntity;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.level.block.entity.BlockEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyVariable;
import xyz.iwolfking.woldsvaults.objectives.hyper.HyperSpawnSoftCap;

@Mixin(value = VaultSpawnerTileEntity.class, remap = false)
public class MixinVaultSpawnerTileEntity {
    @Shadow
    private int attempts;
    @Shadow
    private boolean fixedAttempts;

    /**
     * Soft caps the attempt bonus inside a hyper vault, then clamps it to the density headroom
     * around the spawner. It can go negative, which shrinks or zeroes the base attempts too.
     * The target is the first double stored in the method, the attempt bonus.
     */
    @ModifyVariable(method = "queueWave", at = @At("STORE"), name = "attemptBonus")
    private double woldsVaults$softCapSpawnAttempts(double attemptBonus, ServerLevel level) {
        if (this.fixedAttempts || this.attempts <= 0 || !HyperSpawnSoftCap.appliesTo(level)) {
            return attemptBonus;
        }
        double effective = HyperSpawnSoftCap.effectiveIncrease(attemptBonus);
        int nearbyMonsters = HyperSpawnSoftCap.countNearbyMonsters(level, ((BlockEntity) (Object) this).getBlockPos());
        return HyperSpawnSoftCap.densityCappedIncrease(this.attempts, effective, nearbyMonsters);
    }
}
