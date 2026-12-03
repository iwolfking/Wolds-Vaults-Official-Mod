package xyz.iwolfking.woldsvaults.mixins.vaulthunters.fixes;

import iskallia.vault.entity.entity.necromancy.NecromancyGolemEntity;
import iskallia.vault.entity.entity.necromancy.NecromancySkeletonEntity;
import iskallia.vault.skill.ability.effect.NecromancyAbility;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Mob;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import xyz.iwolfking.woldsvaults.api.data.WoldConstants;

@Mixin(value = {NecromancySkeletonEntity.class, NecromancyGolemEntity.class})
public abstract class MixinNecromancyMinionTargeting {
    /**
     * Drops any target the minion may not attack, such as its owner after a vault hazard or taunt aggroed it, before
     * its goals run.
     */
    @Inject(method = "aiStep", at = @At("HEAD"))
    private void woldsvaults$dropInvalidTarget(CallbackInfo ci) {
        Mob self = (Mob) (Object) this;
        if (self.level.isClientSide) {
            return;
        }
        LivingEntity target = self.getTarget();
        if (target != null && !NecromancyAbility.isValidTarget(woldsvaults$owner(self), target)) {
            self.setTarget(null);
            self.getNavigation().stop();
        }
    }

    /** Stops an idle minion that is walking to its owner once it is close, so it follows without standing on them. */
    @Inject(method = "aiStep", at = @At("TAIL"))
    private void woldsvaults$keepDistanceFromOwner(CallbackInfo ci) {
        Mob self = (Mob) (Object) this;
        if (self.level.isClientSide || self.getTarget() != null || self.getNavigation().isDone()) {
            return;
        }
        ServerPlayer owner = woldsvaults$owner(self);
        double stop = WoldConstants.MINION_FOLLOW_STOP_DISTANCE;
        if (owner != null && self.distanceToSqr(owner) < stop * stop) {
            self.getNavigation().stop();
        }
    }

    private static ServerPlayer woldsvaults$owner(Mob self) {
        if (self instanceof NecromancySkeletonEntity skeleton) {
            return skeleton.getOwnerPlayer();
        }
        return ((NecromancyGolemEntity) self).getOwnerPlayer();
    }
}
