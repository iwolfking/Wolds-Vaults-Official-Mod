package xyz.iwolfking.woldsvaults.mixins;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.llamalad7.mixinextras.sugar.Local;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LightningBolt;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import xyz.iwolfking.woldsvaults.events.WoldActiveFlags;

@Mixin(Entity.class)
public class MixinEntity {

    /** Credits a lightning bolt's hit to the player who called it down, and marks the hit as lightning. */
    @WrapOperation(method = "thunderHit", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/entity/Entity;hurt(Lnet/minecraft/world/damagesource/DamageSource;F)Z"))
    public boolean thunderHit(Entity target, DamageSource source, float amount, Operation<Boolean> original,
                              @Local(argsOnly = true) LightningBolt bolt) {
        DamageSource credited = bolt.getCause() != null
                ? DamageSource.playerAttack(bolt.getCause())
                : DamageSource.LIGHTNING_BOLT;
        boolean[] hurt = new boolean[1];
        WoldActiveFlags.IS_LIGHTNING_ATTACKING.runWithFlag(() -> hurt[0] = original.call(target, credited, amount));
        return hurt[0];
    }
}
