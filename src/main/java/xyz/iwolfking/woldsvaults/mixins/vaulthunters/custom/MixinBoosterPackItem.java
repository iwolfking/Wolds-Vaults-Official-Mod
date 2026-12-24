package xyz.iwolfking.woldsvaults.mixins.vaulthunters.custom;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.llamalad7.mixinextras.sugar.Local;
import iskallia.vault.config.card.BoosterPackConfig;
import iskallia.vault.core.card.Card;
import iskallia.vault.core.random.RandomSource;
import iskallia.vault.item.BoosterPackItem;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import xyz.iwolfking.woldsvaults.api.lib.IPlayerOutcomeHandler;

import java.util.List;

@Mixin(value = BoosterPackItem.class, remap = false)
public class MixinBoosterPackItem {

    @WrapOperation(
            method = "rollOutcomes(Lnet/minecraft/world/item/ItemStack;Lnet/minecraft/world/level/Level;Lnet/minecraft/world/entity/Entity;)Ljava/util/List;",
            at = @At(
                    value = "INVOKE",
                    target = "Liskallia/vault/config/card/BoosterPackConfig;getOutcomes(Ljava/lang/String;Liskallia/vault/core/random/RandomSource;)Ljava/util/List;"
            )
    )
    private static List<Card> woldsvaults$passHolderToOutcomes(
            BoosterPackConfig instance,
            String id,
            RandomSource random,
            Operation<List<Card>> original,
            @Local(argsOnly = true) Entity holder
    ) {
        if (holder instanceof Player player && instance instanceof IPlayerOutcomeHandler handler) {
            return handler.woldsVaults$getOutcomes(player, id, random);
        }

        return original.call(instance, id, random);
    }
}