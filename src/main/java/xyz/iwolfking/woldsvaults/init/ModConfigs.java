package xyz.iwolfking.woldsvaults.init;

import iskallia.vault.core.vault.influence.VaultGod;
import xyz.iwolfking.vhapi.api.data.api.CustomRecyclerOutputs;
import xyz.iwolfking.vhapi.api.loaders.workstation.lib.CustomVaultRecyclerConfig;
import xyz.iwolfking.woldsvaults.config.*;
import xyz.iwolfking.woldsvaults.config.gods.GodLevelsConfig;
import xyz.iwolfking.woldsvaults.config.gods.GodNodeEffectsConfig;
import xyz.iwolfking.woldsvaults.config.gods.GodTreeConfig;
import xyz.iwolfking.woldsvaults.config.gods.GodTreeGuiStylesConfig;
import xyz.iwolfking.woldsvaults.config.lib.GenericLootableConfig;
import xyz.iwolfking.woldsvaults.config.lib.GenericShopPedestalConfig;
import xyz.iwolfking.woldsvaults.config.recipes.augment.AugmentRecipesConfig;
import xyz.iwolfking.woldsvaults.config.recipes.mod_box.ModBoxRecipesConfig;
import xyz.iwolfking.woldsvaults.config.recipes.weaving.WeavingRecipesConfig;
import xyz.iwolfking.woldsvaults.objectives.SurvivalObjective;

import java.util.EnumMap;
import java.util.Map;
import xyz.iwolfking.woldsvaults.config.ExtractorCostsConfig;
import xyz.iwolfking.woldsvaults.config.ExtractorPartsConfig;
import xyz.iwolfking.woldsvaults.config.SpellcraftConfig;
import xyz.iwolfking.woldsvaults.config.GearSetConfig;
import xyz.iwolfking.woldsvaults.config.LightningFiendConfig;
import xyz.iwolfking.woldsvaults.config.SimonConfig;
import xyz.iwolfking.woldsvaults.config.BulletBillConfig;
import xyz.iwolfking.woldsvaults.config.MagatsuhiConfig;
import xyz.iwolfking.woldsvaults.config.RiptideConfig;
import xyz.iwolfking.woldsvaults.config.MultiCellRoomsConfig;
import xyz.iwolfking.woldsvaults.config.ObjectiveDifficultyConfig;
import xyz.iwolfking.woldsvaults.config.ArmoryConfig;
import xyz.iwolfking.woldsvaults.config.MapGodXpConfig;
import xyz.iwolfking.woldsvaults.config.SpellHasteConfig;
import xyz.iwolfking.woldsvaults.config.HealthDamageBudgetConfig;
import xyz.iwolfking.woldsvaults.config.RegenerationConfig;

public class ModConfigs {
    public static GenericLootableConfig GEM_BOX;
    public static GenericLootableConfig SUPPLY_BOX;
    public static GenericLootableConfig AUGMENT_BOX;
    public static GenericLootableConfig INSCRIPTION_BOX;
    public static GenericLootableConfig OMEGA_BOX;
    public static GenericLootableConfig CATALYST_BOX;
    public static GenericLootableConfig ENIGMA_EGG;
    public static GenericLootableConfig VAULTAR_BOX;
    public static GenericLootableConfig GATEWAY_PEARL;
    public static GenericLootableConfig EXQUISITE_BOX;

