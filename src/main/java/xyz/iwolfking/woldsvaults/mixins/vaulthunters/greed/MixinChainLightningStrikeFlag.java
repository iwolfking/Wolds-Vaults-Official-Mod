package xyz.iwolfking.woldsvaults.mixins.vaulthunters.greed;

import com.llamalad7.mixinextras.injector.wrapmethod.WrapMethod;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import iskallia.vault.skill.ability.effect.ChainLightningAbility;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import org.spongepowered.asm.mixin.Mixin;
import xyz.iwolfking.woldsvaults.events.WoldActiveFlags;

@Mixin(value = ChainLightningAbility.ChainLightningProjectile.class, remap = false)
public class MixinChainLightningStrikeFlag {
    /** Marks the hits of a Lightning Strike, the strike and its spread, as lightning. */
    @WrapMethod(method = "applyLightningDamage")
    private void woldsvaults$flagLightning(LivingEntity target, float damage, Player player, Operation<Void> original) {
        WoldActiveFlags.IS_LIGHTNING_ATTACKING.runWithFlag(() -> original.call(target, damage, player));
    }
}
