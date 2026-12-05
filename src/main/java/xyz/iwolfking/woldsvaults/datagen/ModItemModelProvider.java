package xyz.iwolfking.woldsvaults.datagen;

import com.github.klikli_dev.occultism.Occultism;
import com.github.klikli_dev.occultism.common.item.DummyTooltipItem;
import iskallia.vault.VaultMod;
import iskallia.vault.config.ResearchesGUIConfig;
import iskallia.vault.init.ModConfigs;
import me.dinnerbeef.compressium.Compressium;
import net.minecraft.data.DataGenerator;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.Item;
import net.minecraftforge.client.model.generators.ItemModelBuilder;
import net.minecraftforge.client.model.generators.ItemModelProvider;
import net.minecraftforge.client.model.generators.ModelFile;
import net.minecraftforge.common.data.ExistingFileHelper;
import xyz.iwolfking.vhapi.api.registry.CustomCatalystModelRegistry;
import xyz.iwolfking.vhapi.api.registry.CustomInscriptionModelRegistry;
import xyz.iwolfking.vhapi.api.util.ResourceLocUtils;
import xyz.iwolfking.woldsvaults.WoldsVaults;
import xyz.iwolfking.woldsvaults.api.core.WoldLogger;
import xyz.iwolfking.woldsvaults.client.init.ModItemProperties;
import xyz.iwolfking.woldsvaults.init.ModCompressibleBlocks;
import xyz.iwolfking.woldsvaults.init.ModItems;
import xyz.iwolfking.woldsvaults.integration.arsnouveau.init.ArsSpawnEggItems;
import xyz.iwolfking.woldsvaults.integration.occultism.init.ModRitualDummyItems;
import xyz.iwolfking.woldsvaults.items.ToolModifierNullifyingItem;

import javax.annotation.Nullable;
import java.lang.reflect.Field;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;


public class ModItemModelProvider extends ItemModelProvider {


    public ModItemModelProvider(DataGenerator gen, ExistingFileHelper efh) {
        super(gen, WoldsVaults.MOD_ID, efh);
    }

