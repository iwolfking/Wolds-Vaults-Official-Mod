package xyz.iwolfking.woldsvaults.config.recipes.forge;

import com.google.gson.annotations.Expose;
import iskallia.vault.config.recipe.ForgeRecipesConfig;
import iskallia.vault.init.ModItems;
import net.minecraft.world.item.ItemStack;
import xyz.iwolfking.woldsvaults.init.ModBlocks;
import xyz.iwolfking.woldsvaults.init.ModForgeRecipeTypes;

import java.util.ArrayList;
import java.util.List;

public class MythicRecipesConfig extends ForgeRecipesConfig<ConfigMythicForgeRecipe, MythicForgeRecipe>
{

    @Expose
    private final List<ConfigMythicForgeRecipe> mythicRecipes = new ArrayList<>();

    public MythicRecipesConfig() {
        super(ModForgeRecipeTypes.MYTHIC_FORGE);
    }

    protected void reset() {
        ConfigMythicForgeRecipe basicPouch1 = new ConfigMythicForgeRecipe(xyz.iwolfking.woldsvaults.init.ModItems.ZEPHYR_CHARM.getDefaultInstance());
        basicPouch1.addInput(new ItemStack(ModItems.TRINKET_SCRAP, 9));
        basicPouch1.addInput(new ItemStack(xyz.iwolfking.woldsvaults.init.ModItems.WOLD_STAR_CHUNK, 3));
        basicPouch1.addInput(new ItemStack(xyz.iwolfking.woldsvaults.init.ModItems.CHUNK_OF_POWER, 3));
        basicPouch1.addInput(new ItemStack(ModItems.OMEGA_POG, 3));
        basicPouch1.addInput(new ItemStack(ModBlocks.PRISMATIC_FIBER_BLOCK, 9));
        mythicRecipes.add(basicPouch1);

    }

    public List<ConfigMythicForgeRecipe> getConfigRecipes() {
        return this.mythicRecipes;
    }
}
