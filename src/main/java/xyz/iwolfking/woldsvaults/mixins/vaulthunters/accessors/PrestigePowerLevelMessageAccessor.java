package xyz.iwolfking.woldsvaults.mixins.vaulthunters.accessors;

import iskallia.vault.network.message.PrestigePowerLevelMessage;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin(value = PrestigePowerLevelMessage.class, remap = false)
public interface PrestigePowerLevelMessageAccessor {
    @Accessor("prestigePowerName")
    String getPrestigePowerName();

    @Accessor("isUpgrade")
    boolean isUpgrade();
}