    @Override
    protected void registerModels() {
        simpleItem(ModItems.CORE_OF_THE_VAULT_GODS);
        simpleItem(ModItems.INFUSION_PREVENTION);
        simpleItem(ModItems.GODS_MASTERY);
        simpleItem(ModItems.GREEDY_TICKET);
        simpleItem(ModItems.WEAPON_TYPE_FOCUS);
        simpleItem(ModItems.ARCANE_ESSENCE);
        simpleItem(ModItems.ARCANE_SHARD);
        simpleItem(ModItems.ARCANE_ESSENCE);
        simpleItem(ModItems.BLACK_CHROMATIC_STEEL_ANGEL_RING);
        simpleItem(ModItems.BLAZING_FOCUS);
        simpleItem(ModItems.CATALYST_BOX);
        simpleItem(ModItems.CHISELING_FOCUS);
        simpleItem(ModItems.CHROMA_CORE);
        simpleItem(ModItems.CHROMATIC_GOLD_ANGEL_RING);
        simpleItem(ModItems.CHROMATIC_IRON_ANGEL_RING);
        simpleItem(ModItems.CHROMATIC_STEEL_ANGEL_RING);
        simpleItem(ModItems.CHUNK_OF_POWER);
        simpleItem(ModItems.DUST_OF_POWER);
        simpleItem(ModItems.COMMUNITY_TOKEN);
        simpleItem(ModItems.CRYSTAL_REINFORCEMENT);
        simpleItem(ModItems.CRYSTAL_SEAL_CORRUPT);
        simpleItem(ModItems.CRYSTAL_SEAL_WARRIOR);
        simpleItem(ModItems.CRYSTAL_SEAL_ZEALOT);
        simpleItem(ModItems.CRYSTAL_SEAL_ENCHANTER);
        simpleItem(ModItems.CRYSTAL_SEAL_DOOMSAYER);
        shuffleSeal(ModItems.CRYSTAL_SEAL_DOOMSAYER_SHUFFLE);
        simpleItem(ModItems.CRYSTAL_SEAL_SPIRITS);
        simpleItem(ModItems.CRYSTAL_SEAL_TITAN);
        simpleItem(ModItems.CRYSTAL_SEAL_ALCHEMY);
        simpleItem(ModItems.CRYSTAL_SEAL_SURVIVOR);
        simpleItem(ModItems.CRYSTAL_SEAL_UNHINGED_SCAVINGO);
        simpleItem(ModItems.CRYSTAL_SEAL_UNHINGED);
        simpleItem(ModItems.ECCENTRIC_FOCUS);
        simpleItem(ModItems.ENIGMA_EGG);
        simpleItem(ModItems.EXPERTISE_ORB_ITEM);
        simpleItem(ModItems.EXTRAORDINARY_POG_PRISM);
        simpleItem(ModItems.FILTER_NECKLACE);
        simpleItem(ModItems.VAULT_DECO_SCROLL);
        simpleItem(ModItems.GREEDY_VAULT_ROCK);
        simpleItem(ModItems.HASTY_POMEGRANATE);
        simpleItem(ModItems.HEART_OF_CHAOS);
        simpleItem(ModItems.IDONA_DAGGER);
        simpleItem(ModItems.INFUSED_DRIFTWOOD);
        simpleItem(ModItems.INSCRIPTION_BOX);
        simpleItem(ModItems.MERCY_ORB);
        simpleItem(ModItems.NULLITE_CRYSTAL);
        simpleItem(ModItems.NULLITE_FRAGMENT);
        simpleItem(ModItems.OBELISK_RESONATOR);
        simpleItem(ModItems.OMEGA_BOX);
        simpleItem(ModItems.SUPPLY_BOX);
        simpleItem(ModItems.AUGMENT_BOX);
        simpleItem(ModItems.ALTAR_DECATALYZER);
        simpleItem(ModItems.CHROMATIC_GOLD_INGOT);
        simpleItem(ModItems.CHROMATIC_GOLD_NUGGET);
        simpleItem(ModItems.SMASHED_VAULT_GEM);
        simpleItem(ModItems.SMASHED_VAULT_GEM_CLUSTER);
        simpleItem(ModItems.POG_PRISM);
        simpleItem(ModItems.POGOMINIUM_INGOT);
        simpleItem(ModItems.POLTERGEIST_PLUM);
        simpleItem(ModItems.PRISMATIC_ANGEL_RING);
        simpleItem(ModItems.PRISMATIC_FIBER);
        simpleItem(ModItems.RECIPE_BLUEPRINT);
        simpleItem(ModItems.REPAIR_AUGMENTER);
        simpleItem(ModItems.SCAVENGER_POUCH_ITEM);
        simpleItem(ModItems.PRISMATIC_GLUE_BUCKET);
        simpleItem(ModItems.MOLTEN_TRINKET_BUCKET);
        simpleItem(ModItems.MOB_BINDING_STONE);
        simpleItem(ModItems.GREED_TREE_RESET_ITEM);
        simpleItem(ModItems.EXQUISITE_BOX);
        getBuilder(ModItems.RESEARCH_TOKEN.getRegistryName().getPath())
                .parent(new ModelFile.UncheckedModelFile(
                        ResourceLocation.parse("builtin/entity")
                ));
        getBuilder(ModItems.COMBINED_TRINKET.getRegistryName().getPath())
                .parent(new ModelFile.UncheckedModelFile(
                        ResourceLocation.parse("builtin/entity")
                ));
        singleTexture("research_token_base", ResourceLocation.withDefaultNamespace("item/generated"), WoldsVaults.id("item/research_token"));
        simpleItem(ModItems.RESEARCH_TOKEN);
        simpleItem(ModItems.RESONATING_REINFORCEMENT);
        simpleItem(ModItems.RUINED_ESSENCE);
        simpleItem(ModItems.SKILL_ORB_ITEM);
        simpleItem(ModItems.SOUL_ICHOR);
        simpleItem(ModItems.SPARK_OF_INSPIRATION);
        simpleItem(ModItems.SUSPENSION_FOCUS);
        simpleItem(ModItems.TARGETED_MOD_BOX);
        simpleItem(ModItems.TOME_OF_TENOS);
        simpleItem(ModItems.UNIDENTIFIED_GATEWAY_PEARL);
        simpleItem(ModItems.VAULT_DIAMOND_NUGGET);
        simpleItem(ModItems.VAULT_ROCK_CANDY);
        simpleItem(ModItems.VAULTAR_BOX);
        simpleItem(ModItems.GEM_BOX);
        simpleItem(ModItems.WOLD_STAR);
        simpleItem(ModItems.WOLD_STAR_CHUNK);
        simpleItem(ModItems.GEM_REAGENT_ASHIUM);
        simpleItem(ModItems.GEM_REAGENT_BOMIGNITE);
        simpleItem(ModItems.GEM_REAGENT_GORGINITE);
        simpleItem(ModItems.GEM_REAGENT_ISKALLIUM);
        simpleItem(ModItems.GEM_REAGENT_PETEZANITE);
        simpleItem(ModItems.GEM_REAGENT_SPARKLETINE);
        simpleItem(ModItems.GEM_REAGENT_UPALINE);
        simpleItem(ModItems.GEM_REAGENT_TUBIUM);
        simpleItem(ModItems.GEM_REAGENT_XENIUM);
        simpleItem(ModItems.VELARA_APPLE);
        simpleItem(ModItems.WANING_AUGMENTER);
        simpleItem(ModItems.WAXING_AUGMENTER);
        simpleItem(ModItems.WENDARR_GEM);
        simpleItem(ModItems.WISDOM_FRUIT);
        simpleItem(ModItems.ZEPHYR_CHARM);
        simpleItem(ModItems.AURIC_CRYSTAL);
        simpleItem(ModItems.ERRATIC_EMBER);
        simpleItem(ModItems.INGREDIENT_TEMPLATE);
        simpleItem(ModItems.REFINED_POWDER);
        simpleItem(ModItems.ROTTEN_APPLE);
        simpleItem(ModItems.ROTTEN_HEART);
        simpleItem(ModItems.VERDANT_GLOBULE);
        simpleItem(ModItems.CATALYST_STABILITY);
        simpleItem(ModItems.CATALYST_AMPLIFYING);
        simpleItem(ModItems.CATALYST_FOCUSING);
        simpleItem(ModItems.CATALYST_TEMPORAL);
        simpleItem(ModItems.CATALYST_UNSTABLE);
        simpleItem(ModItems.CRYSTAL_SEAL_ALCHEMY);
        simpleItem(ModItems.COMPANION_REROLLER);
        simpleItem(ModItems.POGGING_SEED_BASE);
        simpleItem(ModItems.ECHOING_SEED_BASE);
        simpleItem(ModItems.UNINFUSED_TERRASTEEL_INGOT);
        simpleItem(ModItems.CONCEALED_CHAOS);
        simpleItem(ModItems.YELLOW_VAULT_ESSENCE);
        simpleItem(ModItems.BLUE_VAULT_ESSENCE);
        simpleItem(ModItems.GREEN_VAULT_ESSENCE);
        simpleItem(ModItems.LEAD_DYE_BASE);
        simpleItem(ModItems.CONCENTRATED_VOID);
        simpleItem(ModItems.INSCRIBING_FOCUS);
        simpleItem(ModItems.WEAPON_TYPE_SETTER);

        withExistingParent("owned_crafting_table",
                mcLoc("item/crafting_table"));

        withExistingParent("infused_augment", VaultMod.id("item/augment"));

        spawnEgg(ModItems.BLUE_BLAZE_EGG);
        spawnEgg(ModItems.BOOGIEMAN_EGG);
        spawnEgg(ModItems.MONSTER_EYE_EGG);
        spawnEgg(ModItems.ROBOT_EGG);
        spawnEgg(ModItems.WOLD_EGG);
        spawnEgg(ArsSpawnEggItems.DRYGMY_SPAWN_EGG);

        charm("idona_token");
        charm("tenos_token");
        charm("velara_token");
        charm("wendarr_token");

        simpleResource("alchemy_bottle");
        simpleLayeredResource("bubbling_contents00", "alchemy_bottle", "bubbling_contents00"); // 1 ingredient
        simpleLayeredResource("bubbling_contents01", "alchemy_bottle", "bubbling_contents01"); // 2 ingredients
        simpleLayeredResource("bubbling_contents02", "alchemy_bottle", "bubbling_contents02"); // 3 ingredients
        simpleLayeredResource("bubbling_contents03", "alchemy_bottle", "bubbling_contents03"); // cooking
        generatePotionItem();

        // are we fr
        itemWithTexture(ModItems.UBER_CHAOS_CATALYST, "vault_catalyst_unhinged");
        itemWithTexture(ModItems.STYLISH_FOCUS, "stylish_orb");
        itemWithTexture(ModItems.CRYSTAL_SEAL_RAID_ROCK_INFINITE_HARD, "crystal_seal_raid_infinite_hard");
        itemWithTexture(ModItems.VENDOOR_CAPSTONE, "vendoor_capstone");
        itemWithTexture(ModItems.PROSPEROUS_CAPSTONE, "prosperous_capstone");
        itemWithTexture(ModItems.FRENZY_CAPSTONE, "frenzy_capstone");
        itemWithTexture(ModItems.ENCHANTED_CAPSTONE, "enchanted_capstone");
        itemWithTexture(ModItems.ALL_SEEING_EYE_CAPSTONE, "all_seeing_eye_capstone");

        itemWithTexture(ModItems.TRINKET_POUCH, "standard_trinket_pouch");
        itemWithTexture(ModItems.GOD_OFFERING, "god_blessing_idona");

        //Vault Modifier icon models
        vaultModifier(VaultMod.id("orematic"), "oremania");
        vaultModifier(VaultMod.id("resistant_mobs"));
        vaultModifier(VaultMod.id("phantasmal_mobs"));
        vaultModifier(VaultMod.id("fleet_footed_mobs"), "fleetfooted_mobs");
        vaultModifier(VaultMod.id("witch_party"));
        vaultModifier(VaultMod.id("ghost_party"));
        vaultModifier(VaultMod.id("ghost_town"));
        vaultModifier(VaultMod.id("blinding"));
        vaultModifier(VaultMod.id("corrosive"));
        vaultModifier(VaultMod.id("mildly_enchanted"));
        vaultModifier(VaultMod.id("enchanted"));
        vaultModifier(VaultMod.id("armed"));
        vaultModifier(VaultMod.id("surprise_boxes"));
        vaultModifier(VaultMod.id("fungal"));
        vaultModifier(VaultMod.id("fungal_infestation"));
        vaultModifier(VaultMod.id("safari"));
        vaultModifier(VaultMod.id("winter"));
        vaultModifier(VaultMod.id("retro"));
        vaultModifier(VaultMod.id("sweet_retro"), "candy");
        vaultModifier(VaultMod.id("explosive"));
        vaultModifier(VaultMod.id("electric"));
        vaultModifier(VaultMod.id("acidic"));
        vaultModifier(VaultMod.id("infernal"));
        vaultModifier(VaultMod.id("springy"));
        vaultModifier(VaultMod.id("jumpy_deluxe"));
        vaultModifier(VaultMod.id("plated"));
        vaultModifier(VaultMod.id("stunning"), "hex_stunning");
        vaultModifier(VaultMod.id("blinding"), "hex_blinding");
        vaultModifier(VaultMod.id("raging"));
        vaultModifier(VaultMod.id("spooky"));
        vaultModifier(VaultMod.id("levitation"));
        vaultModifier(VaultMod.id("ghost_town"), "ghost_city");
        vaultModifier(VaultMod.id("vexation"), "vexation");

        skillScrollAbility("colossus");
        skillScrollAbility("expunge");
        skillScrollAbility("wall_of_fangs");
        skillScrollAbility("ultimate_shield");
        skillScroll("fanged_strike");
        skillScroll("execution_strike");
        skillScroll("arcane_strike");
        skillScroll("medic");
        skillScroll("ransack");
        skillScroll("potent_elixir");
        skillScroll("healthy_elixir");
        skillScroll("supply_crates");
        skillScroll("mind_meld");
        skillScroll("momentum_engine");
        skillScroll("lunge");
        skillScroll("stack_master");
        skillScroll("hex_breaker");
        skillScroll("blood_chakra");
        skillScrollVanilla("voltaic_impact");
        skillScrollVanilla("blood_rush");
        skillScrollVanilla("executioner");
        skillScrollVanilla("trap_disarm");


        deckCore(WoldsVaults.id("void_deck_core"));
        deckCore(WoldsVaults.id("tool_deck_core"));
        deckCore(WoldsVaults.id("nitwit_deck_core"));
        deckCore(WoldsVaults.id("natural_deck_core"));
        deckCore(WoldsVaults.id("fae_deck_core"));
        deckCore(WoldsVaults.id("bazaar_deck_core"));
        deckCore(WoldsVaults.id("arsenal_deck_core"));
        deckCore(WoldsVaults.id("aegis_deck_core"));
        deckCore(WoldsVaults.id("temporal_deck_core"));
        deckCore(WoldsVaults.id("talent_deck_core"));
        deckCore(WoldsVaults.id("jupiter_deck_core"));
        deckCore(WoldsVaults.id("pluto_deck_core"));
        deckCore(WoldsVaults.id("adept_deck_core"));
        deckCore(WoldsVaults.id("arcane_deck_core"));
        deckCore(WoldsVaults.id("premium_deck_core"));
        deckCore(WoldsVaults.id("sparkling_deck_core"));
        deckCore(WoldsVaults.id("construction_deck_core"));
        deckCore(WoldsVaults.id("archive_deck_core"));

        ModConfigs.RESEARCHES_GUI = new ResearchesGUIConfig().readConfig();
        ModConfigs.RESEARCHES_GUI.getStyles().forEach((name, s) -> {
            researchToken(ModConfigs.RESEARCHES_GUI.getStyles().get(name).icon);
        });

        CustomInscriptionModelRegistry.getModelMap().forEach(this::allInscription);
        CustomCatalystModelRegistry.getModelMap().forEach(this::vaultCatalyst);

        ModItems.COLORED_UNOBTANIUMS.forEach(((dyeColor, basicItem) -> {
            simpleItem(basicItem);
        }));
        simpleItem(ModItems.RAINBOW_UNOBTANIUM);

        etching(VaultMod.id("concentrate_drain"));
        etching(VaultMod.id("levitation_slow_falling"));
        etching(VaultMod.id("colossus_titan_resistance"));
        etching(VaultMod.id("diffuse_chemical_bomb"));
        etching(VaultMod.id("sneaky_getaway_ninja"));
        etching(VaultMod.id("fireball_volley_mitosis"));
        etching(VaultMod.id("purist_common"));
        etching(VaultMod.id("prudent_chaos"));
        etching(VaultMod.id("reverberation"));
        etching(VaultMod.id("reaving_hemmorage"));
        etching(VaultMod.id("divinity"), "divine");
        etching(VaultMod.id("ingenium"));
        etching(VaultMod.id("pyramid_scheme"));
        etching(VaultMod.id("fireball_greedball"), "treasure");
        etching(VaultMod.id("imploding_barrier"), "implode_mana_regen");
        etching(VaultMod.id("ravenous_fangs"), "bloodfang");
        etching(VaultMod.id("conservation_of_momentum"));

        generateTrinketPouchItem();
        generateLayoutManipulatorItem();
        generateGodOfferingItem();
        generateChiselingFocusItem();
        generateWeaponTypeSetterItem();

        ModCompressibleBlocks.getRegisteredBlocks().forEach((k, v) -> {
            for (int i = 0; i < v.size(); i ++) {
                var name = k.name().toLowerCase();
                withExistingParent(Compressium.MODID + ":" + name + "_" + (i + 1), ResourceLocation.fromNamespaceAndPath(Compressium.MODID, "block/" + name + "_" + (i + 1)));
            }
        });

        try {
            for (Field field : ModRitualDummyItems.class.getDeclaredFields()) {
                if (field.getType() == DummyTooltipItem.class) {
                    DummyTooltipItem item = (DummyTooltipItem) field.get(null);
                    ritualDummy(item);
                }
            }
        } catch (IllegalAccessException e) {
            WoldLogger.error("Failed to access ritual dummy fields via reflection", e);
        }
    }

