package xyz.iwolfking.woldsvaults.datagen;

import iskallia.vault.VaultMod;
import iskallia.vault.config.TrinketConfig;
import iskallia.vault.gear.trinket.TrinketEffectRegistry;
import iskallia.vault.init.ModConfigs;
import iskallia.vault.init.ModItems;
import iskallia.vault.item.gear.TrinketItem;
import net.minecraft.data.DataGenerator;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.ItemStack;
import xyz.iwolfking.vhapi.api.datagen.AbstractAntiquesProvider;
import xyz.iwolfking.woldsvaults.WoldsVaults;

public class ModAntiquesProvider extends AbstractAntiquesProvider {
    protected ModAntiquesProvider(DataGenerator generator) {
        super(generator, WoldsVaults.MOD_ID);
    }

    @Override
    public void registerConfigs() {
        ModConfigs.TRINKET = new TrinketConfig().readConfig();
        replaceItemListRewards(VaultMod.id("lucky_cat_medallion"), itemStackBasicListBuilder -> {
            ModConfigs.TRINKET.TRINKETS.forEach((resourceLocation, trinket) -> {
                if(trinket.getColor() == 3304444) {
                    if(TrinketEffectRegistry.getEffect(resourceLocation) != null) {
                        itemStackBasicListBuilder.add(createTrinketStack(resourceLocation, 2, 30));
                    }
                }
            });
        });
    }

    private static ItemStack createTrinketStack(ResourceLocation trinketId, int state, int vaultUses) {
        ItemStack stack = new ItemStack(ModItems.TRINKET);
        CompoundTag tag = new CompoundTag();
        tag.putString("the_vault:trinket", trinketId.toString());
        tag.putInt("the_vault:state", state);
        tag.putInt("vaultUses", vaultUses);
        stack.setTag(tag);
        return stack;
    }
}
