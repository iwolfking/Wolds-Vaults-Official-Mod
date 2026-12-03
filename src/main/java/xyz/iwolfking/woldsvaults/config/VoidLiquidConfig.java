package xyz.iwolfking.woldsvaults.config;

import com.google.gson.annotations.Expose;
import iskallia.vault.config.Config;
import xyz.iwolfking.woldsvaults.api.core.WoldLogger;
import xyz.iwolfking.woldsvaults.init.ModConfigs;

import javax.annotation.Nullable;

/**
 * What void liquid does to a player standing in it, generated as {@code vault_configs/hazards/void_liquid.json}.
 * Each tick in the liquid sets Time Acceleration of level timeAccelerationAmplifier for timeAccelerationTicks, so the
 * vault timer speeds up only while the player is in it. Blindness lasts blindnessTicks and is renewed once it has
 * fewer than blindnessRefreshTicks left.
 */
public class VoidLiquidConfig extends Config implements WoldsTable {
    @Expose public int timeAccelerationAmplifier;
    @Expose public int timeAccelerationTicks;
    @Expose public int blindnessTicks;
    @Expose public int blindnessRefreshTicks;

    /** The installed table, or null (logged once) until it is installed; callers then keep the base mod's behavior. */
    @Nullable
    public static VoidLiquidConfig installed() {
        VoidLiquidConfig config = ModConfigs.VOID_LIQUID;
        if (config == null) {
            WoldLogger.errorOnce("void_liquid_table", "Void liquid was entered before the hazards/void_liquid table was installed; it keeps the base mod's lingering time drain until it is");
        }
        return config;
    }

    @Override
    public String getName() {
        return "void_liquid";
    }

    @Override
    protected void reset() {
    }

    @Nullable
    @Override
    public String validate() {
        if (this.timeAccelerationAmplifier < 0) {
            return "timeAccelerationAmplifier is negative";
        }
        if (this.timeAccelerationTicks < 2) {
            return "timeAccelerationTicks is below 2, so the effect would lapse between ticks";
        }
        if (this.blindnessTicks <= 0 || this.blindnessRefreshTicks < 0 || this.blindnessRefreshTicks >= this.blindnessTicks) {
            return "blindnessTicks is not positive or blindnessRefreshTicks is not below it";
        }
        return null;
    }
}
