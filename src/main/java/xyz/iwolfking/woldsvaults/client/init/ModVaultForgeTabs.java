package xyz.iwolfking.woldsvaults.client.init;

import iskallia.vault.VaultMod;
import iskallia.vault.client.gui.screen.canvas.CanvasBigSlot;
import iskallia.vault.client.gui.screen.canvas.CanvasIconStrip;
import iskallia.vault.container.VaultForgeContainer;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;
import xyz.iwolfking.vhapi.api.extensions.client.VaultForgeTabFactory;
import xyz.iwolfking.woldsvaults.WoldsVaults;
import xyz.iwolfking.woldsvaults.init.ModForgeRecipeTypes;

@OnlyIn(Dist.CLIENT)
public class ModVaultForgeTabs {
    private static final CanvasBigSlot.EmptyIcon EMPTY_FOCUS_ICON = new CanvasIconStrip(VaultMod.id("textures/gui/station/focus_outline.png"), 2000L);
    public static VaultForgeContainer.Tab WEAVING;
    public static VaultForgeContainer.Tab MYTHIC;

    public static void init() {
        WEAVING = VaultForgeTabFactory.INSTANCE.create(WoldsVaults.id("weaving"));
        MYTHIC = VaultForgeTabFactory.INSTANCE.create(WoldsVaults.id("mythic"));

        VaultForgeTabFactory.INSTANCE.associateTabWithRecipeType(WEAVING, ModForgeRecipeTypes.WEAVING);
        VaultForgeTabFactory.INSTANCE.associateTabWithRecipeGrid(WEAVING, new VaultForgeTabFactory.GridData("Trinket Pouches", "Trinket Pouch Recipes", EMPTY_FOCUS_ICON));
        VaultForgeTabFactory.INSTANCE.associateTabWithRecipeType(MYTHIC, ModForgeRecipeTypes.MYTHIC_FORGE);
        VaultForgeTabFactory.INSTANCE.associateTabWithRecipeGrid(MYTHIC, new VaultForgeTabFactory.GridData("Mythic Items", "Mythic Forge Recipes", EMPTY_FOCUS_ICON));
    }
}
