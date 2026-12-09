package xyz.iwolfking.woldsvaults.datagen;

import iskallia.vault.VaultMod;
import iskallia.vault.core.world.generator.layout.ArchitectRoomEntry;
import iskallia.vault.init.ModBlocks;
import iskallia.vault.init.ModItems;
import iskallia.vault.item.data.InscriptionData;
import net.minecraft.data.DataGenerator;
import net.minecraft.world.item.ItemStack;
import xyz.iwolfking.vhapi.api.datagen.recipes.AbstractGearRecipesProvider;
import xyz.iwolfking.vhapi.api.datagen.recipes.AbstractInscriptionRecipesProvider;
import xyz.iwolfking.woldsvaults.WoldsVaults;

public class ModVaultGearRecipesProvider extends AbstractGearRecipesProvider {
    protected ModVaultGearRecipesProvider(DataGenerator generator) {
        super(generator, WoldsVaults.MOD_ID);
    }

    @Override
    public void registerConfigs() {

        add("wolds_gear_recipes", builder -> {
           builder.addRecipe(VaultMod.id("battlestaff"), xyz.iwolfking.woldsvaults.init.ModItems.BATTLESTAFF.getDefaultInstance(), itemStacks -> {
               itemStacks.add(new ItemStack(ModItems.VAULT_SCRAP, 16));
               itemStacks.add(new ItemStack(ModItems.PAINITE_GEM, 8));
               itemStacks.add(new ItemStack(ModItems.CHROMATIC_IRON_INGOT, 16));
               itemStacks.add(new ItemStack(ModItems.DRIFTWOOD, 64));
               itemStacks.add(new ItemStack(ModBlocks.VAULT_GOLD, 1));
           });
            builder.addRecipe(VaultMod.id("dagger"), xyz.iwolfking.woldsvaults.init.ModItems.DAGGER_MAIN.getDefaultInstance(), itemStacks -> {
                itemStacks.add(new ItemStack(ModItems.VAULT_SCRAP, 16));
                itemStacks.add(new ItemStack(ModItems.PAINITE_GEM, 8));
                itemStacks.add(new ItemStack(ModItems.CHROMATIC_IRON_INGOT, 16));
                itemStacks.add(new ItemStack(ModItems.CARBON, 8));
                itemStacks.add(new ItemStack(ModBlocks.VAULT_GOLD, 1));
            });
            builder.addRecipe(VaultMod.id("scepter"), xyz.iwolfking.woldsvaults.init.ModItems.SCEPTER.getDefaultInstance(), itemStacks -> {
                itemStacks.add(new ItemStack(ModItems.VAULT_SCRAP, 16));
                itemStacks.add(new ItemStack(ModItems.PAINITE_GEM, 8));
                itemStacks.add(new ItemStack(ModItems.VAULT_DIAMOND, 4));
                itemStacks.add(new ItemStack(ModItems.WUTODIE_GEM, 8));
                itemStacks.add(new ItemStack(ModBlocks.VAULT_GOLD, 1));
            });
           builder.addRecipe(VaultMod.id("trident"), xyz.iwolfking.woldsvaults.init.ModItems.TRIDENT.getDefaultInstance(), itemStacks -> {
                itemStacks.add(new ItemStack(ModItems.VAULT_SCRAP, 16));
                itemStacks.add(new ItemStack(ModItems.PAINITE_GEM, 8));
                itemStacks.add(new ItemStack(ModItems.VAULT_DIAMOND, 3));
                itemStacks.add(new ItemStack(ModItems.DRIFTWOOD, 64));
                itemStacks.add(new ItemStack(ModBlocks.VAULT_GOLD, 1));
            });
            builder.addRecipe(VaultMod.id("rod"), xyz.iwolfking.woldsvaults.init.ModItems.VAULT_ROD.getDefaultInstance(), itemStacks -> {
                itemStacks.add(new ItemStack(ModItems.VAULT_SCRAP, 16));
                itemStacks.add(new ItemStack(ModItems.PAINITE_GEM, 8));
                itemStacks.add(new ItemStack(ModItems.CHROMATIC_IRON_INGOT, 8));
                itemStacks.add(new ItemStack(ModItems.DRIFTWOOD, 128));
                itemStacks.add(new ItemStack(ModBlocks.VAULT_GOLD, 1));
            });
            builder.addRecipe(VaultMod.id("rang"), xyz.iwolfking.woldsvaults.init.ModItems.RANG.getDefaultInstance(), itemStacks -> {
                itemStacks.add(new ItemStack(ModItems.VAULT_SCRAP, 16));
                itemStacks.add(new ItemStack(ModItems.PAINITE_GEM, 8));
                itemStacks.add(new ItemStack(ModItems.CHROMATIC_IRON_INGOT, 16));
                itemStacks.add(new ItemStack(ModItems.DRIFTWOOD, 64));
                itemStacks.add(new ItemStack(ModBlocks.VAULT_GOLD, 1));
            });
            builder.addRecipe(VaultMod.id("plushie"), xyz.iwolfking.woldsvaults.init.ModItems.PLUSHIE.getDefaultInstance(), itemStacks -> {
                itemStacks.add(new ItemStack(ModItems.VAULT_SCRAP, 16));
                itemStacks.add(new ItemStack(ModItems.PAINITE_GEM, 8));
                itemStacks.add(new ItemStack(ModItems.MAGIC_SILK, 16));
                itemStacks.add(new ItemStack(ModItems.VAULT_DIAMOND, 4));
                itemStacks.add(new ItemStack(ModBlocks.VAULT_GOLD, 1));
            });
            builder.addRecipe(VaultMod.id("loot_sack"), xyz.iwolfking.woldsvaults.init.ModItems.LOOT_SACK.getDefaultInstance(), itemStacks -> {
                itemStacks.add(new ItemStack(ModItems.VAULT_SCRAP, 16));
                itemStacks.add(new ItemStack(ModItems.PAINITE_GEM, 8));
                itemStacks.add(new ItemStack(ModItems.MAGIC_SILK, 16));
                itemStacks.add(new ItemStack(ModItems.VAULT_ESSENCE, 64));
                itemStacks.add(new ItemStack(ModBlocks.VAULT_GOLD, 1));
            });
        });
    }
}

