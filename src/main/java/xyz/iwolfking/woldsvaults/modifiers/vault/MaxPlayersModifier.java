package xyz.iwolfking.woldsvaults.modifiers.vault;

import com.google.gson.annotations.Expose;
import iskallia.vault.core.vault.modifier.spi.VaultModifier;
import net.minecraft.resources.ResourceLocation;

public class MaxPlayersModifier extends VaultModifier<MaxPlayersModifier.Properties> {

    public MaxPlayersModifier(ResourceLocation id, Properties properties, Display display) {
        super(id, properties, display);
    }

    public int getMaxPlayers() {
        return this.properties.getMaxPlayers();
    }

    public static class Properties {
        @Expose
        private final int maxPlayers;

        public Properties(int maxPlayers) {
            this.maxPlayers = maxPlayers;
        }

        public int getMaxPlayers() {
            return this.maxPlayers;
        }
    }
}