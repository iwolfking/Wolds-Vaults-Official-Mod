package xyz.iwolfking.woldsvaults.client.init;

import iskallia.vault.container.VaultForgeContainer;
import xyz.iwolfking.vhapi.api.extensions.client.VaultForgeTabFactory;
import xyz.iwolfking.woldsvaults.WoldsVaults;

public class ModVaultForgeTabs {
    public static VaultForgeContainer.Tab WEAVING;

    public static void init() {
        WEAVING = VaultForgeTabFactory.INSTANCE.create(WoldsVaults.id("weaving"));
    }
}