    public static UnhingedScavengerConfig UNHINGED_SCAVENGER;
    public static BallisticBingoConfig BALLISTIC_BINGO_CONFIG;
    public static HauntedBraziersConfig HAUNTED_BRAZIERS;
    public static EnchantedElixirConfig ENCHANTED_ELIXIR;
    public static CorruptedObjectiveConfig CORRUPTED_OBJECTIVE;
    public static AlchemyObjectiveConfig ALCHEMY_OBJECTIVE;
    public static SurvivalObjectiveConfig SURVIVAL_OBJECTIVE;
    public static HyperObjectiveConfig HYPER_OBJECTIVE;
    public static ExtractionObjectiveConfig EXTRACTION_OBJECTIVE = ExtractionObjectiveConfig.inert();
    public static MultiCellRoomsConfig MULTI_CELL_ROOMS = MultiCellRoomsConfig.inert();
    public static ExtractorPartsConfig EXTRACTOR_PARTS = ExtractorPartsConfig.inert();
    public static ExtractorCostsConfig EXTRACTOR_COSTS = ExtractorCostsConfig.inert();
    public static ObjectiveDifficultyConfig OBJECTIVE_DIFFICULTY;
    public static GearSetConfig GEAR_SETS;
    public static RiptideConfig RIPTIDE;
    public static LightningFiendConfig LIGHTNING_FIEND;
    public static SimonConfig SIMON;
    public static BulletBillConfig BULLET_BILL;
    public static MagatsuhiConfig MAGATSUHI;
    public static SpellcraftConfig SPELLCRAFT;
    public static SpellHasteConfig SPELL_HASTE;
    public static HealthDamageBudgetConfig HEALTH_DAMAGE_BUDGET;
    public static RegenerationConfig REGENERATION;

    public static AugmentRecipesConfig AUGMENT_RECIPES;
    public static ModBoxRecipesConfig MOD_BOX_RECIPES_CONFIG;
    public static WeavingRecipesConfig WEAVING_RECIPES_CONFIG;

    public static CustomVaultRecyclerConfig CUSTOM_RECYCLER_CONFIG;

    public static GenericShopPedestalConfig ETCHING_SHOP_PEDESTAL;
    public static GenericShopPedestalConfig GOD_SHOP_PEDESTAL;
    public static GenericShopPedestalConfig BLACKSMITH_SHOP_PEDESTAL;
    public static GenericShopPedestalConfig RARE_SHOP_PEDESTAL;
    public static GenericShopPedestalConfig OMEGA_SHOP_PEDESTAL;
    public static GenericShopPedestalConfig SPOOKY_SHOP_PEDESTAL;
    public static GenericShopPedestalConfig CARD_SHOP_PEDESTAL;

    public static GreedVaultAltarIngredientsConfig GREED_VAULT_ALTAR_INGREDIENTS;
    public static TrinketPouchConfig TRINKET_POUCH = new TrinketPouchConfig();
    public static RecipeUnlocksConfig RECIPE_UNLOCKS = new RecipeUnlocksConfig();
    public static EtchedVaultLayoutConfig ETCHED_VAULT_LAYOUT = new EtchedVaultLayoutConfig();

    public static TimeTrialCompetitionConfig TIME_TRIAL_COMPETITION = new TimeTrialCompetitionConfig();

    public static VaultFruitConfig VAULT_FRUIT_CONFIG = new VaultFruitConfig();

    public static WeaponTypesConfig WEAPON_TYPES = new WeaponTypesConfig();
    public static ImplicitDeckModifiersConfig IMPLICIT_DECK_MODIFIERS = new ImplicitDeckModifiersConfig();

    public static GodLevelsConfig GOD_LEVELS;

    public static GreedRanksConfig GREED_RANKS;
    public static GreedMilestonesConfig GREED_MILESTONES;
    public static GreedMedallionsConfig GREED_MEDALLIONS;
    public static GreedChampionConfig GREED_CHAMPION;
    public static ThemeDropsConfig THEME_DROPS;
    public static GreedVaultStagesConfig GREED_VAULT_STAGES;
    public static StatScreenConfig STAT_SCREEN;
    public static ArmoryConfig ARMORY;
    public static VoidLiquidConfig VOID_LIQUID;
    public static MapGodXpConfig MAP_GOD_XP;

    public static final Map<VaultGod, GodTreeConfig> GOD_TREES = new EnumMap<>(VaultGod.class);
    public static final Map<VaultGod, GodTreeGuiStylesConfig> GOD_TREE_GUI_STYLES = new EnumMap<>(VaultGod.class);
    public static final Map<VaultGod, GodNodeEffectsConfig> GOD_NODE_EFFECTS = new EnumMap<>(VaultGod.class);
    public static ThemeModifiersConfig THEME_MODIFIERS = new ThemeModifiersConfig();
    public static ThemePaletteRegistryConfig THEME_PALETTE_REGISTRY = new ThemePaletteRegistryConfig();

