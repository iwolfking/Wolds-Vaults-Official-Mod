package xyz.iwolfking.woldsvaults.integration.jei;

import com.ibm.icu.impl.Pair;
import com.simibubi.create.AllItems;
import dev.attackeight.just_enough_vh.jei.ForgeItem;
import dev.attackeight.just_enough_vh.jei.JEIRecipeProvider;
import dev.attackeight.just_enough_vh.jei.RecyclerRecipe;
import dev.attackeight.just_enough_vh.jei.TheVaultJEIPlugin;
import dev.attackeight.just_enough_vh.jei.category.ForgeItemRecipeCategory;
import iskallia.vault.VaultMod;
import iskallia.vault.config.ShopPedestalConfig;
import iskallia.vault.config.VaultModifierPoolsConfig;
import iskallia.vault.config.entry.IntRangeEntry;
import iskallia.vault.config.entry.LevelEntryList;
import iskallia.vault.config.entry.recipe.ConfigForgeRecipe;
import iskallia.vault.core.card.CardEntry;
import iskallia.vault.core.card.modifier.card.TaskLootCardModifier;
import iskallia.vault.core.random.ChunkRandom;
import iskallia.vault.core.world.loot.LootPool;
import iskallia.vault.core.world.loot.entry.LootEntry;
import iskallia.vault.gear.VaultGearRarity;
import iskallia.vault.gear.attribute.VaultGearAttribute;
import iskallia.vault.gear.crafting.recipe.VaultForgeRecipe;
import iskallia.vault.gear.data.VaultGearData;
import iskallia.vault.gear.item.VaultGearItem;
import iskallia.vault.gear.trinket.TrinketEffect;
import iskallia.vault.gear.trinket.TrinketEffectRegistry;
import iskallia.vault.item.gear.TrinketItem;
import iskallia.vault.util.StringUtils;
import iskallia.vault.world.VaultDifficulty;
import jeresources.util.LootTableHelper;
import mezz.jei.api.IModPlugin;
import mezz.jei.api.JeiPlugin;
import mezz.jei.api.helpers.IGuiHelper;
import mezz.jei.api.ingredients.subtypes.IIngredientSubtypeInterpreter;
import mezz.jei.api.ingredients.subtypes.UidContext;
import mezz.jei.api.recipe.RecipeType;
import mezz.jei.api.registration.IRecipeCatalystRegistration;
import mezz.jei.api.registration.IRecipeCategoryRegistration;
import mezz.jei.api.registration.IRecipeRegistration;
import mezz.jei.api.registration.ISubtypeRegistration;
import net.mehvahdjukaar.cagerium.Cagerium;
import net.minecraft.ChatFormatting;
import net.minecraft.client.Minecraft;
import net.minecraft.core.Registry;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.ListTag;
import net.minecraft.nbt.StringTag;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.MutableComponent;
import net.minecraft.network.chat.TextComponent;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.ItemLike;
import net.minecraft.world.level.block.Blocks;
import net.minecraftforge.fluids.FluidStack;
import net.minecraftforge.fml.ModList;
import org.jetbrains.annotations.NotNull;
import shadows.gateways.gate.Gateway;
import shadows.gateways.gate.GatewayManager;
import shadows.gateways.gate.Reward;
import xyz.iwolfking.vhapi.api.registry.CapstoneRecipeRegistry;
import xyz.iwolfking.vhapi.api.util.ConditionalModUtils;
import xyz.iwolfking.vhapi.api.util.ResourceLocUtils;
import xyz.iwolfking.vhapi.integration.jevh.LabeledLootInfo;
import xyz.iwolfking.vhapi.integration.jevh.LabeledLootInfoRecipeCategory;
import xyz.iwolfking.vhapi.integration.jevh.VHAPIJEIPlugin;
import xyz.iwolfking.woldsvaults.WoldsVaults;
import xyz.iwolfking.woldsvaults.api.core.WoldLogger;
import xyz.iwolfking.woldsvaults.config.ThemeModifiersConfig;
import xyz.iwolfking.woldsvaults.config.lib.GenericLootableConfig;
import xyz.iwolfking.woldsvaults.config.lib.GenericShopPedestalConfig;
import xyz.iwolfking.woldsvaults.init.*;
import xyz.iwolfking.woldsvaults.integration.jei.category.*;
import xyz.iwolfking.woldsvaults.integration.jei.category.lib.GenericLootableBoxCategory;
import xyz.iwolfking.woldsvaults.integration.jei.category.lib.ShopTierCategory;
import xyz.iwolfking.woldsvaults.integration.jei.compat.CageriumJEIProvider;
import xyz.iwolfking.woldsvaults.integration.mekanism.recipe.jei.MekanismJEIProvider;
import xyz.iwolfking.woldsvaults.items.CombinedTrinketItem;
import xyz.iwolfking.woldsvaults.items.LayoutModificationItem;
import xyz.iwolfking.woldsvaults.mixins.vaulthunters.accessors.TaskLootCardModifierConfigAccessor;
import xyz.iwolfking.woldsvaults.recipes.lib.TrinketFusionRecipe;

import javax.annotation.Nullable;
import java.util.*;
import java.util.concurrent.atomic.AtomicInteger;

import static mezz.jei.api.recipe.RecipeIngredientRole.INPUT;
import static mezz.jei.api.recipe.RecipeIngredientRole.OUTPUT;

@JeiPlugin
@SuppressWarnings("unused")
public class WoldsVaultsJeiPlugin implements IModPlugin {

    public static final RecipeType<GenericLootableBoxCategory.GenericLootableConfigPage> CATALYST_BOX = RecipeType.create(WoldsVaults.MOD_ID, "catalyst_box", GenericLootableBoxCategory.GenericLootableConfigPage.class);
    public static final RecipeType<GenericLootableBoxCategory.GenericLootableConfigPage> INSCRIPTION_BOX = RecipeType.create(WoldsVaults.MOD_ID, "inscription_box", GenericLootableBoxCategory.GenericLootableConfigPage.class);
    public static final RecipeType<GenericLootableBoxCategory.GenericLootableConfigPage> AUGMENT_BOX = RecipeType.create(WoldsVaults.MOD_ID, "augment_box", GenericLootableBoxCategory.GenericLootableConfigPage.class);
    public static final RecipeType<GenericLootableBoxCategory.GenericLootableConfigPage> SUPPLY_BOX = RecipeType.create(WoldsVaults.MOD_ID, "supply_box", GenericLootableBoxCategory.GenericLootableConfigPage.class);
    public static final RecipeType<GenericLootableBoxCategory.GenericLootableConfigPage> GEM_BOX = RecipeType.create(WoldsVaults.MOD_ID, "gem_box", GenericLootableBoxCategory.GenericLootableConfigPage.class);
    public static final RecipeType<GenericLootableBoxCategory.GenericLootableConfigPage> OMEGA_BOX = RecipeType.create(WoldsVaults.MOD_ID, "omega_box", GenericLootableBoxCategory.GenericLootableConfigPage.class);
    public static final RecipeType<GenericLootableBoxCategory.GenericLootableConfigPage> ENIGMA_EGG = RecipeType.create(WoldsVaults.MOD_ID, "enigma_egg", GenericLootableBoxCategory.GenericLootableConfigPage.class);
    public static final RecipeType<GenericLootableBoxCategory.GenericLootableConfigPage> VAULTAR_BOX = RecipeType.create(WoldsVaults.MOD_ID, "vaultar_box", GenericLootableBoxCategory.GenericLootableConfigPage.class);
    public static final RecipeType<GenericLootableBoxCategory.GenericLootableConfigPage> GATEWAY_PEARL = RecipeType.create(WoldsVaults.MOD_ID, "gateway_pearl", GenericLootableBoxCategory.GenericLootableConfigPage.class);