    private ItemModelBuilder ritualDummy(Item item) {
        return withExistingParent("item/" + item.getRegistryName().getPath(), ResourceLocation.fromNamespaceAndPath(Occultism.MODID, "ritual_dummy"));
    }

    private ItemModelBuilder simpleItem(Item item) {
        return withExistingParent(item.getRegistryName().getPath(),
                ResourceLocation.parse("item/generated")).texture("layer0",
                WoldsVaults.id("item/" + item.getRegistryName().getPath()));
    }

    private ItemModelBuilder shuffleSeal(Item item) {
        return withExistingParent(item.getRegistryName().getPath(),
                ResourceLocation.parse("item/generated")).texture("layer0",
                WoldsVaults.id("item/" + item.getRegistryName().getPath())).texture("layer1", VaultMod.id("item/shuffle_seal_overlay"));
    }

    public ItemModelBuilder skillScrollAbility(String skillId) {
        return getBuilder(VaultMod.id("item/skills/" + skillId).toString())
                .parent(new ModelFile.UncheckedModelFile("item/generated"))
                .texture("layer0",
                        WoldsVaults.id("gui/abilities/" + skillId));
    }

    public ItemModelBuilder skillScroll(String skillId) {
        return getBuilder(VaultMod.id("item/skills/" + skillId).toString())
                .parent(new ModelFile.UncheckedModelFile("item/generated"))
                .texture("layer0",
                        WoldsVaults.id("gui/skills/" + skillId));
    }

