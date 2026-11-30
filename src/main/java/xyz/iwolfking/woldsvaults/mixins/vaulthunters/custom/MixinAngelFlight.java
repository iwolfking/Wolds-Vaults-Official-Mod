package xyz.iwolfking.woldsvaults.mixins.vaulthunters.custom;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.llamalad7.mixinextras.sugar.Local;
import iskallia.vault.skill.base.Skill;
import iskallia.vault.skill.expertise.type.AngelExpertise;
import iskallia.vault.world.AngelFlight;
import iskallia.vault.world.data.PlayerExpertisesData;
import iskallia.vault.world.data.PlayerResearchesData;
import net.minecraft.server.level.ServerPlayer;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Overwrite;
import org.spongepowered.asm.mixin.injection.At;
import xyz.iwolfking.woldsvaults.init.ModGameRules;

import java.util.Optional;

@Mixin(value = AngelFlight.class, remap = false)
public abstract class MixinAngelFlight {

    @WrapOperation(
            method = "isFlightAllowed(Lnet/minecraft/server/level/ServerPlayer;)Z",
            at = @At(
                    value = "INVOKE",
                    target = "Ljava/util/Optional;isPresent()Z"
            )
    )
    private static boolean woldsvaults$checkVaultFlightGamerule(
            Optional<?> instance,
            Operation<Boolean> original,
            @Local(argsOnly = true) ServerPlayer player
    ) {
        if (original.call(instance) && player.getLevel().getGameRules().getBoolean(ModGameRules.ALLOW_FLIGHT_IN_VAULTS)) {
            return false;
        }

        return original.call(instance);
    }

    /**
     * @author iwolfking
     * @reason Angel checks research instead of Expertise
     */
    @Overwrite
    private static boolean hasAngelExpertise(ServerPlayer player) {
        return PlayerResearchesData.get(player.getLevel()).getResearches(player).isResearched("Angel");
    }
}