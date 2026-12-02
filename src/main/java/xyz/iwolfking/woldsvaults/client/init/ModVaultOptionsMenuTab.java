package xyz.iwolfking.woldsvaults.client.init;

import iskallia.vault.client.gui.screen.options.OptionsIcons;
import iskallia.vault.client.gui.screen.options.OptionsMenuTab;
import xyz.iwolfking.vhapi.api.extensions.client.OptionsMenuTabFactory;
import xyz.iwolfking.woldsvaults.WoldsVaults;

public class ModVaultOptionsMenuTab {
    public static OptionsMenuTab WOLDS_TAB;

    public static void init() {
        WOLDS_TAB = OptionsMenuTabFactory.INSTANCE.create(WoldsVaults.id("wolds_tab"), "Wold's Vaults", OptionsIcons.of("wolds"));
    }
}