    public static final RecipeType<ShopPedestalConfig.ShopTier> ETCHING_SHOP_PEDESTAL = RecipeType.create(WoldsVaults.MOD_ID, "etching_shop_pedestal", ShopPedestalConfig.ShopTier.class);
    public static final RecipeType<ShopPedestalConfig.ShopTier> GOD_SHOP_PEDESTAL = RecipeType.create(WoldsVaults.MOD_ID, "god_shop_pedestal", ShopPedestalConfig.ShopTier.class);
    public static final RecipeType<ShopPedestalConfig.ShopTier> BLACKSMITH_SHOP_PEDESTAL = RecipeType.create(WoldsVaults.MOD_ID, "blacksmith_shop_pedestal", ShopPedestalConfig.ShopTier.class);
    public static final RecipeType<ShopPedestalConfig.ShopTier> RARE_SHOP_PEDESTAL = RecipeType.create(WoldsVaults.MOD_ID, "rare_shop_pedestal", ShopPedestalConfig.ShopTier.class);
    public static final RecipeType<ShopPedestalConfig.ShopTier> OMEGA_SHOP_PEDESTAL = RecipeType.create(WoldsVaults.MOD_ID, "omega_shop_pedestal", ShopPedestalConfig.ShopTier.class);
    public static final RecipeType<ShopPedestalConfig.ShopTier> SPOOKY_SHOP_PEDESTAL = RecipeType.create(WoldsVaults.MOD_ID, "spooky_shop_pedestal", ShopPedestalConfig.ShopTier.class);
    public static final RecipeType<ShopPedestalConfig.ShopTier> CARD_SHOP_PEDESTAL = RecipeType.create(WoldsVaults.MOD_ID, "card_shop_pedestal", ShopPedestalConfig.ShopTier.class);

    // requires vault jei mod
    public static final RecipeType<ForgeItem> MOD_BOX_WORKSTATION = RecipeType.create(WoldsVaults.MOD_ID, "mod_box_workstation", ForgeItem.class);
    public static final RecipeType<ForgeItem> AUGMENTS_ASSEMBLY = RecipeType.create(WoldsVaults.MOD_ID, "augment_assembly", ForgeItem.class);
    public static final RecipeType<ForgeItem> WEAVING = RecipeType.create(WoldsVaults.MOD_ID, "weaving", ForgeItem.class);
    public static final RecipeType<LabeledLootInfo> LAYOUTS = RecipeType.create(WoldsVaults.MOD_ID, "layouts", LabeledLootInfo.class);
    public static final RecipeType<LabeledLootInfo> ETCHED_LAYOUTS = RecipeType.create(WoldsVaults.MOD_ID, "etched_layouts", LabeledLootInfo.class);
    public static final RecipeType<LabeledLootInfo> RESOURCE_CARDS_LOOT = RecipeType.create(WoldsVaults.MOD_ID, "resource_cards_loot", LabeledLootInfo.class);
    public static final RecipeType<LabeledLootInfo> USEFUL_FILTER_ITEMS = RecipeType.create(WoldsVaults.MOD_ID, "useful_filter_items", LabeledLootInfo.class);
    public static final RecipeType<LabeledLootInfo> GATEWAY_REWARDS = RecipeType.create(WoldsVaults.MOD_ID, "gateway_rewards", LabeledLootInfo.class);
    public static final RecipeType<LabeledLootInfo> GREED_VAULT_ALTAR = RecipeType.create(WoldsVaults.MOD_ID, "greed_vault_altar", LabeledLootInfo.class);
    public static final RecipeType<LabeledLootInfo> PIGLIN_BARTERING = RecipeType.create(WoldsVaults.MOD_ID, "piglin_bartering", LabeledLootInfo.class);
    public static final RecipeType<LabeledLootInfo> THEME_INFUSION = RecipeType.create(WoldsVaults.MOD_ID, "theme_infusion", LabeledLootInfo.class);


    public WoldsVaultsJeiPlugin() {}
    @Override
    public @NotNull ResourceLocation getPluginUid() {
        return WoldsVaults.id("wolds_jei_integration");
    }

    @Override
    public void registerItemSubtypes(ISubtypeRegistration registration) {
        registration.useNbtForSubtypes(ModItems.CHISELING_FOCUS);
        registration.useNbtForSubtypes(ModItems.WEAPON_TYPE_SETTER);
        registration.registerSubtypeInterpreter(iskallia.vault.init.ModItems.TRINKET, NameSubtypeInterpreter.INSTANCE);
        registration.registerSubtypeInterpreter(iskallia.vault.init.ModItems.ETCHING, NameSubtypeInterpreter.INSTANCE);
        // layout manipulator? but first add all in jei
    }

    private static class NameSubtypeInterpreter implements IIngredientSubtypeInterpreter<ItemStack> {
        public static final NameSubtypeInterpreter INSTANCE = new NameSubtypeInterpreter();

        private NameSubtypeInterpreter() {}

        public @NotNull String apply(ItemStack itemStack, @NotNull UidContext context) {
            try {
                return itemStack.getItem().getName(itemStack).getString();
            } catch (Exception e) {
                // fallback if trinket config is broken
                return itemStack.getDescriptionId();
            }

        }
    }

