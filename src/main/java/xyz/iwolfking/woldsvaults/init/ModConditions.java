package xyz.iwolfking.woldsvaults.init;

import xyz.iwolfking.vhapi.api.lib.core.conditions.ConfigFlagConditions;
import xyz.iwolfking.woldsvaults.WoldsVaults;
import xyz.iwolfking.woldsvaults.config.forge.WoldsVaultsConfig;

public class ModConditions {
    public static String DISABLE_SEASONAL_THEMES = WoldsVaults.id("disable_seasonal_themes").toString();

    public static void init() {
        ConfigFlagConditions.register(DISABLE_SEASONAL_THEMES, WoldsVaultsConfig.SERVER.disableSeasonalThemes);
    }

}