    public ItemModelBuilder skillScrollVanilla(String skillId) {
        return getBuilder(VaultMod.id("item/skills/" + skillId).toString())
                .parent(new ModelFile.UncheckedModelFile("item/generated"))
                .texture("layer0",
                        VaultMod.id("gui/skills/" + skillId));
    }

    public ItemModelBuilder researchToken(ResourceLocation icon) {
        return getBuilder(WoldsVaults.id("item/researches/" + ResourceLocUtils.getStrippedPath(icon)).toString())
                .parent(new ModelFile.UncheckedModelFile("item/generated"))
                .texture("layer0",
                        VaultMod.id("gui/researches/" + ResourceLocUtils.getStrippedPath(icon)));
    }

    public ItemModelBuilder etching(ResourceLocation icon) {
        return getBuilder(VaultMod.id("item/gear/etching/" + ResourceLocUtils.getStrippedPath(icon)).toString())
                .parent(new ModelFile.UncheckedModelFile("item/generated"))
                .texture("layer0",
                        VaultMod.id("item/gear/etching/" + ResourceLocUtils.getStrippedPath(icon)));
    }

    public ItemModelBuilder etching(ResourceLocation icon, String replacementName) {
        return getBuilder(VaultMod.id("item/gear/etching/" + ResourceLocUtils.getStrippedPath(icon)).toString())
                .parent(new ModelFile.UncheckedModelFile("item/generated"))
                .texture("layer0",
                        VaultMod.id("item/gear/etching/" + replacementName));
    }

