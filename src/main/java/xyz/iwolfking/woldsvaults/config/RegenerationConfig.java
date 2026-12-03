package xyz.iwolfking.woldsvaults.config;

import com.google.gson.annotations.Expose;
import iskallia.vault.config.Config;

import javax.annotation.Nullable;

/**
 * Regeneration past the level where vanilla heals every tick, generated as
 * {@code vault_configs/regeneration/regeneration.json}. Each level above that adds {@code healPerExtraLevel} health
 * to every heal a player's Regeneration gives.
 */
public class RegenerationConfig extends Config implements WoldsTable {
    @Expose public float healPerExtraLevel;

    @Override
    public String getName() {
        return "regeneration";
    }

    @Override
    protected void reset() {
    }

    @Nullable
    @Override
    public String validate() {
        if (!(this.healPerExtraLevel >= 0.0F) || !Float.isFinite(this.healPerExtraLevel)) {
            return "the heal per extra level is negative or not finite";
        }
        return null;
    }
}
