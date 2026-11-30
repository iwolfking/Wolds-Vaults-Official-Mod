package xyz.iwolfking.woldsvaults.mixins.vaulthunters.custom;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import iskallia.vault.config.card.BoosterPackConfig;
import iskallia.vault.core.card.Card;
import iskallia.vault.core.random.JavaRandom;
import iskallia.vault.core.random.RandomSource;
import iskallia.vault.core.util.WeightedList;
import iskallia.vault.skill.base.Skill;
import iskallia.vault.skill.tree.ExpertiseTree;
import iskallia.vault.world.data.PlayerExpertisesData;
import net.minecraft.world.entity.player.Player;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import xyz.iwolfking.woldsvaults.api.lib.IPlayerOutcomeHandler;
import xyz.iwolfking.woldsvaults.expertises.GamblerExpertise;

import java.util.List;
import java.util.Optional;
import java.util.concurrent.atomic.AtomicInteger;

@Mixin(value = BoosterPackConfig.class, remap = false)
public abstract class MixinBoosterPackConfig implements IPlayerOutcomeHandler {

    @Shadow
    public abstract List<Card> getOutcomes(String id, RandomSource random);

    @Unique
    private static Player woldsVaults$playerRef = null;

    @Unique
    private static String woldsVaults$packIdRef = null;

    @Unique
    private static RandomSource woldsVaults$randomRef = null;

    @Override
    public List<Card> woldsVaults$getOutcomes(Player player, String id, RandomSource random) {
        String prevId = woldsVaults$packIdRef;
        RandomSource prevRandom = woldsVaults$randomRef;
        woldsVaults$packIdRef = id;
        woldsVaults$randomRef = random;
        try {
            return woldsVaults$getOutcomes(player);
        } finally {
            woldsVaults$packIdRef = prevId;
            woldsVaults$randomRef = prevRandom;
        }
    }

    @Override
    public List<Card> woldsVaults$getOutcomes(Player player) {
        Player prevPlayer = woldsVaults$playerRef;
        woldsVaults$playerRef = player;
        try {
            String id = woldsVaults$packIdRef != null ? woldsVaults$packIdRef : "the_vault:default";
            RandomSource random = woldsVaults$randomRef != null ? woldsVaults$randomRef : JavaRandom.ofNanoTime();
            return this.getOutcomes(id, random);
        } finally {
            woldsVaults$playerRef = prevPlayer;
        }
    }

    @WrapOperation(
            method = "getOutcomes(Ljava/lang/String;Liskallia/vault/core/random/RandomSource;)Ljava/util/List;",
            at = @At(
                    value = "INVOKE",
                    target = "Liskallia/vault/core/util/WeightedList;getRandom(Liskallia/vault/core/random/RandomSource;)Ljava/util/Optional;"
            )
    )
    private <T> Optional<T> addGamblerExpertise(WeightedList<T> instance, RandomSource random, Operation<Optional<T>> original) {
        RandomSource effectiveRandom = random != null ? random : JavaRandom.ofNanoTime();
        Optional<T> result = original.call(instance, effectiveRandom);
        Player player = woldsVaults$playerRef;
        if (player == null || player.getServer() == null || result.isEmpty() || !(result.get() instanceof Integer baseRolls)) {
            return result;
        }

        ExpertiseTree tree = PlayerExpertisesData.get(player.getServer()).getExpertises(player);
        AtomicInteger addedRolls = new AtomicInteger(0);
        tree.getAll(GamblerExpertise.class, Skill::isUnlocked)
                .forEach(expertise -> addedRolls.addAndGet(expertise.getAdditionalChoices()));

        if (addedRolls.get() == 0) {
            return result;
        }

        @SuppressWarnings("unchecked")
        T updated = (T) Integer.valueOf(baseRolls + addedRolls.get());
        return Optional.of(updated);
    }
}