    private ItemModelBuilder vaultModifier(ResourceLocation modifierId) {
        return getBuilder(VaultMod.id("item/modifiers/" + modifierId.getPath()).toString())
                .parent(new ModelFile.UncheckedModelFile("item/generated"))
                .texture("layer0",
                        VaultMod.id("item/modifiers/" + modifierId.getPath()));
    }

    private ItemModelBuilder deckCore(ResourceLocation deckCoreId, @Nullable String type) {
        return getBuilder(WoldsVaults.id("item/deck_cores/" + deckCoreId.getPath()).toString() + ((type != null) ? "_" + type : ""))
                .parent(new ModelFile.UncheckedModelFile("item/generated"))
                .texture("layer0",
                        WoldsVaults.id("item/deck_cores/" + deckCoreId.getPath() + ((type != null) ? "_" + type : "")));
    }

    private ItemModelBuilder deckCore(ResourceLocation deckCoreId) {
        deckCore(deckCoreId, "lesser");
        deckCore(deckCoreId, null);
        return deckCore(deckCoreId, "greater");
    }

    private ItemModelBuilder vaultInscription(int modelNumber) {
        return getBuilder(VaultMod.id("item/inscription/" + modelNumber).toString())
                .parent(new ModelFile.UncheckedModelFile("item/generated"))
                .texture("layer0",
                        VaultMod.id("item/inscription/" + modelNumber));
    }

