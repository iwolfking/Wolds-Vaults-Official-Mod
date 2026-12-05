package xyz.iwolfking.woldsvaults.config.recipes.forge;

import iskallia.vault.client.data.ClientGreedData;
import iskallia.vault.config.recipe.ForgeRecipeType;
import iskallia.vault.container.oversized.OverSizedItemStack;
import iskallia.vault.gear.crafting.recipe.VaultForgeRecipe;
import iskallia.vault.world.data.PlayerGreedData;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import xyz.iwolfking.woldsvaults.init.ModForgeRecipeTypes;

import java.util.List;

public class MythicForgeRecipe extends VaultForgeRecipe {

    public MythicForgeRecipe(ResourceLocation id, ItemStack output, List<ItemStack> inputs) {
        super(ModForgeRecipeTypes.MYTHIC_FORGE, id, output, inputs);
    }

    public MythicForgeRecipe(Object o, Object o1) {
        super(ModForgeRecipeTypes.MYTHIC_FORGE, (ResourceLocation) o, (ItemStack) o1);
    }

    @Override
    public ForgeRecipeType getType() {
        return super.getType();
    }

    @Override
    public ItemStack createOutput(List<OverSizedItemStack> consumed, ServerPlayer crafter, int vaultLevel) {
        return super.createOutput(consumed, crafter, vaultLevel);
    }

    @Override
    public boolean canCraft(Player player, int level) {
        if(player.isCreative()) {
            return true;
        }

        if (player instanceof ServerPlayer sPlayer) {
            PlayerGreedData greedData = PlayerGreedData.get(sPlayer.server);
            return greedData.get(player).hasCompletedHerald();
        }

        else return ClientGreedData.isCompletedHerald();
    }
}