    @Override @SuppressWarnings("removal")
    public void registerRecipeCatalysts(IRecipeCatalystRegistration registration) {
        registration.addRecipeCatalyst(new ItemStack(ModItems.ENIGMA_EGG), ENIGMA_EGG);
        registration.addRecipeCatalyst(new ItemStack(ModItems.OMEGA_BOX), OMEGA_BOX);
        registration.addRecipeCatalyst(new ItemStack(ModItems.GEM_BOX), GEM_BOX);
        registration.addRecipeCatalyst(new ItemStack(ModItems.SUPPLY_BOX), SUPPLY_BOX);
        registration.addRecipeCatalyst(new ItemStack(ModItems.AUGMENT_BOX), AUGMENT_BOX);
        registration.addRecipeCatalyst(new ItemStack(ModItems.INSCRIPTION_BOX), INSCRIPTION_BOX);
        registration.addRecipeCatalyst(new ItemStack(ModItems.CATALYST_BOX), CATALYST_BOX);
        registration.addRecipeCatalyst(new ItemStack(ModItems.VAULTAR_BOX), VAULTAR_BOX);
        registration.addRecipeCatalyst(new ItemStack(ModBlocks.VAULT_INFUSER_BLOCK), InfuserCraftingCategory.UID);
        registration.addRecipeCatalyst(new ItemStack(ModBlocks.CHROMATIC_STEEL_INFUSER_BLOCK), InfuserCraftingCategory.UID);
        registration.addRecipeCatalyst(new ItemStack(ModItems.UNIDENTIFIED_GATEWAY_PEARL), GATEWAY_PEARL);

        registration.addRecipeCatalyst(new ItemStack(ModBlocks.ETCHING_PEDESTAL), ETCHING_SHOP_PEDESTAL);
        registration.addRecipeCatalyst(new ItemStack(ModBlocks.GOD_VENDOR_PEDESTAL), GOD_SHOP_PEDESTAL);
        registration.addRecipeCatalyst(new ItemStack(ModBlocks.BLACKSMITH_VENDOR_PEDESTAL), BLACKSMITH_SHOP_PEDESTAL);
        registration.addRecipeCatalyst(new ItemStack(ModBlocks.RARE_VENDOR_PEDESTAL), RARE_SHOP_PEDESTAL);
        registration.addRecipeCatalyst(new ItemStack(ModBlocks.OMEGA_VENDOR_PEDESTAL), OMEGA_SHOP_PEDESTAL);
        registration.addRecipeCatalyst(new ItemStack(ModBlocks.SPOOKY_VENDOR_PEDESTAL), SPOOKY_SHOP_PEDESTAL);
        registration.addRecipeCatalyst(new ItemStack(ModBlocks.CARD_VENDOR_PEDESTAL), CARD_SHOP_PEDESTAL);

        registration.addRecipeCatalyst(new ItemStack(ModBlocks.VAULT_SALVAGER_BLOCK), TheVaultJEIPlugin.VAULT_RECYCLER);

        registration.addRecipeCatalyst(new ItemStack(ModBlocks.MOD_BOX_WORKSTATION), MOD_BOX_WORKSTATION);
        registration.addRecipeCatalyst(new ItemStack(ModBlocks.AUGMENT_CRAFTING_TABLE), AUGMENTS_ASSEMBLY);
        registration.addRecipeCatalyst(new ItemStack(ModBlocks.WEAVING_STATION), WEAVING);

        registration.addRecipeCatalyst(new ItemStack(iskallia.vault.init.ModItems.VAULT_CRYSTAL), LAYOUTS);
        registration.addRecipeCatalyst(new ItemStack(ModItems.LAYOUT_MANIPULATOR), LAYOUTS);
        registration.addRecipeCatalyst(new ItemStack(ModItems.LAYOUT_MANIPULATOR), ETCHED_LAYOUTS);
        registration.addRecipeCatalyst(new ItemStack(iskallia.vault.init.ModItems.BOOSTER_PACK), RESOURCE_CARDS_LOOT);
        registration.addRecipeCatalyst(new ItemStack(AllItems.ATTRIBUTE_FILTER.get()), USEFUL_FILTER_ITEMS);
        registration.addRecipeCatalyst(new ItemStack(ModItems.UNIDENTIFIED_GATEWAY_PEARL), GATEWAY_REWARDS);
        registration.addRecipeCatalyst(new ItemStack(iskallia.vault.init.ModBlocks.VAULT_ALTAR), GREED_VAULT_ALTAR);
        registration.addRecipeCatalyst(new ItemStack(Items.GOLD_INGOT), PIGLIN_BARTERING);
        registration.addRecipeCatalyst(iskallia.vault.init.ModItems.VAULT_CRYSTAL.getDefaultInstance(), THEME_INFUSION);

        registration.addRecipeCatalyst(
                new ItemStack(ModBlocks.TRINKET_FUSION_BLOCK),
                RecipeType.create("woldsvaults", "trinket_fusion", TrinketFusionRecipe.class)
        );

        if (ConditionalModUtils.isModPresent("cagerium")) {
            registration.addRecipeCatalyst(new ItemStack(Cagerium.CAGE.get()), CageriumJEIProvider.CAGERIUM_EGG_SUPPORT);
            registration.addRecipeCatalyst(new ItemStack(Cagerium.TERRARIUM.get()), CageriumJEIProvider.CAGERIUM_EGG_SUPPORT);
            registration.addRecipeCatalyst(new ItemStack(Cagerium.PLATE.get()), CageriumJEIProvider.CAGERIUM_EGG_SUPPORT);
        }

        if(ConditionalModUtils.isModPresent("mekanism")) {
            MekanismJEIProvider.registerRecipeCatalysts(registration);
        }
     }

