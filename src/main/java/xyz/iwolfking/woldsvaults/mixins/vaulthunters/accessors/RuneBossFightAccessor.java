package xyz.iwolfking.woldsvaults.mixins.vaulthunters.accessors;

import iskallia.vault.core.vault.objective.rune.RuneBossFight;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin(value = RuneBossFight.class, remap = false)
public interface RuneBossFightAccessor {
    @Accessor("phase")
    void setPhase(RuneBossFight.Phase phase);

    @Accessor("fedFury")
    void setFedFury(int fedFury);

    @Accessor("crateTier")
    void setCrateTier(int crateTier);

    @Accessor("phaseTicks")
    void setPhaseTicks(int phaseTicks);
}