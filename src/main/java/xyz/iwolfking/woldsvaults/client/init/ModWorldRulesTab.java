package xyz.iwolfking.woldsvaults.client.init;

import iskallia.vault.client.gui.screen.options.OptionsIcons;
import iskallia.vault.client.gui.screen.options.WorldRulesTab;
import xyz.iwolfking.vhapi.api.extensions.client.WorldRulesTabFactory;
import xyz.iwolfking.woldsvaults.WoldsVaults;

public class ModWorldRulesTab {
    public static WorldRulesTab WOLDS_TAB;

    public static void init() {
        WOLDS_TAB = WorldRulesTabFactory.INSTANCE.create(WoldsVaults.id("wolds_tab"), "Wold's Vaults", OptionsIcons.of("wolds"));
    }
}