    private void allInscription(int modelNumber, String modelNameOverride) {
        vaultInscription(modelNumber, modelNameOverride);
        vaultSuperInscription(modelNumber, modelNameOverride);
    }

    private ItemModelBuilder vaultInscription(int modelNumber, String modelNameOverride) {
        return getBuilder(VaultMod.id("item/inscription/" + modelNumber).toString())
                .parent(new ModelFile.UncheckedModelFile("item/generated"))
                .texture("layer0",
                        VaultMod.id("item/inscription/" + modelNameOverride));
    }

    private ItemModelBuilder vaultSuperInscription(int modelNumber, String modelNameOverride) {
        return getBuilder(VaultMod.id("item/inscription/super/" + modelNumber).toString())
                .parent(new ModelFile.UncheckedModelFile("item/generated"))
                .texture("layer0",
                        VaultMod.id("item/inscription/" + modelNameOverride));
    }


    private ItemModelBuilder vaultCatalyst(int modelNumber, String modelNameOverride) {
        return getBuilder(VaultMod.id("item/catalyst/" + modelNumber).toString())
                .parent(new ModelFile.UncheckedModelFile("item/generated"))
                .texture("layer0",
                        VaultMod.id("item/catalyst/" + modelNameOverride));
    }



    private ItemModelBuilder vaultModifier(ResourceLocation modifierId, String modifierNameOverride) {
        return getBuilder(VaultMod.id("item/modifiers/" + modifierNameOverride).toString())
                .parent(new ModelFile.UncheckedModelFile("item/generated"))
                .texture("layer0",
                        VaultMod.id("item/modifiers/" + modifierId.getPath()));
    }

    private ItemModelBuilder simpleResource(String resource) {
        return withExistingParent(resource,
                ResourceLocation.parse("item/generated")).texture("layer0",
                WoldsVaults.id("item/" + resource));
    }

    private ItemModelBuilder simpleLayeredResource(String modelName, String base, String overlay) {
        return withExistingParent(modelName, ResourceLocation.parse("item/generated"))
                .texture("layer0", WoldsVaults.id("item/" + base))
                .texture("layer1", WoldsVaults.id("item/" + overlay));
    }