    @Override
    public void registerCategories(IRecipeCategoryRegistration registration) {
        var guiHelper = registration.getJeiHelpers().getGuiHelper();
        registration.addRecipeCategories(new GenericLootableBoxCategory(guiHelper, ModConfigs.CATALYST_BOX, new TextComponent("Catalyst Box"), ModItems.CATALYST_BOX, CATALYST_BOX));
        registration.addRecipeCategories(new GenericLootableBoxCategory(guiHelper, ModConfigs.VAULTAR_BOX, new TextComponent("Vaultar Box"), ModItems.VAULTAR_BOX, VAULTAR_BOX));
        registration.addRecipeCategories(new GenericLootableBoxCategory(guiHelper, ModConfigs.INSCRIPTION_BOX, new TextComponent("Inscription Box"), ModItems.INSCRIPTION_BOX, INSCRIPTION_BOX));
        registration.addRecipeCategories(new GenericLootableBoxCategory(guiHelper, ModConfigs.AUGMENT_BOX, new TextComponent("Augment Box"), ModItems.AUGMENT_BOX, AUGMENT_BOX));
        registration.addRecipeCategories(new GenericLootableBoxCategory(guiHelper, ModConfigs.SUPPLY_BOX, new TextComponent("Supply Box"), ModItems.SUPPLY_BOX, SUPPLY_BOX));
        registration.addRecipeCategories(new GenericLootableBoxCategory(guiHelper, ModConfigs.GEM_BOX, new TextComponent("Gem Box"), ModItems.GEM_BOX, GEM_BOX));
        registration.addRecipeCategories(new GenericLootableBoxCategory(guiHelper, ModConfigs.OMEGA_BOX, new TextComponent("Omega Box"), ModItems.OMEGA_BOX, OMEGA_BOX));
        registration.addRecipeCategories(new GenericLootableBoxCategory(guiHelper, ModConfigs.ENIGMA_EGG, new TextComponent("Enigma Egg"), ModItems.ENIGMA_EGG, ENIGMA_EGG));
        registration.addRecipeCategories(new GenericLootableBoxCategory(guiHelper, ModConfigs.GATEWAY_PEARL, new TextComponent("Gateway Pearl"), ModItems.UNIDENTIFIED_GATEWAY_PEARL, GATEWAY_PEARL));

        registration.addRecipeCategories(new InfuserCraftingCategory(guiHelper));
        registration.addRecipeCategories(new TrinketFusionCategory(guiHelper));


        registration.addRecipeCategories(new ShopTierCategory(guiHelper, new TextComponent("Etching Shop Pedestal"), ModBlocks.ETCHING_PEDESTAL.asItem(), ETCHING_SHOP_PEDESTAL));
        registration.addRecipeCategories(new ShopTierCategory(guiHelper, new TextComponent("God Shop Pedestal"), ModBlocks.GOD_VENDOR_PEDESTAL.asItem(), GOD_SHOP_PEDESTAL));
        registration.addRecipeCategories(new ShopTierCategory(guiHelper, new TextComponent("Blacksmith Shop Pedestal"), ModBlocks.BLACKSMITH_VENDOR_PEDESTAL.asItem(), BLACKSMITH_SHOP_PEDESTAL));
        registration.addRecipeCategories(new ShopTierCategory(guiHelper, new TextComponent("Rare Shop Pedestal"), ModBlocks.RARE_VENDOR_PEDESTAL.asItem(), RARE_SHOP_PEDESTAL));
        registration.addRecipeCategories(new ShopTierCategory(guiHelper, new TextComponent("Omega Shop Pedestal"), ModBlocks.OMEGA_VENDOR_PEDESTAL.asItem(), OMEGA_SHOP_PEDESTAL));
        registration.addRecipeCategories(new ShopTierCategory(guiHelper, new TextComponent("Spooky Shop Pedestal"), ModBlocks.SPOOKY_VENDOR_PEDESTAL.asItem(), SPOOKY_SHOP_PEDESTAL));
        registration.addRecipeCategories(new ShopTierCategory(guiHelper, new TextComponent("Card Shop Pedestal"), ModBlocks.CARD_VENDOR_PEDESTAL.asItem(), CARD_SHOP_PEDESTAL));

        registration.addRecipeCategories(new ForgeItemRecipeCategory(guiHelper, MOD_BOX_WORKSTATION, new ItemStack(ModBlocks.MOD_BOX_WORKSTATION.asItem())));
        registration.addRecipeCategories(new ForgeItemRecipeCategory(guiHelper, AUGMENTS_ASSEMBLY, new ItemStack(ModBlocks.AUGMENT_CRAFTING_TABLE.asItem())));
        registration.addRecipeCategories(new ForgeItemRecipeCategory(guiHelper, WEAVING, new ItemStack(ModBlocks.WEAVING_STATION.asItem())));

        registration.addRecipeCategories(makeLabeledLootInfoCategory(guiHelper, LAYOUTS, ModItems.LAYOUT_MANIPULATOR, new TextComponent("Vault Layouts")));
        registration.addRecipeCategories(makeLabeledLootInfoCategory(guiHelper, ETCHED_LAYOUTS, ModItems.LAYOUT_MANIPULATOR, new TextComponent("Etched Vault Layout Pools")));
        registration.addRecipeCategories(makeLabeledLootInfoCategory(guiHelper, RESOURCE_CARDS_LOOT, iskallia.vault.init.ModItems.BOOSTER_PACK, new TextComponent("Resource Card Rewards")));
        registration.addRecipeCategories(makeLabeledLootInfoCategory(guiHelper, USEFUL_FILTER_ITEMS, AllItems.ATTRIBUTE_FILTER.get(), new TextComponent("Useful Filter Items")));
        registration.addRecipeCategories(makeLabeledLootInfoCategory(guiHelper, GATEWAY_REWARDS, ModItems.UNIDENTIFIED_GATEWAY_PEARL, new TextComponent("Gateway Rewards")));
        registration.addRecipeCategories(makeLabeledIngredientPoolCategory(guiHelper, GREED_VAULT_ALTAR, iskallia.vault.init.ModBlocks.VAULT_ALTAR, new TextComponent("Greed Vault Altar")));
        registration.addRecipeCategories(makeLabeledLootInfoCategory(guiHelper, PIGLIN_BARTERING, Items.GOLD_INGOT, new TextComponent("Piglin Bartering")));
        registration.addRecipeCategories(makeLabeledLootInfoCategory(guiHelper, THEME_INFUSION, ModItems.INFUSED_AUGMENT, new TextComponent("Infused Themes")));

        if(ConditionalModUtils.isModPresent("cagerium")) {
            registration.addRecipeCategories(makeLabeledIngredientPoolCategory(guiHelper, CageriumJEIProvider.CAGERIUM_EGG_SUPPORT, Cagerium.CAGE.get(), new TextComponent("Cagerium Egg Support")));
        }

        if(ConditionalModUtils.isModPresent("mekanism")) {
            MekanismJEIProvider.registerCategories(registration);
        }
    }

