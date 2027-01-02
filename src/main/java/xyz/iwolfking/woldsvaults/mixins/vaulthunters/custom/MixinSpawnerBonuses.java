package xyz.iwolfking.woldsvaults.mixins.vaulthunters.custom;

import iskallia.vault.core.vault.Modifiers;
import iskallia.vault.core.vault.Vault;
import iskallia.vault.core.vault.wave.SpawnerBonuses;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import xyz.iwolfking.woldsvaults.modifiers.vault.map.modifiers.MobSpawnModifierSettable;

@Mixin(value = SpawnerBonuses.class, remap = false)
public class MixinSpawnerBonuses {
    /** VH only sums its own spawner modifier classes. */
    @Inject(method = "attempts", at = @At("RETURN"), cancellable = true)
    private static void addSettableSpawnerModifiers(Vault vault, CallbackInfoReturnable<Double> cir) {
        if (!vault.has(Vault.MODIFIERS)) {
            return;
        }

        Modifiers modifiers = vault.get(Vault.MODIFIERS);
        double bonus = cir.getReturnValue();
        for (MobSpawnModifierSettable modifier : modifiers.getModifiersOfType(MobSpawnModifierSettable.class)) {
            bonus += modifier.spawnerAttemptBonus() * modifiers.countLiveEntries(modifier);
        }
        cir.setReturnValue(bonus);
    }
}