    private ItemModelBuilder charm(String resource) {
        return withExistingParent("charm/" + resource,
                ResourceLocation.parse("item/generated")).texture("layer0",
                WoldsVaults.id("item/" + resource));
    }


    private ItemModelBuilder handheldItem(Item item) {
        return withExistingParent(item.getRegistryName().getPath(),
                ResourceLocation.parse("item/handheld")).texture("layer0",
                WoldsVaults.id("item/" + item.getRegistryName().getPath()));
    }

    private void spawnEgg(Item item) {
        withExistingParent(item.getRegistryName().getPath(), ResourceLocation.parse("item/template_spawn_egg"));
    }

    private ItemModelBuilder itemWithTexture(Item item, String texture) {
        return withExistingParent(item.getRegistryName().getPath(),
                ResourceLocation.parse("item/generated")).texture("layer0",
                WoldsVaults.id("item/" + texture));
    }


    private void generatePotionItem() {
        getBuilder(ModItems.DECO_POTION.getRegistryName().getPath())
                .parent(new ModelFile.UncheckedModelFile("item/generated"))
                .texture("layer0", modLoc("item/alchemy_bottle"))
                .override()
                .predicate(WoldsVaults.id("potion_variant"), 0.1f)
                .model(new ModelFile.UncheckedModelFile(modLoc("item/bubbling_contents00")))
                .end()
                .override()
                .predicate(WoldsVaults.id("potion_variant"), 0.2f)
                .model(new ModelFile.UncheckedModelFile(modLoc("item/bubbling_contents01")))
                .end()
                .override()
                .predicate(WoldsVaults.id("potion_variant"), 0.3f)
                .model(new ModelFile.UncheckedModelFile(modLoc("item/bubbling_contents02")))
                .end()
                .override()
                .predicate(WoldsVaults.id("potion_variant"), 0.4f)
                .model(new ModelFile.UncheckedModelFile(modLoc("item/bubbling_contents03")))
                .end();
    }

    private void generateTrinketPouchItem() {
        ItemModelBuilder builder = getBuilder(ModItems.TRINKET_POUCH.getRegistryName().getPath())
                .parent(new ModelFile.UncheckedModelFile("item/generated"))
                .texture("layer0", modLoc("item/standard_trinket_pouch"));

        addPouchOverride(builder, 0.01F, "basic_pouch_classic");
        addPouchOverride(builder, 0.02F, "basic_pouch_r");
        addPouchOverride(builder, 0.03F, "basic_pouch_g");
        addPouchOverride(builder, 0.04F, "standard_trinket_pouch");
        addPouchOverride(builder, 0.05F, "explorer_trinket_pouch");
        addPouchOverride(builder, 0.06F, "light_trinket_pouch");
        addPouchOverride(builder, 0.07F, "wizard_trinket_pouch");
        addPouchOverride(builder, 0.08F, "heavy_trinket_pouch");
        addPouchOverride(builder, 0.09F, "slayer_trinket_pouch");
        addPouchOverride(builder, 0.10F, "looters_trinket_pouch");
        addPouchOverride(builder, 0.11F, "warrior_trinket_pouch");
        addPouchOverride(builder, 0.12F, "hyper_trinket_pouch");
        addPouchOverride(builder, 0.13F, "prismatic_trinket_pouch");
    }

    private void addPouchOverride(ItemModelBuilder builder, float value, String modelName) {
        simpleResource(modelName);
        builder.override()
                .predicate(WoldsVaults.id("pouch_id"), value)
                .model(new ModelFile.UncheckedModelFile(modLoc("item/" + modelName)))
                .end();
    }

    private static final List<String> LAYOUT_TYPES = List.of(
            "circle",
            "infinite",
            "polygon",
            "rings",
            "spiral",
            "tunnels",
            "wave"
    );

    private void generateGodOfferingItem() {
        String baseName = ModItems.GOD_OFFERING.getRegistryName().getPath();
        ItemModelBuilder builder = getBuilder(baseName)
                .parent(new ModelFile.UncheckedModelFile("item/generated"))
                .texture("layer0", VaultMod.id("item/god_blessing_idona"));

        addGodOfferingOverride(builder, 0.01F, "god_blessing_idona");
        addGodOfferingOverride(builder, 0.02F, "god_blessing_tenos");
        addGodOfferingOverride(builder, 0.03F, "god_blessing_velara");
        addGodOfferingOverride(builder, 0.04F, "god_blessing_wendarr");
    }