    @Override @SuppressWarnings("removal")
    public void registerRecipes(IRecipeRegistration registration) {
        var world = Minecraft.getInstance().level;

        if (world != null) {
            var manager = world.getRecipeManager();
            registration.addRecipes(manager.byType(ModRecipeTypes.INFUSER).values(), InfuserCraftingCategory.UID);
        }

        List<TrinketFusionRecipe> recipes = new ArrayList<>();

        if(TrinketEffectRegistry.getOrderedEntries().size() > 2) {
            Pair<TrinketEffect<?>, TrinketEffect<?>> trinketEffectPair = Pair.of(TrinketEffectRegistry.getOrderedEntries().get(0), TrinketEffectRegistry.getOrderedEntries().get(1));

            ItemStack trinket = TrinketItem.createTrinket(trinketEffectPair.first, 1);
            ItemStack trinket2 = TrinketItem.createTrinket(trinketEffectPair.second, 1);

            recipes.add(new TrinketFusionRecipe(
                    trinket,
                    trinket2,
                    new FluidStack(ModFluids.PRISMATIC_GLUE.get(), 1000),
                    CombinedTrinketItem.createCombined(List.of(trinketEffectPair.first, trinketEffectPair.second), 2)
            ));
        }

        registration.addRecipes(
                RecipeType.create("woldsvaults", "trinket_fusion", TrinketFusionRecipe.class),
                recipes
        );


        registration.addRecipes(ENIGMA_EGG, makePages(ModConfigs.ENIGMA_EGG));
        registration.addRecipes(OMEGA_BOX, makePages(ModConfigs.OMEGA_BOX));
        registration.addRecipes(GEM_BOX, makePages(ModConfigs.GEM_BOX));
        registration.addRecipes(SUPPLY_BOX, makePages(ModConfigs.SUPPLY_BOX));
        registration.addRecipes(AUGMENT_BOX, makePages(ModConfigs.AUGMENT_BOX));
        registration.addRecipes(INSCRIPTION_BOX, makePages(ModConfigs.INSCRIPTION_BOX));
        registration.addRecipes(CATALYST_BOX, makePages(ModConfigs.CATALYST_BOX));
        registration.addRecipes(VAULTAR_BOX, makePages(ModConfigs.VAULTAR_BOX));
        registration.addRecipes(GATEWAY_PEARL, makePages(ModConfigs.GATEWAY_PEARL));

        registerShopPedestalRecipes(registration, ModConfigs.ETCHING_SHOP_PEDESTAL, ETCHING_SHOP_PEDESTAL);
        registerShopPedestalRecipes(registration, ModConfigs.GOD_SHOP_PEDESTAL, GOD_SHOP_PEDESTAL);
        registerShopPedestalRecipes(registration, ModConfigs.BLACKSMITH_SHOP_PEDESTAL, BLACKSMITH_SHOP_PEDESTAL);
        registerShopPedestalRecipes(registration, ModConfigs.RARE_SHOP_PEDESTAL, RARE_SHOP_PEDESTAL);
        registerShopPedestalRecipes(registration, ModConfigs.OMEGA_SHOP_PEDESTAL, OMEGA_SHOP_PEDESTAL);
        registerShopPedestalRecipes(registration, ModConfigs.SPOOKY_SHOP_PEDESTAL, SPOOKY_SHOP_PEDESTAL);
        registerShopPedestalRecipes(registration, ModConfigs.CARD_SHOP_PEDESTAL, CARD_SHOP_PEDESTAL);

        registration.addRecipes(MOD_BOX_WORKSTATION, getForgeRecipes(ModConfigs.MOD_BOX_RECIPES_CONFIG.getConfigRecipes()));
        registration.addRecipes(AUGMENTS_ASSEMBLY, getForgeRecipes(ModConfigs.AUGMENT_RECIPES.getConfigRecipes()));
        registration.addRecipes(WEAVING, getForgeRecipes(ModConfigs.WEAVING_RECIPES_CONFIG.getConfigRecipes()));
        registration.addRecipes(LAYOUTS, getLayoutsPerLevel());
        registration.addRecipes(ETCHED_LAYOUTS, getEtchedLayoutsPerLevel());
        registration.addRecipes(RESOURCE_CARDS_LOOT, getResourceCardLoot());
        registration.addRecipes(USEFUL_FILTER_ITEMS, getUsefulFilterItems());
        registration.addRecipes(GATEWAY_REWARDS, getGatewayRewards());
        registration.addRecipes(GREED_VAULT_ALTAR, getGreedVaultAltarIngredients());
        registration.addRecipes(PIGLIN_BARTERING, getPiglinBartering());
        registration.addRecipes(THEME_INFUSION, getInfusedThemeRewards());

        //Add Wold capstones to VHAPI's Capstone recipe registry
        CapstoneRecipeRegistry.register(registration, ModItems.ALL_SEEING_EYE_CAPSTONE, VaultMod.id("all_seeing_eye"));
        CapstoneRecipeRegistry.register(registration, ModItems.ENCHANTED_CAPSTONE, VaultMod.id("bingo_enchanted"));
        CapstoneRecipeRegistry.register(registration, ModItems.FRENZY_CAPSTONE, VaultMod.id("frenzy"));
        CapstoneRecipeRegistry.register(registration, ModItems.PROSPEROUS_CAPSTONE, VaultMod.id("prosperous"));

        addCustomRecyclerRecipes(registration);

        if(ConditionalModUtils.isModPresent("cagerium")) {
            registration.addRecipes(CageriumJEIProvider.CAGERIUM_EGG_SUPPORT, CageriumJEIProvider.getEggsPerTier());
        }

        if(ConditionalModUtils.isModPresent("mekanism")) {
            MekanismJEIProvider.registerRecipes(registration);
        }
    }


    private void registerShopPedestalRecipes(IRecipeRegistration registration, GenericShopPedestalConfig configInstance, RecipeType<ShopPedestalConfig.ShopTier> recipeType) {
        for (ShopPedestalConfig.ShopTier tier : configInstance.LEVELS) {
            registration.addRecipes(recipeType, List.of(tier));
        }
    }

    private static <R extends VaultForgeRecipe, T extends ConfigForgeRecipe<R>> List<ForgeItem> getForgeRecipes(List<T> configRecipes) {
        List<ForgeItem> recipes = new ArrayList<>();
        configRecipes.forEach(b -> recipes.add(new ForgeItem(b.makeRecipe().getInputs(), b.makeRecipe().getDisplayOutput(100))));
        return recipes;
    }

    private static void addCustomRecyclerRecipes(IRecipeRegistration registration) {
        List<RecyclerRecipe> recipes = new ArrayList<>();
        for (var rec : ModConfigs.CUSTOM_RECYCLER_CONFIG.getOutputs().entrySet()) {
            recipes.add(JEIRecipeProvider.getRecyclerRecipe(new ItemStack(Registry.ITEM.get(rec.getKey())), rec.getValue()));
        }
        registration.addRecipes(TheVaultJEIPlugin.VAULT_RECYCLER, recipes);
    }

    private List<GenericLootableBoxCategory.GenericLootableConfigPage> makePages(GenericLootableConfig cfg) {
        int max = 54;
        int size = cfg.POOL.size();
        int pageCount = (int)Math.ceil((double) size / max);

        List<GenericLootableBoxCategory.GenericLootableConfigPage> out = new ArrayList<>();
        for (int i = 0; i < pageCount; i++) {
            out.add(new GenericLootableBoxCategory.GenericLootableConfigPage(cfg, i));
        }
        return out;
    }