    public static void register() {
        GEM_BOX = new GenericLootableConfig("gem_box").readConfig();
        SUPPLY_BOX = new GenericLootableConfig("supply_box").readConfig();
        AUGMENT_BOX = new GenericLootableConfig("augment_box").readConfig();
        INSCRIPTION_BOX = new GenericLootableConfig("inscription_box").readConfig();
        OMEGA_BOX = new GenericLootableConfig("omega_box").readConfig();
        CATALYST_BOX = new GenericLootableConfig("catalyst_box").readConfig();
        ENIGMA_EGG = new GenericLootableConfig("enigma_egg").readConfig();
        VAULTAR_BOX = new GenericLootableConfig("vaultar_box").readConfig();
        GATEWAY_PEARL = new GenericLootableConfig("gateway_pearl").readConfig();
        EXQUISITE_BOX = new GenericLootableConfig("exquisite_box").readConfig();
        UNHINGED_SCAVENGER = new UnhingedScavengerConfig().readConfig();
        BALLISTIC_BINGO_CONFIG = new BallisticBingoConfig().readConfig();
        HAUNTED_BRAZIERS = new HauntedBraziersConfig().readConfig();
        ENCHANTED_ELIXIR = new EnchantedElixirConfig().readConfig();
        CORRUPTED_OBJECTIVE = new CorruptedObjectiveConfig().readConfig();
        ALCHEMY_OBJECTIVE = new AlchemyObjectiveConfig().readConfig();
        SURVIVAL_OBJECTIVE = new SurvivalObjectiveConfig().readConfig();
        AUGMENT_RECIPES = new AugmentRecipesConfig().readConfig();
        MOD_BOX_RECIPES_CONFIG = new ModBoxRecipesConfig().readConfig();
        CUSTOM_RECYCLER_CONFIG = new CustomVaultRecyclerConfig().readConfig();
        CustomRecyclerOutputs.CUSTOM_OUTPUTS.putAll(CUSTOM_RECYCLER_CONFIG.getOutputs());
        GREED_VAULT_ALTAR_INGREDIENTS = new GreedVaultAltarIngredientsConfig().readConfig();
        ETCHING_SHOP_PEDESTAL = new GenericShopPedestalConfig("etching_shop_pedestal").readConfig();
        GOD_SHOP_PEDESTAL = new GenericShopPedestalConfig("god_shop_pedestal").readConfig();
        BLACKSMITH_SHOP_PEDESTAL = new GenericShopPedestalConfig("blacksmith_shop_pedestal").readConfig();
        RARE_SHOP_PEDESTAL = new GenericShopPedestalConfig("rare_shop_pedestal").readConfig();
        OMEGA_SHOP_PEDESTAL = new GenericShopPedestalConfig("omega_shop_pedestal").readConfig();
        SPOOKY_SHOP_PEDESTAL = new GenericShopPedestalConfig("spooky_shop_pedestal").readConfig();
        CARD_SHOP_PEDESTAL = new GenericShopPedestalConfig("card_shop_pedestal").readConfig();
        TRINKET_POUCH = new TrinketPouchConfig().readConfig();
        RECIPE_UNLOCKS = new RecipeUnlocksConfig().readConfig();
        WEAVING_RECIPES_CONFIG = new WeavingRecipesConfig().readConfig();
        TIME_TRIAL_COMPETITION = new TimeTrialCompetitionConfig().readConfig();
        ETCHED_VAULT_LAYOUT = new EtchedVaultLayoutConfig().readConfig();
        VAULT_FRUIT_CONFIG = new VaultFruitConfig().readConfig();
        WEAPON_TYPES = new WeaponTypesConfig().readConfig();
        IMPLICIT_DECK_MODIFIERS = new ImplicitDeckModifiersConfig().readConfig();
        THEME_MODIFIERS = new ThemeModifiersConfig().readConfig();
        THEME_PALETTE_REGISTRY = new ThemePaletteRegistryConfig().readConfig();
    }

}