    private void addGodOfferingOverride(ItemModelBuilder builder, float value, String vaultModelPath) {
        builder.override()
                .predicate(WoldsVaults.id("god_offering"), value)
                .model(new ModelFile.UncheckedModelFile(VaultMod.id("item/" + vaultModelPath)))
                .end();
    }

    private void generateLayoutManipulatorItem() {
        String baseName = ModItems.LAYOUT_MANIPULATOR.getRegistryName().getPath();
        ItemModelBuilder builder = getBuilder(baseName)
                .parent(new ModelFile.UncheckedModelFile("item/generated"))
                .texture("layer0", modLoc("item/" + baseName));

        for (int i = 0; i < LAYOUT_TYPES.size(); i++) {
            String type = LAYOUT_TYPES.get(i);
            float value = (float) Math.round((i + 1) * 1.0) / 100.0F;
            String relativePath = baseName + "/" + type;
            String itemModelPath = "item/" + relativePath;

            withExistingParent(itemModelPath, ResourceLocation.parse("item/generated"))
                    .texture("layer0", WoldsVaults.id("item/" + relativePath));

            builder.override()
                    .predicate(WoldsVaults.id("layout_type"), value)
                    .model(new ModelFile.UncheckedModelFile(modLoc(itemModelPath)))
                    .end();
        }
    }

    private void generateChiselingFocusItem() {
        String baseName = ModItems.CHISELING_FOCUS.getRegistryName().getPath();
        ItemModelBuilder builder = getBuilder(baseName)
                .parent(new ModelFile.UncheckedModelFile("item/generated"))
                .texture("layer0", modLoc("item/" + baseName));

        List<String> types = ToolModifierNullifyingItem.CHISELING_MODIFIER_TYPES;
        for (int i = 0; i < types.size(); i++) {
            String modifierType = types.get(i);
            float value = (float) Math.round((i + 1) * 1.0) / 100.0F;
            String relativePath = baseName + "/" + baseName + "_" + modifierType;
            String itemModelPath = "item/" + relativePath;

            withExistingParent(itemModelPath, ResourceLocation.parse("item/generated"))
                    .texture("layer0", WoldsVaults.id("item/" + relativePath));

            builder.override()
                    .predicate(WoldsVaults.id("chiseling_modifier"), value)
                    .model(new ModelFile.UncheckedModelFile(modLoc(itemModelPath)))
                    .end();
        }
    }

    private void generateWeaponTypeSetterItem() {
        String baseName = ModItems.WEAPON_TYPE_SETTER.getRegistryName().getPath();
        String texturePrefix = baseName + "/" + baseName + "_";

        ItemModelBuilder builder = getBuilder(baseName)
                .parent(new ModelFile.UncheckedModelFile("item/generated"))
                .texture("layer0", modLoc("item/" + texturePrefix + "blank"));

        Map<String, String> variants = new LinkedHashMap<>();
        variants.put("Anchor", "anchor");
        variants.put("Axe", "axe");
        variants.put("Battlestaff", "battlestaff");
        variants.put("Claw", "claw");
        variants.put("Claymore", "claymore");
        variants.put("Cutlass", "cutlass");
        variants.put("Dagger", "dagger");
        variants.put("Double-Axe", "double_axe");
        variants.put("Fist", "fist");
        variants.put("Hammer", "hammer");
        variants.put("Katana", "katana");
        variants.put("Pickaxe", "pickaxe");
        variants.put("Rapier", "rapier");
        variants.put("Spear", "spear");
        variants.put("Staff", "staff");
        variants.put("Sword", "sword");
        variants.put("Trident", "trident");
        variants.put("Twin-Blade", "twin_blade");
        variants.put("Wand", "wand");
        variants.put("Halberd", "halberd");
        variants.put("None", "blank");

        int index = 0;
        for (Map.Entry<String, String> entry : variants.entrySet()) {
            String modifierName = entry.getKey();
            String stem = entry.getValue();
            Float predicateValue = ModItemProperties.WEAPON_TYPE_TO_INDEX.get(modifierName);
            if (predicateValue == null) {
                predicateValue = (float) Math.round((++index) * 1.0) / 100.0F;
            }

            String subModelName = baseName + "/" + baseName + "_" + stem;
            String subModelPath = "item/" + subModelName;
            String texturePath = "item/" + texturePrefix + stem;

            withExistingParent(subModelPath, mcLoc("item/generated"))
                    .texture("layer0", modLoc(texturePath));

            builder.override()
                    .predicate(WoldsVaults.id("weapon_type"), predicateValue)
                    .model(new ModelFile.UncheckedModelFile(modLoc(subModelPath)))
                    .end();
        }
    }
}