    public static List<LabeledLootInfo> getLayoutsPerLevel() {
        List<LabeledLootInfo> lootInfo = new ArrayList<>();
        iskallia.vault.init.ModConfigs.VAULT_CRYSTAL.LAYOUTS.forEach((layouts) -> {
            List<ItemStack> layoutStacks = new ArrayList<>();
            int totalWeight = (int) layouts.pool.getTotalWeight();
            int level = layouts.level;
            layouts.pool.forEach((layout, aDouble) -> {
                if(aDouble <= 0) {
                    return;
                }

                ItemStack layoutStack = LayoutModificationItem.create(layout);
                layoutStacks.add(formatItemStack(layoutStack, 1, 1, aDouble, totalWeight, 1));
            });
            lootInfo.add(LabeledLootInfo.of(layoutStacks, new TextComponent( "Layouts - Level " + level), null));
        });

        return lootInfo;
    }

    public static List<LabeledLootInfo> getEtchedLayoutsPerLevel() {
        List<LabeledLootInfo> lootInfo = new ArrayList<>();
        ModConfigs.ETCHED_VAULT_LAYOUT.ETCHED_VAULT_LAYOUTS.forEach((pool, layouts) -> {
            layouts.forEach(layoutEntry -> {
                List<ItemStack> layoutStacks = new ArrayList<>();
                int totalWeight = (int) layoutEntry.pool.getTotalWeight();
                layoutEntry.pool.forEach((layout, aDouble) -> {
                    ItemStack etchedLayout = LayoutModificationItem.create(layout);
                    layoutStacks.add(formatItemStack(etchedLayout, 1, 1, aDouble, totalWeight, 1));
                });
                lootInfo.add(
                        LabeledLootInfo.of(
                                layoutStacks,
                                new TextComponent(
                                        StringUtils.convertToTitleCase(pool) + " (Level " + layoutEntry.level + ")"
                                ),
                                null
                        )
                );
            });
        });

        return lootInfo;
    }

    public static List<LabeledLootInfo> getResourceCardLoot() {
        List<LabeledLootInfo> lootInfo = new ArrayList<>();
        List<ItemStack> resourceCardStacks = new ArrayList<>();
        List<ItemStack> deluxeResourceCardStacks = new ArrayList<>();

        iskallia.vault.init.ModConfigs.CARD_MODIFIERS.getPools().get("resource").forEach(((s, aDouble) -> {
            CardEntry.Config cardConfig = iskallia.vault.init.ModConfigs.CARD_MODIFIERS.getValues().get(s);
            if(cardConfig.value instanceof TaskLootCardModifier taskLootCardModifier) {
                LootPool pool = ((TaskLootCardModifierConfigAccessor)taskLootCardModifier.getConfig()).getLoot();
                pool.getChildren().forEach((lootEntry, aDouble1) -> {
                    if(lootEntry instanceof LootEntry) {
                        resourceCardStacks.addAll(((LootEntry) lootEntry).getStack(ChunkRandom.ofNanoTime()));
                    }
                });
            }
        }));
        iskallia.vault.init.ModConfigs.CARD_MODIFIERS.getPools().get("deluxe_resource").forEach(((s, aDouble) -> {
            CardEntry.Config cardConfig = iskallia.vault.init.ModConfigs.CARD_MODIFIERS.getValues().get(s);
            if(cardConfig.value instanceof TaskLootCardModifier taskLootCardModifier) {
                LootPool pool = ((TaskLootCardModifierConfigAccessor)taskLootCardModifier.getConfig()).getLoot();
                pool.getChildren().forEach((lootEntry, aDouble1) -> {
                    if(lootEntry instanceof LootEntry) {
                        deluxeResourceCardStacks.addAll(((LootEntry) lootEntry).getStack(ChunkRandom.ofNanoTime()));
                    }
                });
            }
        }));

        lootInfo.add(LabeledLootInfo.of(resourceCardStacks, new TextComponent( "Resource Cards"), null));
        lootInfo.add(LabeledLootInfo.of(deluxeResourceCardStacks, new TextComponent( "Deluxe Resource Cards"), null));


        return lootInfo;
    }

    public static List<LabeledLootInfo> getUsefulFilterItems() {
        List<LabeledLootInfo> lootInfo = new ArrayList<>();
        List<ItemStack> rarityGearPieces = new ArrayList<>();
        List<ItemStack> specialGearPieces = new ArrayList<>();

        for(VaultGearRarity rarity : VaultGearRarity.values()) {
            rarityGearPieces.add(generateVaultGear(iskallia.vault.init.ModItems.CHESTPLATE, rarity, 100));
        }

        lootInfo.add(LabeledLootInfo.of(rarityGearPieces, new TextComponent("Filter - Rarity"), null));

        specialGearPieces.add(gearWithLegendary(iskallia.vault.init.ModItems.CHESTPLATE, VaultGearRarity.SCRAPPY, 100));
        specialGearPieces.add(sealedGear(iskallia.vault.init.ModItems.CHESTPLATE, VaultGearRarity.SCRAPPY, 100));
        specialGearPieces.add(imbuedGear(iskallia.vault.init.ModItems.CHESTPLATE, VaultGearRarity.SCRAPPY, 100));

        lootInfo.add(LabeledLootInfo.of(specialGearPieces, new TextComponent("Filter - Special Gear States"), null));


        return lootInfo;
    }

    public static List<LabeledLootInfo> getGatewayRewards() {
        Collection<Gateway> gateways = new ArrayList<>();
        var gwPearlPool = ModConfigs.GATEWAY_PEARL.POOL;
        for (var gwPearl : gwPearlPool) {
            var gwPearlStack = gwPearl.value.generateItemStack();
            var gwPearlNbt = gwPearlStack.getTag();
            if (gwPearlNbt != null) {
                var gatewayId = gwPearlNbt.getString("gateway");
                var gw = GatewayManager.INSTANCE.getValue(ResourceLocation.parse(gatewayId));
                if (gw != null) {
                    gateways.add(gw);
                }
            }
        }

        List<LabeledLootInfo> lootInfo = new ArrayList<>();
        LinkedHashMap<ResourceLocation, String> loottableRewards = new LinkedHashMap<>();
        for (var gw : gateways) {
            var gwRewards = gw.getRewards();
            for (var reward : gwRewards) {
                var name = reward.getName();
                if (reward instanceof Reward.LootTableReward lootTableReward) {
                    loottableRewards.put(lootTableReward.table(), lootTableReward.desc());
                } else if (reward instanceof Reward.StackReward stackReward) {
                    // the stack is visible in the tooltip, I won't bother with jei
                } else {
                    WoldLogger.error("[JEI] UNSUPPORTED GATEWAY REWARD " + reward.getClass());
                }
            }
        }

        for (var table : loottableRewards.entrySet()) {
            List<ItemStack> rewards;
            if (ModList.get().isLoaded("jeresources")) {
                rewards = JERHelper.loottableToDrops(table.getKey());
            } else {
                rewards = new ArrayList<>();
            }
            lootInfo.add(LabeledLootInfo.of(rewards, new TextComponent(table.getValue()), null));
        }

        return lootInfo;
    }
    private static class JERHelper {
        private static List<ItemStack> loottableToDrops(ResourceLocation loottableKey) {
            ArrayList<ItemStack> drops = new ArrayList<>();
            var jerTable = LootTableHelper.toDrops(loottableKey);
            for (var ld : jerTable) {
                drops.add(formatItemStack(ld.item, ld.minDrop, ld.maxDrop, ld.chance, 1, null));
            }
            return drops;
        }
    }

