package xyz.iwolfking.woldsvaults.recipes.crystal;

import iskallia.vault.VaultMod;
import iskallia.vault.core.vault.modifier.VaultModifierStack;
import iskallia.vault.core.vault.modifier.registry.VaultModifierRegistry;
import iskallia.vault.core.vault.modifier.spi.VaultModifier;
import iskallia.vault.init.ModItems;
import iskallia.vault.item.CompanionItem;
import iskallia.vault.item.crystal.VaultCrystalItem;
import mezz.jei.api.registration.IRecipeRegistration;
import net.minecraft.world.item.ItemStack;
import xyz.iwolfking.vhapi.integration.jevh.categories.CrystalWorkbenchRecipeCategory;
import xyz.iwolfking.vhapi.integration.jevh.lib.CrystalWorkbenchRecipe;
import xyz.iwolfking.woldsvaults.WoldsVaults;
import xyz.iwolfking.woldsvaults.api.util.CrystalDataUtils;
import xyz.iwolfking.woldsvaults.recipes.crystal.lib.AbstractCrystalModificationRecipe;

import java.util.List;

public class CompanionCrystalRecipe extends AbstractCrystalModificationRecipe<CompanionItem> {
    @Override
    protected CompanionItem getCraftingIngredient() {
        return ModItems.COMPANION;
    }

    @Override
    @SuppressWarnings("removal")
    public void onRegisterJEI(IRecipeRegistration registry) {
        ItemStack companion = new ItemStack(ModItems.COMPANION);

        ItemStack crystalOutput = VaultCrystalItem.create(crystalData -> {
            VaultModifier<?> noCompanion = VaultModifierRegistry.get(VaultMod.id("no_companion"));
            if (noCompanion != null) {
                CrystalDataUtils.addModifierByCraftingIfNotPresent(new VaultModifierStack(noCompanion, 1), crystalData);
            }

            VaultModifier<?> solo = VaultModifierRegistry.get(WoldsVaults.id("solo"));
            if (solo != null) {
                CrystalDataUtils.addModifierByCraftingIfNotPresent(new VaultModifierStack(solo, 1), crystalData);
            }
        });

        registry.addRecipes(
                List.of(new CrystalWorkbenchRecipe(
                        companion,
                        crystalOutput,
                        List.of(
                                "Adds your Companion's relic modifiers onto your Crystal",
                                "Crystal will be locked to 1 player with disabled companions",
                                "Puts Companion on cooldown",
                                "Max Companions: 1 + (Crystal Level / 25)"
                        )
                )),
                CrystalWorkbenchRecipeCategory.UID
        );
    }
}