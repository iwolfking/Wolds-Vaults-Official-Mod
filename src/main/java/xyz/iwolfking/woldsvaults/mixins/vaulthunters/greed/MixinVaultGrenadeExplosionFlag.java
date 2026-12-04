package xyz.iwolfking.woldsvaults.mixins.vaulthunters.greed;

import com.llamalad7.mixinextras.injector.wrapmethod.WrapMethod;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import iskallia.vault.entity.entity.VaultGrenade;
import net.minecraft.server.level.ServerPlayer;
import org.spongepowered.asm.mixin.Mixin;
import xyz.iwolfking.woldsvaults.events.WoldActiveFlags;

@Mixin(value = VaultGrenade.class, remap = false)
public class MixinVaultGrenadeExplosionFlag {
    /** Marks every hit of a Chaos Cube or Sticky Cube blast, its ability power bonus included, as an explosion. */
    @WrapMethod(method = "createSafeExplosion")
    private void woldsvaults$flagExplosion(ServerPlayer player, double x, double y, double z, float radius,
                                           Operation<Void> original) {
        WoldActiveFlags.IS_EXPLOSION_ATTACKING.runWithFlag(() -> original.call(player, x, y, z, radius));
    }
}