    public static List<LabeledLootInfo> getGreedVaultAltarIngredients() {
        List<LabeledLootInfo> toReturn = new ArrayList<>();
        TreeMap<Integer, List<LabeledLootInfo>> lootInfo = new TreeMap<>();
        ModConfigs.GREED_VAULT_ALTAR_INGREDIENTS.LEVELS.forEach((minLevel, entry) -> {
            List<LabeledLootInfo> pool = new ArrayList<>();
            entry.forEach((slot, rewards) -> {
                AtomicInteger totalWeight = new AtomicInteger();
                List<List<ItemStack>> results = new ArrayList<>();
                rewards.forEach((stack) -> totalWeight.addAndGet(stack.weight));
                rewards.forEach((stack) -> {
                    IntRangeEntry amounts = (stack.value).amount;
                    List<ItemStack> stacks = new ArrayList<>();

                    for(ItemStack stackInGroup : (stack.value).getItems()) {
                        stacks.add(formatItemStack(stackInGroup, amounts.getMin(), amounts.getMax(), stack.weight, totalWeight.get(), null));
                    }

                    results.add(stacks);
                });
                pool.add(new LabeledLootInfo(results, new TextComponent("Reward Pool: " + slot + " Level: " + minLevel + "+")));
            });
            lootInfo.put(minLevel, pool);
        });
        lootInfo.forEach((i, n) -> toReturn.addAll(n));
        return toReturn;
    }

    public static List<LabeledLootInfo> getPiglinBartering() {
        List<ItemStack> drops = new ArrayList<>();

        drops.add(new ItemStack(Items.BOOK));
        drops.add(new ItemStack(Items.IRON_BOOTS));
        ItemStack fireResistancePotion = new ItemStack(Items.POTION);
        fireResistancePotion.getOrCreateTag().putString("Potion", "minecraft:fire_resistance");
        drops.add(fireResistancePotion);
        ItemStack splashFireResistancePotion = new ItemStack(Items.SPLASH_POTION);
        splashFireResistancePotion.getOrCreateTag().putString("Potion", "minecraft:fire_resistance");
        drops.add(splashFireResistancePotion);
        ItemStack waterPotion = new ItemStack(Items.POTION);
        waterPotion.getOrCreateTag().putString("Potion", "minecraft:water");
        drops.add(waterPotion);

        addItemStack(drops, Items.IRON_NUGGET, 36);
        addItemStack(drops, Items.ENDER_PEARL, 4);
        addItemStack(drops, Items.STRING, 9);
        addItemStack(drops, Items.QUARTZ, 12);
        drops.add(new ItemStack(Items.OBSIDIAN));
        addItemStack(drops, Items.CRYING_OBSIDIAN, 3);
        drops.add(new ItemStack(Items.FIRE_CHARGE));
        addItemStack(drops, Items.LEATHER, 4);
        addItemStack(drops, Items.SOUL_SAND, 8);
        addItemStack(drops, Items.NETHER_BRICK, 8);
        addItemStack(drops, Items.SPECTRAL_ARROW, 12);
        addItemStack(drops, Items.GRAVEL, 16);
        addItemStack(drops, Items.BLACKSTONE, 16);

        List<LabeledLootInfo> lootInfo = new ArrayList<>();
        if (!drops.isEmpty()) {
            lootInfo.add(LabeledLootInfo.of(drops, new TextComponent("Piglin Bartering"), null));
        }
        return lootInfo;
    }

    public static List<LabeledLootInfo> getInfusedThemeRewards() {
        List<LabeledLootInfo> toReturn = new ArrayList<>();

        ThemeModifiersConfig config = ModConfigs.THEME_MODIFIERS;
        if (config == null) {
            return toReturn;
        }

        Map<String, ThemeModifiersConfig.ModifierPoolInfusionEntry> entriesToProcess = new LinkedHashMap<>();

        config.THEME_SPECIFIC_ENTRIES.forEach((themeId, entry) -> {
            if (themeId != null && entry != null) {
                entriesToProcess.put(ResourceLocUtils.formatReadableName(themeId), entry);
            }
        });

        config.THEME_GROUP_ENTRIES.forEach((groupName, entry) -> {
            if (groupName != null && entry != null) {
                entriesToProcess.put(groupName + " Theme Group", entry);
            }
        });

        for (Map.Entry<String, ThemeModifiersConfig.ModifierPoolInfusionEntry> themeEntry : entriesToProcess.entrySet()) {
            String themeDisplayName = themeEntry.getKey();
            ThemeModifiersConfig.ModifierPoolInfusionEntry infusionEntry = themeEntry.getValue();

            ResourceLocation modifierPoolId = infusionEntry.getModifierPool();
            if (modifierPoolId == null) {
                continue;
            }

            LevelEntryList<VaultModifierPoolsConfig.Level> poolEntries =
                    iskallia.vault.init.ModConfigs.VAULT_MODIFIER_POOLS.pools.get(modifierPoolId);

            if (poolEntries == null || poolEntries.isEmpty()) {
                continue;
            }

            String chanceSummary = formatInfusionChanceSummary(infusionEntry);

            for (VaultModifierPoolsConfig.Level poolLevelEntry : poolEntries) {
                List<ItemStack> formattedModifiers = new ArrayList<>();
                AtomicInteger totalWeight = new AtomicInteger(0);

                poolLevelEntry.entries.forEach(entry -> {
                    entry.pool.forEach((modifier, weight) -> {
                        if (weight > 0) {
                            totalWeight.addAndGet(weight.intValue());
                        }
                    });
                });

                if (totalWeight.get() <= 0) {
                    continue;
                }

                poolLevelEntry.entries.forEach(entry -> {
                    entry.pool.forEach((modifier, weight) -> {
                        if (weight > 0) {
                            ItemStack modifierStack;
                            if (modifier.equals(VaultMod.id("dummy")) || modifier.equals(VaultMod.id("empty"))) {
                                modifierStack = ItemStack.EMPTY;
                            } else {
                                modifierStack = VHAPIJEIPlugin.createModifierItemStack(modifier);
                            }

                            formattedModifiers.add(formatItemStack(
                                    modifierStack,
                                    entry.min,
                                    entry.max,
                                    weight,
                                    totalWeight.get(),
                                    null
                            ));
                        }
                    });
                });

                if (!formattedModifiers.isEmpty()) {
                    Component title = new TextComponent(themeDisplayName + " Infusion (Lv " + poolLevelEntry.level + "+)");
                    Component subtitle = new TextComponent(chanceSummary).withStyle(ChatFormatting.DARK_GRAY);

                    toReturn.addAll(LabeledLootInfo.pages(formattedModifiers, title, subtitle));
                }
            }
        }

        return toReturn;
    }

