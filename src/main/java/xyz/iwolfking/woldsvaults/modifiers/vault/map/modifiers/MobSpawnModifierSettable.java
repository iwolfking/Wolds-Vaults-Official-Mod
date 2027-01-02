package xyz.iwolfking.woldsvaults.modifiers.vault.map.modifiers;

import iskallia.vault.core.vault.modifier.spi.VaultModifier;
import net.minecraft.resources.ResourceLocation;
import xyz.iwolfking.woldsvaults.modifiers.vault.lib.SettableValueVaultModifier;

public class MobSpawnModifierSettable extends SettableValueVaultModifier<SettableValueVaultModifier.Properties> {
    public MobSpawnModifierSettable(ResourceLocation id, SettableValueVaultModifier.Properties properties, VaultModifier.Display display) {
        super(id, properties, display);
        this.setDescriptionFormatter((t, p, s) -> {
            return t.formatted((int)Math.abs(p.getValue() * (double)s * 100.0));
        });
    }

    public double spawnerAttemptBonus() {
        return this.properties.getValue();
    }
}
