package xyz.iwolfking.woldsvaults.mixins.vaulthunters.greed;

import com.llamalad7.mixinextras.injector.wrapmethod.WrapMethod;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import iskallia.vault.entity.entity.VaultFireball;
import net.minecraft.world.phys.Vec3;
import org.spongepowered.asm.mixin.Mixin;
import xyz.iwolfking.woldsvaults.events.WoldActiveFlags;

@Mixin(value = VaultFireball.class, remap = false)
public class MixinVaultFireballExplosionFlag {
    /** Marks the hits of a fireball's blast (a Fireball Volley's end, a delayed or grounded fireball) as an explosion. */
    @WrapMethod(method = "explode")
    private void woldsvaults$flagExplosion(Vec3 pos, Operation<Void> original) {
        WoldActiveFlags.IS_EXPLOSION_ATTACKING.runWithFlag(() -> original.call(pos));
    }
}