    private static String formatInfusionChanceSummary(ThemeModifiersConfig.ModifierPoolInfusionEntry entry) {
        float chanceLv50 = entry.getInfuseChance(50, VaultDifficulty.HARD) * 100.0F;
        float chanceLv90 = entry.getInfuseChance(90, VaultDifficulty.HARD) * 100.0F;

        if (chanceLv50 <= 0.0F && chanceLv90 <= 0.0F) {
            return "Infuse Chance: Disabled";
        }

        if (chanceLv50 == chanceLv90) {
            return String.format(Locale.ROOT, "Infuse Chance: %.1f%% (Hard: %.1f%%)",
                    chanceLv50, chanceLv90);
        }

        return String.format(Locale.ROOT, "Infuse Chance: %.1f%% (Lv 50) - %.1f%% (Lv 90+)",
                chanceLv50, chanceLv90);
    }

    private static void addItemStack(List<ItemStack> drops, Item item, int count) {
        ItemStack stack = new ItemStack(item);
        stack.setCount(count);
        drops.add(stack);
    }

    public static <V> ItemStack generateVaultGear(VaultGearItem item, VaultGearRarity rarity, @Nullable VaultGearAttribute<V> attribute, @Nullable V value, int level) {
        ItemStack itemStack = item.defaultItem();
        String rollType = StringUtils.convertToTitleCase(rarity.toString());
        VaultGearData data = VaultGearData.read(itemStack);
        data.createOrReplaceAttributeValue(iskallia.vault.init.ModGearAttributes.GEAR_ROLL_TYPE, rollType);
        if(attribute != null) {
            data.createOrReplaceAttributeValue(attribute, value);
        }
        data.write(itemStack);
        return itemStack;
    }

    public static <V> ItemStack generateVaultGear(VaultGearItem item, VaultGearRarity rarity, int level) {
        return generateVaultGear(item, rarity, null ,null, level);
    }

    public static ItemStack gearWithLegendary(VaultGearItem item, VaultGearRarity rarity, int level) {
        return generateVaultGear(item, rarity, iskallia.vault.init.ModGearAttributes.IS_LEGENDARY, true, level);
    }

    public static ItemStack sealedGear(VaultGearItem item, VaultGearRarity rarity, int level) {
        return generateVaultGear(item, rarity, iskallia.vault.init.ModGearAttributes.IS_SEALED, true, level);
    }

    public static ItemStack imbuedGear(VaultGearItem item, VaultGearRarity rarity, int level) {
        return generateVaultGear(item, rarity, iskallia.vault.init.ModGearAttributes.IMBUED, true, level);
    }


    public static ItemStack formatItemStack(ItemStack item, int amountMin, int amountMax, double weight, double totalWeight, @Nullable Integer amount) {
        return formatItemStack(item, amountMin, amountMax, weight, totalWeight, amount, null);
    }

    public static ItemStack formatItemStack(ItemStack item, int amountMin, int amountMax, double weight, double totalWeight, @Nullable Integer amount, @Nullable String rollText) {
        ItemStack result = item.copy();
        if (item.isEmpty()) {
            result = new ItemStack(Items.BARRIER);
            result.setHoverName(new TextComponent("Nothing"));
        }
        else if(item.getItem() instanceof BlockItem blockItem && blockItem.getBlock().equals(Blocks.BARRIER)) {
            result.setHoverName(new TextComponent("Invalid Entry"));
        }

        result.setCount(amount == null ? amountMax : amount);
        double chance = weight / totalWeight * (double)100.0F;
        CompoundTag nbt = result.getOrCreateTagElement("display");
        ListTag list = nbt.getList("Lore", 8);
        MutableComponent chanceLabel = new TextComponent("Chance: ");
        chanceLabel.append(String.format("%.2f", chance));
        chanceLabel.append("%");
        list.add(StringTag.valueOf(Component.Serializer.toJson(chanceLabel.withStyle(ChatFormatting.YELLOW))));
        if (amountMin != amountMax) {
            MutableComponent countLabel = new TextComponent(amount == null ? "Count: " : "Cost: ");
            countLabel.append(amountMin + " - " + amountMax);
            list.add(StringTag.valueOf(Component.Serializer.toJson(countLabel)));
        }

        if (rollText != null) {
            MutableComponent rollLabel = new TextComponent(rollText);
            list.add(StringTag.valueOf(Component.Serializer.toJson(rollLabel.withStyle(ChatFormatting.DARK_AQUA))));
        }

        nbt.put("Lore", list);
        return result;
    }

    public static LabeledLootInfoRecipeCategory makeLabeledLootInfoCategory(IGuiHelper guiHelper, RecipeType<LabeledLootInfo> recipeType, ItemLike icon) {
        return new LabeledLootInfoRecipeCategory(guiHelper, recipeType, new ItemStack(icon), OUTPUT);
    }

    public static LabeledLootInfoRecipeCategory makeLabeledLootInfoCategory(IGuiHelper guiHelper, RecipeType<LabeledLootInfo> recipeType, ItemLike icon, Component title) {
        return new LabeledLootInfoRecipeCategory(guiHelper, recipeType, new ItemStack(icon), title, OUTPUT);
    }

    public static LabeledLootInfoRecipeCategory makeLabeledIngredientPoolCategory(IGuiHelper guiHelper, RecipeType<LabeledLootInfo> recipeType, ItemLike icon) {
        return new LabeledLootInfoRecipeCategory(guiHelper, recipeType, new ItemStack(icon), INPUT);
    }

    public static LabeledLootInfoRecipeCategory makeLabeledIngredientPoolCategory(IGuiHelper guiHelper, RecipeType<LabeledLootInfo> recipeType, ItemLike icon, Component title) {
        return new LabeledLootInfoRecipeCategory(guiHelper, recipeType, new ItemStack(icon), title, INPUT);
    }


}
