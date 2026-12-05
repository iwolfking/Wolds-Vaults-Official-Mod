package xyz.iwolfking.woldsvaults.config.recipes.forge;

import iskallia.vault.config.entry.ItemEntry;
import iskallia.vault.config.entry.recipe.ConfigForgeRecipe;
import net.minecraft.world.item.ItemStack;

import java.util.List;

public class ConfigMythicForgeRecipe extends ConfigForgeRecipe<MythicForgeRecipe> {
    public ConfigMythicForgeRecipe(ItemStack output) {
        super(output);
    }

    @Override
    public MythicForgeRecipe makeRecipe() {
        ItemStack out = this.output.createItemStack();
        List<ItemStack> in = this.inputs.stream().map(ItemEntry::createItemStack).toList();
        return new MythicForgeRecipe(this.id, out, in);
    }



}
