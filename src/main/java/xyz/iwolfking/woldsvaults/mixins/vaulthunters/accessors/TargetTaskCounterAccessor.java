package xyz.iwolfking.woldsvaults.mixins.vaulthunters.accessors;

import iskallia.vault.task.counter.TargetTaskCounter;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Invoker;

@Mixin(value = TargetTaskCounter.class, remap = false)
public interface TargetTaskCounterAccessor {
    @Invoker("scaleTargetForParty")
    void invokeScaleTargetForParty(double contribution, int extraPlayers, float baseMultiplier);

    @Invoker("scaleIntTarget")
    int invokeScaleIntTarget(int base, float multiplier);
}