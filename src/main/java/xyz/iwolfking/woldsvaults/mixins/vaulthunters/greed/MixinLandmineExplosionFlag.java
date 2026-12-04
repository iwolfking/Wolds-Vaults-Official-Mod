package xyz.iwolfking.woldsvaults.mixins.vaulthunters.greed;

import com.llamalad7.mixinextras.injector.wrapmethod.WrapMethod;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import iskallia.vault.block.entity.LandmineBlockEntity;
import org.spongepowered.asm.mixin.Mixin;
import xyz.iwolfking.woldsvaults.events.WoldActiveFlags;

@Mixin(value = LandmineBlockEntity.class, remap = false)
public class MixinLandmineExplosionFlag {
    /** Marks the hits of a detonating Landmine as an explosion. */
    @WrapMethod(method = "explode")
    private void woldsvaults$flagExplosion(Operation<Void> original) {
        WoldActiveFlags.IS_EXPLOSION_ATTACKING.runWithFlag(original::call);
    }
}
