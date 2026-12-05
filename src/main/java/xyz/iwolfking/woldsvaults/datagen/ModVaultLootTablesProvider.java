package xyz.iwolfking.woldsvaults.datagen;

import iskallia.vault.VaultMod;
import iskallia.vault.core.world.roll.IntRoll;
import iskallia.vault.init.ModBlocks;
import iskallia.vault.init.ModItems;
import net.minecraft.data.DataGenerator;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Blocks;
import xyz.iwolfking.vhapi.api.datagen.gen.AbstractLootTableProvider;
import xyz.iwolfking.woldsvaults.WoldsVaults;
import xyz.iwolfking.woldsvaults.api.data.WoldConstants;
import xyz.iwolfking.woldsvaults.api.data.loot.ChestLoot;
import xyz.iwolfking.woldsvaults.api.lib.LeveledPoolConfigurer;

import javax.annotation.Nullable;
import java.util.Arrays;
import java.util.List;
import java.util.function.Consumer;

public class ModVaultLootTablesProvider extends AbstractLootTableProvider {
    protected ModVaultLootTablesProvider(DataGenerator generator) {
        super(generator, WoldsVaults.MOD_ID);
    }

    private static final List<Item> gearItems = WoldConstants.ALL_VAULT_GEAR_ITEMS.get();
    private static final int[] standardLevels = new int[]{0, 20, 50, 100};
    @Override
    public void registerLootTables() {
        //Completion Crates
        generateCompletionCrates("base_crate", IntRoll.ofConstant(1), IntRoll.ofConstant(1), IntRoll.ofConstant(2), IntRoll.ofConstant(3), IntRoll.ofConstant(1), IntRoll.ofConstant(1), IntRoll.ofConstant(1), IntRoll.ofConstant(1), IntRoll.ofConstant(1), IntRoll.ofConstant(1), IntRoll.ofConstant(1), 0, null);
        generateCompletionCrates("base_crate_cursed", IntRoll.ofConstant(2), IntRoll.ofConstant(2), IntRoll.ofConstant(3), IntRoll.ofConstant(8), IntRoll.ofConstant(2), IntRoll.ofConstant(2), IntRoll.ofConstant(2), IntRoll.ofConstant(2), IntRoll.ofConstant(2), IntRoll.ofConstant(2), IntRoll.ofConstant(2), 50, additionalEntries -> {
            additionalEntries.pool(1, poolBuilder -> {
                poolBuilder.item(1, ModItems.JEWEL_POUCH.getRegistryName().toString(), 1, 1);
            });
            additionalEntries.pool(1, poolBuilder -> {
                poolBuilder.item(1, xyz.iwolfking.woldsvaults.init.ModItems.OMEGA_BOX.getRegistryName().toString(), 1, 1);
                poolBuilder.item(10, xyz.iwolfking.woldsvaults.init.ModItems.AUGMENT_BOX.getRegistryName().toString(), 1, 1);
                poolBuilder.item(10, xyz.iwolfking.woldsvaults.init.ModItems.INSCRIPTION_BOX.getRegistryName().toString(), 1, 1);
                poolBuilder.item(20, xyz.iwolfking.woldsvaults.init.ModItems.CATALYST_BOX.getRegistryName().toString(), 1, 1);
                poolBuilder.item(50, xyz.iwolfking.woldsvaults.init.ModItems.GEM_BOX.getRegistryName().toString(), 4, 8);
                poolBuilder.item(9, ModItems.POG.getRegistryName().toString(), 1, 1);
                poolBuilder.item(5, ModItems.SOUR_ORANGE.getRegistryName().toString(), 1, 1);
                poolBuilder.item(15, ModItems.BLACK_CHROMATIC_STEEL_INGOT.getRegistryName().toString(), 1, 1);
            });
        });
        generateCompletionCrates("base_crate_2", IntRoll.ofConstant(2), IntRoll.ofConstant(2), IntRoll.ofConstant(3), IntRoll.ofConstant(6), IntRoll.ofConstant(2), IntRoll.ofConstant(2), IntRoll.ofConstant(2), IntRoll.ofConstant(2), IntRoll.ofConstant(2), IntRoll.ofConstant(2), IntRoll.ofConstant(2), 0, null);
        generateCompletionCrates("base_crate_cursed_2", IntRoll.ofConstant(3), IntRoll.ofConstant(3), IntRoll.ofConstant(4), IntRoll.ofConstant(10), IntRoll.ofConstant(3), IntRoll.ofConstant(3), IntRoll.ofConstant(3), IntRoll.ofConstant(3), IntRoll.ofConstant(3), IntRoll.ofConstant(3), IntRoll.ofConstant(3), 50, additionalEntries -> {
            additionalEntries.pool(1, poolBuilder -> {
                poolBuilder.item(1, ModItems.JEWEL_POUCH.getRegistryName().toString(), 2, 2);
            });
            additionalEntries.pool(1, poolBuilder -> {
                poolBuilder.item(1, xyz.iwolfking.woldsvaults.init.ModItems.OMEGA_BOX.getRegistryName().toString(), 1, 1);
                poolBuilder.item(10, xyz.iwolfking.woldsvaults.init.ModItems.AUGMENT_BOX.getRegistryName().toString(), 1, 1);
                poolBuilder.item(10, xyz.iwolfking.woldsvaults.init.ModItems.INSCRIPTION_BOX.getRegistryName().toString(), 1, 1);
                poolBuilder.item(20, xyz.iwolfking.woldsvaults.init.ModItems.CATALYST_BOX.getRegistryName().toString(), 1, 1);
                poolBuilder.item(50, xyz.iwolfking.woldsvaults.init.ModItems.GEM_BOX.getRegistryName().toString(), 4, 8);
                poolBuilder.item(9, ModItems.POG.getRegistryName().toString(), 1, 1);
                poolBuilder.item(5, ModItems.SOUR_ORANGE.getRegistryName().toString(), 1, 1);
                poolBuilder.item(15, ModItems.BLACK_CHROMATIC_STEEL_INGOT.getRegistryName().toString(), 1, 1);
            });
        });
        generateCompletionCrates("base_crate_3", IntRoll.ofConstant(3), IntRoll.ofConstant(3), IntRoll.ofConstant(4), IntRoll.ofConstant(9), IntRoll.ofConstant(3), IntRoll.ofConstant(3), IntRoll.ofConstant(3), IntRoll.ofConstant(3), IntRoll.ofConstant(3), IntRoll.ofConstant(3), IntRoll.ofConstant(3), 0, null);
        generateCompletionCrates("base_crate_cursed_3", IntRoll.ofConstant(4), IntRoll.ofConstant(4), IntRoll.ofConstant(5), IntRoll.ofConstant(15), IntRoll.ofConstant(4), IntRoll.ofConstant(4), IntRoll.ofConstant(4), IntRoll.ofConstant(4), IntRoll.ofConstant(4), IntRoll.ofConstant(4), IntRoll.ofConstant(4), 0, additionalEntries -> {
            additionalEntries.pool(1, poolBuilder -> {
                poolBuilder.item(1, ModItems.JEWEL_POUCH.getRegistryName().toString(), 3, 3);
            });
            additionalEntries.pool(1, poolBuilder -> {
                poolBuilder.item(1, xyz.iwolfking.woldsvaults.init.ModItems.OMEGA_BOX.getRegistryName().toString(), 1, 1);
                poolBuilder.item(10, xyz.iwolfking.woldsvaults.init.ModItems.AUGMENT_BOX.getRegistryName().toString(), 1, 1);
                poolBuilder.item(10, xyz.iwolfking.woldsvaults.init.ModItems.INSCRIPTION_BOX.getRegistryName().toString(), 1, 1);
                poolBuilder.item(20, xyz.iwolfking.woldsvaults.init.ModItems.CATALYST_BOX.getRegistryName().toString(), 1, 1);
                poolBuilder.item(50, xyz.iwolfking.woldsvaults.init.ModItems.GEM_BOX.getRegistryName().toString(), 4, 8);
                poolBuilder.item(9, ModItems.POG.getRegistryName().toString(), 1, 1);
                poolBuilder.item(5, ModItems.SOUR_ORANGE.getRegistryName().toString(), 1, 1);
                poolBuilder.item(15, ModItems.BLACK_CHROMATIC_STEEL_INGOT.getRegistryName().toString(), 1, 1);
            });
        });

        //Treasure Chests
        generateTreasureChest(
                WoldsVaults.id("treasure_chest_lvl50"),
                VaultMod.id("treasure"),
                VaultMod.id("treasure_chest"),
                VaultMod.id("treasure_bonus"),
                VaultMod.id("treasure_chest_crystals"),
                4,
                null,
                null,
                null
        );
        generateTreasureChest(
                WoldsVaults.id("treasure_chest_idona"),
                VaultMod.id("idona"),
                VaultMod.id("treasure_bonus"),
                VaultMod.id("idona_bonus"),
                VaultMod.id("treasure_chest_crystals"),
                4,
                common -> common
                        .item(4, ModItems.RED_VAULT_ESSENCE.getRegistryName().toString(), 4, 8)
                        .itemSnbt(4, ModItems.BOOSTER_PACK.getRegistryName().toString(), 1, 1, "{\"id\": \"the_vault:hellish_pack\"}"),
                null,
                null
        );

        generateTreasureChest(
                WoldsVaults.id("treasure_chest_velara"),
                VaultMod.id("idona"),
                VaultMod.id("treasure_bonus"),
                VaultMod.id("idona_bonus"),
                VaultMod.id("treasure_chest_crystals"),
                4,
                common -> common
                        .item(4, xyz.iwolfking.woldsvaults.init.ModItems.GREEN_VAULT_ESSENCE.getRegistryName().toString(), 4, 8)
                        .itemSnbt(4, ModItems.BOOSTER_PACK.getRegistryName().toString(), 1, 1, "{\"id\": \"the_vault:grove_pack\"}"),
                null,
                null
        );

        generateTreasureChest(
                WoldsVaults.id("treasure_chest_tenos"),
                VaultMod.id("tenos"),
                VaultMod.id("treasure_bonus"),
                VaultMod.id("tenos_bonus"),
                VaultMod.id("treasure_chest_crystals"),
                4,
                common -> common
                        .item(4, xyz.iwolfking.woldsvaults.init.ModItems.BLUE_VAULT_ESSENCE.getRegistryName().toString(), 4, 8)
                        .itemSnbt(4, ModItems.BOOSTER_PACK.getRegistryName().toString(), 1, 1, "{\"id\": \"the_vault:library_pack\"}"),
                null,
                null
        );

        generateTreasureChest(
                WoldsVaults.id("treasure_chest_wendarr"),
                VaultMod.id("wendarr"),
                VaultMod.id("treasure_bonus"),
                VaultMod.id("wendarr_bonus"),
                VaultMod.id("treasure_chest_crystals"),
                4,
                common -> common
                        .item(4, xyz.iwolfking.woldsvaults.init.ModItems.YELLOW_VAULT_ESSENCE.getRegistryName().toString(), 4, 8)
                        .itemSnbt(4, ModItems.BOOSTER_PACK.getRegistryName().toString(), 1, 1, "{\"id\": \"the_vault:museum_pack\"}"),
                null,
                null
        );

        //Chest Loot Tables
        generateLeveledChest(VaultMod.id("wooden_chest"), new int[]{0, 20, 30}, 12, 15, ChestLoot.Wooden.common, ChestLoot.Wooden.rare, ChestLoot.Wooden.epic, ChestLoot.Wooden.omega, true);

        addLeveledChestTable(
                VaultMod.id("wooden_chest_map"),
                100,
                12,
                15,
                ChestLoot.Wooden.common,
                ChestLoot.Wooden.rare,
                ChestLoot.Wooden.epic,
                (AbstractLootTableProvider.PoolBuilder pool, int level) -> {
                    ChestLoot.Wooden.omega.configure(pool, level);
                    pool.item(1, xyz.iwolfking.woldsvaults.init.ModItems.AUGMENT_BOX, 1, 1);
                }
        );

        generateLeveledChest(
                VaultMod.id("gilded_chest"),
                new int[]{0, 20, 50},
                12,
                15,
                ChestLoot.Gilded.common,
                ChestLoot.Gilded.rare,
                ChestLoot.Gilded.epic,
                ChestLoot.Gilded.omega,
                true
        );

        generateLeveledChest(
                VaultMod.id("gilded_strongbox"),
                new int[]{50},
                1,
                3,
                ChestLoot.Gilded.strongboxCommon,
                ChestLoot.Gilded.strongboxRare,
                ChestLoot.Gilded.strongboxEpic,
                ChestLoot.Gilded.strongboxOmega,
                true
        );

        addLeveledChestTable(
                VaultMod.id("gilded_strongbox_100_map"),
                100,
                12,
                15,
                ChestLoot.Gilded.strongboxCommon,
                ChestLoot.Gilded.strongboxRare,
                ChestLoot.Gilded.strongboxEpicMap,
                ChestLoot.Gilded.strongboxOmegaMap
        );

        addLeveledChestTable(
                VaultMod.id("gilded_chest_map"),
                30,
                12,
                15,
                ChestLoot.Gilded.mapCommon,
                ChestLoot.Gilded.mapRare,
                ChestLoot.Gilded.mapEpic,
                ChestLoot.Gilded.mapOmega
        );


        generateLeveledChest(
                VaultMod.id("living_chest"),
                new int[]{0, 10, 20, 30, 40, 50, 60, 70},
                12,
                15,
                ChestLoot.Living.common,
                ChestLoot.Living.rare,
                ChestLoot.Living.epic,
                ChestLoot.Living.omega,
                true
        );

        generateLeveledChest(
                VaultMod.id("living_strongbox"),
                new int[]{50},
                24,
                36,
                ChestLoot.Living.strongboxCommon,
                ChestLoot.Living.strongboxRare,
                ChestLoot.Living.strongboxEpic,
                ChestLoot.Living.strongboxOmega,
                true
        );

        addLeveledChestTable(
                VaultMod.id("living_chest_map"),
                100,
                12,
                15,
                ChestLoot.Living.common,
                ChestLoot.Living.mapRare,
                ChestLoot.Living.epic,
                ChestLoot.Living.mapOmega
        );

        addLeveledChestTable(
                VaultMod.id("living_strongbox_100_map"),
                100,
                24,
                36,
                ChestLoot.Living.strongboxCommon,
                ChestLoot.Living.strongboxRare,
                ChestLoot.Living.strongboxEpic,
                ChestLoot.Living.strongboxOmega
        );

        generateLeveledChest(
                VaultMod.id("ornate_chest"),
                new int[]{0, 20, 30, 50, 65},
                12,
                15,
                ChestLoot.Ornate.common,
                ChestLoot.Ornate.rare,
                ChestLoot.Ornate.epic,
                ChestLoot.Ornate.omega,
                true
        );

        generateLeveledChest(
                VaultMod.id("ornate_strongbox"),
                new int[]{50, 65},
                1,
                3,
                ChestLoot.Ornate.strongboxCommon,
                ChestLoot.Ornate.strongboxRare,
                ChestLoot.Ornate.strongboxEpic,
                ChestLoot.Ornate.strongboxOmega,
                true
        );

        addLeveledChestTable(
                VaultMod.id("ornate_chest_map"),
                100,
                12,
                15,
                ChestLoot.Ornate.mapCommon,
                ChestLoot.Ornate.mapRare,
                ChestLoot.Ornate.mapEpic,
                ChestLoot.Ornate.mapOmega
        );

        addLeveledChestTable(
                VaultMod.id("ornate_strongbox_100_map"),
                100,
                12,
                15,
                ChestLoot.Ornate.strongboxCommon,
                ChestLoot.Ornate.strongboxRare,
                ChestLoot.Ornate.strongboxMapEpic,
                ChestLoot.Ornate.strongboxMapOmega
        );

        //New tables
        add(WoldsVaults.id("mob_gem_drops"), lootBuilder -> {
            lootBuilder.entry(entryBuilder -> {
                entryBuilder.pool(1, poolBuilder -> {
                    poolBuilder.item(45, ModItems.LARIMAR_GEM.getRegistryName().toString(), 1, 1);
                    poolBuilder.item(19, ModItems.BENITOITE_GEM.getRegistryName().toString(), 1, 1);
                    poolBuilder.item(10, ModItems.PAINITE_GEM.getRegistryName().toString(), 1, 1);
                    poolBuilder.item(10, ModItems.ALEXANDRITE_GEM.getRegistryName().toString(), 1, 1);
                    poolBuilder.item(10, ModItems.WUTODIE_GEM.getRegistryName().toString(), 1, 1);
                    poolBuilder.item(5, ModItems.BLACK_OPAL_GEM.getRegistryName().toString(), 1, 1);
                    poolBuilder.item(1, ModItems.ECHO_GEM.getRegistryName().toString(), 1, 1);
                });
            });
        });
        add(WoldsVaults.id("cosmic_chests"), lootBuilder -> {
            lootBuilder.entry(entryBuilder -> {
               entryBuilder.pool(1, poolBuilder -> {
                   poolBuilder.item(1, ModItems.COSMIC_DUST.getRegistryName().toString(), 1, 1);
               });
                entryBuilder.pool(3, poolBuilder -> {
                    poolBuilder.item(1, Blocks.AIR.getRegistryName().toString(), 1, 1);
                });
            });
        });
        add(WoldsVaults.id("trove_sand"), lootBuilder -> {
           lootBuilder.entry(entryBuilder -> {
              entryBuilder.rolls(1, 1)
                      .pool(1, poolBuilder -> {
                          poolBuilder
                                  .item(105, ModBlocks.VAULT_BRONZE.getRegistryName().toString(), 10, 16)
                                  .item(80, ModBlocks.VAULT_SILVER.getRegistryName().toString(), 3, 6)
                                  .item(10, ModBlocks.VAULT_GOLD.getRegistryName().toString(), 4, 8)
                                  .item(5, ModBlocks.VAULT_PLATINUM.getRegistryName().toString(), 1, 2)
                                  .item(8, ModItems.VAULT_CATALYST.getRegistryName().toString(), 1, 1)
                                  .item(2, xyz.iwolfking.woldsvaults.init.ModItems.OMEGA_BOX.getRegistryName().toString(), 1, 1)
                                  .item(8, ModItems.JEWEL_POUCH.getRegistryName().toString(), 4, 8)
                                  .item(4, ModItems.POG.getRegistryName().toString(), 4, 4)
                                  .item(1, ModItems.COMPANION_EGG.getRegistryName().toString(), 4, 4)
                                  .item(2, ModItems.COMPANION_HEAL.getRegistryName().toString(), 4, 4)
                                  .item(3, ModItems.ECHO_GEM.getRegistryName().toString(), 4, 4)
                                  .item(6, ModItems.BLACK_OPAL_GEM.getRegistryName().toString(), 3, 6)
                                  .item(8, ModItems.KEY_PIECE.getRegistryName().toString(), 4, 4)
                                  .item(2, ModItems.TRINKET.getRegistryName().toString(), 1, 1);
                          boosterPack(poolBuilder, 15, VaultMod.id("treasure_pack"));
                          deckCore(poolBuilder, 4, "@default");
                          inscription(poolBuilder, 6, VaultMod.id("random"));
                          infusedCatalyst(poolBuilder, 15, VaultMod.id("treasure_bonus").toString());
                      });
           });
        });
        add(WoldsVaults.id("trove_sand_map"), lootBuilder -> {
            lootBuilder.entry(entryBuilder -> {
                entryBuilder.rolls(1, 1)
                        .pool(1, poolBuilder -> {
                            poolBuilder
                                    .item(10, ModBlocks.VAULT_GOLD.getRegistryName().toString(), 4, 8)
                                    .item(5, ModBlocks.VAULT_PLATINUM.getRegistryName().toString(), 1, 2)
                                    .item(8, ModItems.VAULT_CATALYST.getRegistryName().toString(), 1, 1)
                                    .item(2, xyz.iwolfking.woldsvaults.init.ModItems.OMEGA_BOX.getRegistryName().toString(), 1, 1)
                                    .item(8, ModItems.JEWEL_POUCH.getRegistryName().toString(), 4, 8)
                                    .item(4, ModItems.POG.getRegistryName().toString(), 4, 4)
                                    .item(1, ModItems.COMPANION_EGG.getRegistryName().toString(), 4, 4)
                                    .item(2, ModItems.COMPANION_HEAL.getRegistryName().toString(), 4, 4)
                                    .item(3, ModItems.ECHO_GEM.getRegistryName().toString(), 2, 3)
                                    .item(6, ModItems.BLACK_OPAL_GEM.getRegistryName().toString(), 3, 6)
                                    .item(8, ModItems.KEY_PIECE.getRegistryName().toString(), 4, 4)
                                    .item(2, ModItems.TRINKET.getRegistryName().toString(), 1, 1);
                            boosterPack(poolBuilder, 15, VaultMod.id("treasure_pack"));
                            inscription(poolBuilder, 4, VaultMod.id("random"));
                            deckCore(poolBuilder, 3, "@default", "greater");
                            infusedCatalyst(poolBuilder, 6, VaultMod.id("treasure_bonus").toString());
                            vaultMap(poolBuilder, 2, "gear_completion", -1);
                        });
            });
        });
        add(VaultMod.id("survival_gear_cache"), lootBuilder -> {
            lootBuilder.entry(entryBuilder -> {
                entryBuilder.rolls(1, 1)
                        .pool(1, poolBuilder -> {
                            gearItems.forEach(item -> poolBuilder.itemNbt(6, item.getRegistryName().toString(), 1, 1, nbt -> {
                                nbt.put("the_vault:gear_roll_type", "Rare+");
                            }));
                            gearItems.forEach(item -> poolBuilder.itemNbt(2, item.getRegistryName().toString(), 1, 1, nbt -> {
                                nbt.put("the_vault:gear_roll_type", "Rare+");
                                nbt.put("the_vault:is_legendary", "true");
                            }));
                            gearItems.forEach(item -> poolBuilder.itemNbt(1, item.getRegistryName().toString(), 1, 1, nbt -> {
                                nbt.put("the_vault:gear_roll_type_pool", "Chaotic");
                            }));
                            poolBuilder.itemNbt(6, ModItems.MAGNET.getRegistryName().toString(), 1, 1, nbt -> {
                                nbt.put("the_vault:gear_unique_pool", "woldsvaults:aural_magnet");
                                nbt.put("the_vault:gear_roll_type", "Unique");
                            });
                            poolBuilder.itemNbt(6, ModItems.SWORD.getRegistryName().toString(), 1, 1, nbt -> {
                                nbt.put("the_vault:gear_unique_pool", "woldsvaults:lava_chicken_sword");
                                nbt.put("the_vault:gear_roll_type", "Unique");
                            });
                            poolBuilder.itemNbt(6, xyz.iwolfking.woldsvaults.init.ModItems.TRIDENT.getRegistryName().toString(), 1, 1, nbt -> {
                                nbt.put("the_vault:gear_unique_pool", "woldsvaults:fork_of_the_glutton");
                                nbt.put("the_vault:gear_roll_type", "Unique");
                            });
                        });
            });
        });
        add(WoldsVaults.id("greed_crate_bonus_scavenger"), builder -> {
            builder.entry(entryBuilder -> {
                entryBuilder.pool(1, poolBuilder -> {
                    poolBuilder.item(1, ModItems.GREED_COIN.getRegistryName().toString(), 3, 5);
                });
            });
            addGenericGreedPools(builder);
        });
        add(WoldsVaults.id("greed_crate_bonus_zealot"), builder -> {
            builder.entry(entryBuilder -> {
                entryBuilder.pool(1, poolBuilder -> {
                    poolBuilder.item(1, ModItems.GREED_COIN.getRegistryName().toString(), 3, 5);
                });
            });
            addGenericGreedPools(builder);
        });
        add(WoldsVaults.id("greed_crate_bonus_unhinged_scavenger"), builder -> {
            builder.entry(entryBuilder -> {
                entryBuilder.pool(1, poolBuilder -> {
                    poolBuilder.item(1, ModItems.GREED_COIN.getRegistryName().toString(), 5, 7);
                });
            });
            addGenericGreedPools(builder);
        });
        add(WoldsVaults.id("greed_crate_bonus_survival"), builder -> {
            builder.entry(entryBuilder -> {
                entryBuilder.pool(1, poolBuilder -> {
                    poolBuilder.item(1, ModItems.GREED_COIN.getRegistryName().toString(), 3, 4);
                });
            });
            addGenericGreedPools(builder);
        });
        add(WoldsVaults.id("greed_crate_bonus_ballistic_bingo"), builder -> {
            builder.entry(entryBuilder -> {
                entryBuilder.pool(1, poolBuilder -> {
                    poolBuilder.item(1, ModItems.GREED_COIN.getRegistryName().toString(), 3, 4);
                });
            });
            addGenericGreedPools(builder);
        });
        add(WoldsVaults.id("greed_crate_bonus_bingo"), builder -> {
            builder.entry(entryBuilder -> {
                entryBuilder.pool(1, poolBuilder -> {
                    poolBuilder.item(1, ModItems.GREED_COIN.getRegistryName().toString(), 2, 3);
                });
            });
            addGenericGreedPools(builder);
        });
        add(WoldsVaults.id("greed_crate_bonus_elixir"), builder -> {
            builder.entry(entryBuilder -> {
                entryBuilder.pool(1, poolBuilder -> {
                    poolBuilder.item(1, ModItems.GREED_COIN.getRegistryName().toString(), 2, 2);
                });
            });
            addGenericGreedPools(builder);
        });
        add(WoldsVaults.id("greed_crate_bonus_enchanted_elixir"), builder -> {
            builder.entry(entryBuilder -> {
                entryBuilder.pool(1, poolBuilder -> {
                    poolBuilder.item(1, ModItems.GREED_COIN.getRegistryName().toString(), 2, 3);
                });
            });
            addGenericGreedPools(builder);
        });
        add(WoldsVaults.id("greed_crate_bonus_brutal_bosses"), builder -> {
            builder.entry(entryBuilder -> {
                entryBuilder.pool(1, poolBuilder -> {
                    poolBuilder.item(1, ModItems.GREED_COIN.getRegistryName().toString(), 2, 3);
                });
            });
            addGenericGreedPools(builder);
        });
        add(WoldsVaults.id("greed_crate_bonus_rune_boss"), builder -> {
            builder.entry(entryBuilder -> {
                entryBuilder.pool(1, poolBuilder -> {
                    poolBuilder.item(1, ModItems.GREED_COIN.getRegistryName().toString(), 3, 5);
                });
            });
            addGenericGreedPools(builder);
        });
        add(WoldsVaults.id("greed_crate_bonus_scavenger_bingo"), builder -> {
            builder.entry(entryBuilder -> {
                entryBuilder.pool(1, poolBuilder -> {
                    poolBuilder.item(1, ModItems.GREED_COIN.getRegistryName().toString(), 3, 4);
                });
            });
            addGenericGreedPools(builder);
        });
        add(WoldsVaults.id("greed_crate_bonus_alchemy"), builder -> {
            builder.entry(entryBuilder -> {
                entryBuilder.pool(1, poolBuilder -> {
                    poolBuilder.item(1, ModItems.GREED_COIN.getRegistryName().toString(), 3, 5);
                });
            });
            addGenericGreedPools(builder);
        });
        add(WoldsVaults.id("greed_crate_bonus_obelisk"), builder -> {
            builder.entry(entryBuilder -> {
                entryBuilder.pool(1, poolBuilder -> {
                    poolBuilder.item(1, ModItems.GREED_COIN.getRegistryName().toString(), 3, 4);
                });
            });
            addGenericGreedPools(builder);
        });
        add(WoldsVaults.id("greed_crate_bonus_chaos"), builder -> {
            builder.entry(entryBuilder -> {
                entryBuilder.pool(1, poolBuilder -> {
                    poolBuilder.item(1, ModItems.GREED_COIN.getRegistryName().toString(), 3, 5);
                });
            });
            addGenericGreedPools(builder);
        });
        add(WoldsVaults.id("greed_crate_bonus_monolith"), builder -> {
            builder.entry(entryBuilder -> {
                entryBuilder.pool(1, poolBuilder -> {
                    poolBuilder.item(1, Blocks.AIR.getRegistryName().toString(), 1, 1);
                });
            });
        });
        add(WoldsVaults.id("greed_crate_bonus_haunted_braziers"), builder -> {
            builder.entry(entryBuilder -> {
                entryBuilder.pool(1, poolBuilder -> {
                    poolBuilder.item(1, Blocks.AIR.getRegistryName().toString(), 1, 1);
                });
            });
        });
        add(WoldsVaults.id("greed_crate_bonus_vault_royale"), builder -> {
            builder.entry(entryBuilder -> {
                entryBuilder.pool(1, poolBuilder -> {
                    poolBuilder.item(1, Blocks.AIR.getRegistryName().toString(), 1, 1);
                });
            });
        });
        generateCompletionCrates("chaos_crate", IntRoll.ofUniform(2, 4), IntRoll.ofUniform(2, 3), IntRoll.ofUniform(3, 4), IntRoll.ofUniform(3, 4), IntRoll.ofConstant(1), IntRoll.ofUniform(1, 4), IntRoll.ofUniform(1, 3), IntRoll.ofUniform(1, 6), IntRoll.ofUniform(1, 8), IntRoll.ofUniform(0, 3), IntRoll.ofUniform(2, 4), 50, entryBuilder -> {
            entryBuilder.pool(1, poolBuilder -> {
                poolBuilder.item(6, xyz.iwolfking.woldsvaults.init.ModItems.CONCEALED_CHAOS.getRegistryName().toString(), 1, 1);
                poolBuilder.item(1, xyz.iwolfking.woldsvaults.init.ModItems.HEART_OF_CHAOS.getRegistryName().toString(), 1, 1);
                poolBuilder.item(6, xyz.iwolfking.woldsvaults.init.ModItems.SOUL_ICHOR.getRegistryName().toString(), 2, 4);
                poolBuilder.item(8, xyz.iwolfking.woldsvaults.init.ModItems.CATALYST_BOX.getRegistryName().toString(), 2, 4);
                poolBuilder.item(8, xyz.iwolfking.woldsvaults.init.ModItems.AUGMENT_BOX.getRegistryName().toString(), 1, 1);
                poolBuilder.item(6, xyz.iwolfking.woldsvaults.init.ModItems.INSCRIPTION_BOX.getRegistryName().toString(), 1, 2);
                poolBuilder.item(4, xyz.iwolfking.woldsvaults.init.ModItems.GEM_BOX.getRegistryName().toString(), 8, 8);
                poolBuilder.item(4, ModItems.EMPOWERED_CHAOTIC_FOCUS.getRegistryName().toString(), 1, 2);
            }).rolls(1, 1);
        });
        generateZealotCrates(50);


        //Merging into vanilla loot tables
        //Royale
        add(VaultMod.id("royale_loot_cards_merge"), builder -> {
            builder.entry(entry -> entry
                    .rolls(1, 1)
                    .pool(1, pool -> pool
                            .itemNbt(4, ModItems.BOOSTER_PACK, 1, 1, nbt -> nbt.put("id", "the_vault:deluxe_stat_pack"))));

            builder.entry(entry -> entry
                    .rolls(1, 1)
                    .pool(1, pool -> pool
                            .itemNbt(4,  ModItems.BOOSTER_PACK, 1, 1, nbt -> nbt.put("id", "the_vault:knack_pack"))
                            .itemNbt(2,  ModItems.BOOSTER_PACK, 1, 1, nbt -> nbt.put("id", "the_vault:mega_knack_pack"))));

            builder.entry(entry -> entry
                    .rolls(1, 1)
                    .pool(1, pool -> pool
                            .itemNbt(4,  ModItems.BOOSTER_PACK, 1, 1, nbt -> nbt.put("id", "the_vault:temporal_pack"))
                            .itemNbt(2,  ModItems.BOOSTER_PACK, 1, 1, nbt -> nbt.put("id", "the_vault:deluxe_temporal_pack"))
                            .itemNbt(2,  ModItems.BOOSTER_PACK, 1, 1, nbt -> nbt.put("id", "the_vault:mega_temporal_pack"))));

            builder.entry(entry -> entry
                    .rolls(1, 1)
                    .pool(1, pool -> pool
                            .itemNbt(4,  ModItems.BOOSTER_PACK, 1, 1, nbt -> nbt.put("id", "the_vault:deluxe_resource_pack"))));
        });

        add(VaultMod.id("royale_loot_fruit_merge"), builder -> {
            builder.entry(entry -> entry
                    .rolls(2, 5)
                    .pool(1, pool -> pool
                            .item(8, xyz.iwolfking.woldsvaults.init.ModItems.WISDOM_FRUIT, 1, 1)
                            .item(8, xyz.iwolfking.woldsvaults.init.ModItems.HASTY_POMEGRANATE, 1, 1)));
        });

        add(VaultMod.id("royale_loot_gear_merge"), builder -> {
            builder.entry(entry -> entry
                    .rolls(3, 5)
                    .pool(1, pool -> pool
                            .item(16, xyz.iwolfking.woldsvaults.init.ModItems.RANG, 1, 1)
                            .item(16, xyz.iwolfking.woldsvaults.init.ModItems.BATTLESTAFF, 1, 1)
                            .item(16, xyz.iwolfking.woldsvaults.init.ModItems.DAGGER_MAIN, 1, 1)
                            .item(16, xyz.iwolfking.woldsvaults.init.ModItems.SCEPTER, 1, 1)
                            .item(16, xyz.iwolfking.woldsvaults.init.ModItems.PLUSHIE, 1, 1)
                            .item(16, xyz.iwolfking.woldsvaults.init.ModItems.LOOT_SACK, 1, 1)
                            .item(16, xyz.iwolfking.woldsvaults.init.ModItems.TRIDENT, 1, 1)));
        });

        add(VaultMod.id("royale_loot_legendary_merge"), builder -> {
            builder.entry(entry -> entry
                    .rolls(1, 1)
                    .pool(1, pool -> pool
                            .itemNbt(100, xyz.iwolfking.woldsvaults.init.ModItems.RANG, 1, 1, nbt -> {
                                nbt.put(VaultMod.id("is_legendary").toString(), true);
                                nbt.put(VaultMod.id("gear_roll_type_pool").toString(), "gear_treasure");
                            })
                            .itemNbt(100, xyz.iwolfking.woldsvaults.init.ModItems.BATTLESTAFF, 1, 1, nbt -> {
                                nbt.put(VaultMod.id("is_legendary").toString(), true);
                                nbt.put(VaultMod.id("gear_roll_type_pool").toString(), "gear_treasure");
                            })
                            .itemNbt(100, xyz.iwolfking.woldsvaults.init.ModItems.DAGGER_MAIN, 1, 1, nbt -> {
                                nbt.put(VaultMod.id("is_legendary").toString(), true);
                                nbt.put(VaultMod.id("gear_roll_type_pool").toString(), "gear_treasure");
                            })
                            .itemNbt(100, xyz.iwolfking.woldsvaults.init.ModItems.SCEPTER, 1, 1, nbt -> {
                                nbt.put(VaultMod.id("is_legendary").toString(), true);
                                nbt.put(VaultMod.id("gear_roll_type_pool").toString(), "gear_treasure");
                            })
                            .itemNbt(100, xyz.iwolfking.woldsvaults.init.ModItems.PLUSHIE, 1, 1, nbt -> {
                                nbt.put(VaultMod.id("is_legendary").toString(), true);
                                nbt.put(VaultMod.id("gear_roll_type_pool").toString(), "gear_treasure");
                            })
                            .itemNbt(100, xyz.iwolfking.woldsvaults.init.ModItems.LOOT_SACK, 1, 1, nbt -> {
                                nbt.put(VaultMod.id("is_legendary").toString(), true);
                                nbt.put(VaultMod.id("gear_roll_type_pool").toString(), "gear_treasure");
                            })
                            .itemNbt(100, xyz.iwolfking.woldsvaults.init.ModItems.TRIDENT, 1, 1, nbt -> {
                                nbt.put(VaultMod.id("is_legendary").toString(), true);
                                nbt.put(VaultMod.id("gear_roll_type_pool").toString(), "gear_treasure");
                            })));
        });

        String scrappySnbt = "{\"the_vault:gear_roll_type\": \"Scrappy\", \"the_vault:fullfill_all_affix\": true}";

        add(VaultMod.id("royale_start_crate_merge"), builder -> {
            builder.entry(entry -> entry
                    .rolls(1, 1)
                    .pool(1, pool -> pool
                            .itemSnbt(100, "the_vault:dagger", 1, 1, scrappySnbt)
                            .itemSnbt(100, "the_vault:battlestaff", 1, 1, scrappySnbt)
                            .itemSnbt(100, "the_vault:scepter", 1, 1, scrappySnbt)
                            .itemSnbt(100, "the_vault:trident", 1, 1, scrappySnbt)));
        });

        //Replace vanilla loot tables
        add(VaultMod.id("fruitful"), builder -> {
            builder.entry(entry -> entry
                    .rolls(1, 1)
                    .pool(1, pool -> pool
                            .item(60, ModItems.SWEET_KIWI, 1, 1)
                            .item(20, ModItems.GRAPES, 1, 1)
                            .item(10, ModItems.BITTER_LEMON, 1, 1)
                            .item(5, ModItems.SOUR_ORANGE, 1, 1)
                            .item(5, xyz.iwolfking.woldsvaults.init.ModItems.WISDOM_FRUIT, 1, 1)));
        });

    }

    private void generateZealotCrates(int minBonusLevel) {
        Arrays.stream(standardLevels).forEach(level ->
                add(WoldsVaults.id("zealot_crate_" + level), builder ->
                        zealotCrate(builder, level, level >= minBonusLevel))
        );
    }

    private void zealotCrate(AbstractLootTableProvider.LootBuilder builder, int level, boolean includeBonusEntry) {
        builder.entry(entry -> entry
                .rolls(1, 1)
                .pool(1, pool -> pool.item(1, ModItems.ETERNAL_SOUL, 2, 4)));

        builder.entry(entry -> entry
                .rolls(1, 2)
                .pool(1, pool -> pool
                        .item(1, ModItems.RED_VAULT_ESSENCE, 2, 4)
                        .item(1, xyz.iwolfking.woldsvaults.init.ModItems.GREEN_VAULT_ESSENCE, 2, 4)
                        .item(1, xyz.iwolfking.woldsvaults.init.ModItems.YELLOW_VAULT_ESSENCE, 2, 4)
                        .item(1, xyz.iwolfking.woldsvaults.init.ModItems.BLUE_VAULT_ESSENCE, 2, 4)));

        builder.entry(entry -> entry
                .rolls(0, 2)
                .pool(1, pool -> pool.item(1, ModItems.JEWEL_POUCH, 1, 2)));

        builder.entry(entry -> entry
                .rolls(1, 1)
                .pool(1, pool -> pool.itemNbt(2, ModItems.VAULT_GOD_CHARM, 1, 1, nbt ->
                        nbt.put("the_vault:gear_roll_type_pool", "charms"))));

        builder.entry(entry -> entry
                .rolls(1, 1)
                .pool(1, pool -> pool
                        .item(1, ModItems.WANING_FOCUS, 1, 1)
                        .item(1, ModItems.WAXING_FOCUS, 1, 1)
                        .item(3, ModItems.CHAOTIC_FOCUS, 1, 3)));

        builder.entry(entry -> entry
                .rolls(1, 1)
                .pool(1, pool -> pool.item(1, ModItems.FUNDAMENTAL_FOCUS, 1, 1)));

        builder.entry(entry -> entry
                .rolls(2, 2)
                .pool(1, pool -> pool.item(1, ModBlocks.VAULT_GOLD, 7, 10)));

        builder.entry(entry -> entry
                .rolls(1, 1)
                .pool(1, pool -> pool
                        .item(1, ModItems.BITTER_LEMON, 1, 1)
                        .item(6, ModItems.SWEET_KIWI, 2, 4)
                        .item(4, ModItems.GRAPES, 1, 2)));

        builder.entry(entry -> entry
                .rolls(1, 1)
                .pool(1, pool -> pool.item(1, ModItems.CRYSTAL_SEAL_EMPTY, 1, 1)));

        builder.entry(entry -> entry
                .rolls(1, 1)
                .pool(1, this::addZealotBoosterPacks));

        if (includeBonusEntry) {
            builder.entry(entry -> {
                entry.rolls(0, 1);
                entry.pool(6, pool -> pool
                        .item(4, ModItems.SOUL_VORTEX, 1, 1)
                        .item(5, ModItems.TRINKET, 1, 1)
                        .item(7, xyz.iwolfking.woldsvaults.init.ModItems.CATALYST_BOX, 2, 2)
                        .item(4, xyz.iwolfking.woldsvaults.init.ModItems.OMEGA_BOX, 1, 1));
                entry.pool(8, pool -> pool
                        .item(18, ModItems.MANGO, 1, 1)
                        .item(12, ModItems.SOUR_ORANGE, 1, 1)
                        .item(12, xyz.iwolfking.woldsvaults.init.ModItems.WISDOM_FRUIT, 1, 2)
                        .item(12, xyz.iwolfking.woldsvaults.init.ModItems.HASTY_POMEGRANATE, 1, 2));
                entry.pool(8, pool -> pool
                        .item(6, ModItems.DUNGEON_CAPSTONE, 1, 1)
                        .item(1, ModItems.TREASURE_CAPSTONE, 1, 1)
                        .item(12, ModItems.EYE_OF_AVARICE, 1, 1));
                entry.pool(1, pool -> {
                    pool.item(8, ModItems.POG, 1, 1);
                    pool.itemNbt(8, ModItems.INSCRIPTION, 1, 1, nbt ->
                            nbt.put("pool", "the_vault:random"));
                });
            });
        }
    }

    private void addZealotBoosterPacks(AbstractLootTableProvider.PoolBuilder pool) {
        addBoosterPack(pool, 36, "the_vault:stat_pack");
        addBoosterPack(pool, 4, "the_vault:arcane_pack");
        addBoosterPack(pool, 1, "the_vault:mega_arcane_pack");
        addBoosterPack(pool, 2, "the_vault:mega_stat_pack");
        addBoosterPack(pool, 18, "the_vault:mix_pack");
        addBoosterPack(pool, 2, "the_vault:mega_mix_pack");
        addBoosterPack(pool, 10, "the_vault:resource_pack");
        addBoosterPack(pool, 16, "the_vault:evolution_pack");
        addBoosterPack(pool, 2, "the_vault:mega_evolution_pack");
        addBoosterPack(pool, 64, "the_vault:hellish_pack");
        addBoosterPack(pool, 64, "the_vault:grove_pack");
        addBoosterPack(pool, 64, "the_vault:library_pack");
        addBoosterPack(pool, 64, "the_vault:museum_pack");
    }

    private void addBoosterPack(AbstractLootTableProvider.PoolBuilder pool, int weight, String packId) {
        pool.itemNbt(weight, ModItems.BOOSTER_PACK, 1, 1, nbt -> nbt.put("id", packId));
    }

    private void generateCompletionCrates(String name, IntRoll eternalSoulRange, IntRoll gemstoneRolls, IntRoll gearPiecesRolls, IntRoll vaultCurrencyRolls, IntRoll sealCount, IntRoll focusRolls, IntRoll fundamentalRolls, IntRoll fruitRolls, IntRoll packRolls, IntRoll rareRolls, IntRoll arcaneEssenceRolls, int additionalEntriesLevel, @Nullable Consumer<EntryBuilder> additionalEntriesBuilder) {
        Arrays.stream(standardLevels).forEach(value -> {
            add(WoldsVaults.id(name + "_" + value), builder -> {
                if(value < 20) {
                    completionCrate(builder, value, eternalSoulRange, gemstoneRolls, gearPiecesRolls, ModBlocks.VAULT_BRONZE, IntRoll.ofUniform(3, 4), IntRoll.ofConstant(1), IntRoll.ofUniform(1, 4), IntRoll.ofUniform(1, 3), IntRoll.ofUniform(1, 6), IntRoll.ofUniform(1, 8), IntRoll.ofUniform(0, 3), IntRoll.ofUniform(2, 4), null);
                }
                else if(value < additionalEntriesLevel) {
                    completionCrate(builder, value, eternalSoulRange, gemstoneRolls, gearPiecesRolls, ModBlocks.VAULT_GOLD, vaultCurrencyRolls, sealCount, focusRolls, fundamentalRolls, fruitRolls, packRolls, rareRolls, arcaneEssenceRolls, null);
                }
                else {
                    completionCrate(builder, value, eternalSoulRange, gemstoneRolls, gearPiecesRolls, ModBlocks.VAULT_GOLD, vaultCurrencyRolls, sealCount, focusRolls, fundamentalRolls, fruitRolls, packRolls, rareRolls, arcaneEssenceRolls, additionalEntriesBuilder);
                }
            });
        });
    }

    private void completionCrate(AbstractLootTableProvider.LootBuilder builder, int level, IntRoll eternalSoulRange, IntRoll gemstoneRolls, IntRoll gearPiecesRolls, Item vaultCurrencyItem, IntRoll vaultCurrencyRolls, IntRoll sealCount, IntRoll focusRolls, IntRoll fundamentalRolls, IntRoll fruitRolls, IntRoll packRolls, IntRoll rareRolls, IntRoll arcaneEssenceRolls, @Nullable Consumer<EntryBuilder> additionalEntriesBuilder) {
        builder.entry(entryBuilder -> {
            entryBuilder.pool(1, poolBuilder -> {
                poolBuilder.item(1, ModItems.ETERNAL_SOUL.getRegistryName().toString(), eternalSoulRange.getMin(), eternalSoulRange.getMax());
            });
        });
        builder.entry(entryBuilder -> {
            entryBuilder.pool(1, poolBuilder -> {
                poolBuilder.item(1, ModItems.GEMSTONE.getRegistryName().toString(), 1, 1);
            }).rolls(gemstoneRolls.getMin(), gemstoneRolls.getMax());
        });
        builder.entry(entryBuilder -> {
            entryBuilder.pool(1, poolBuilder -> {
                gearItems.forEach(vaultGearItem -> {
                    gearPiece(poolBuilder, 10, vaultGearItem, "gear_completion");
                });
            }).rolls(gearPiecesRolls.getMin(), gearPiecesRolls.getMax());
        });
        builder.entry(entryBuilder -> {
            entryBuilder.pool(1, poolBuilder -> {
                poolBuilder.item(1, vaultCurrencyItem.getRegistryName().toString(), 3, 5);
            }).rolls(vaultCurrencyRolls.getMin(), vaultCurrencyRolls.getMax());
        });

        if(level >= 20) {
            builder.entry(entryBuilder -> {
                entryBuilder.pool(1, poolBuilder -> {
                    poolBuilder.item(1, ModItems.CRYSTAL_SEAL_EMPTY.getRegistryName().toString(), sealCount.getMin(), sealCount.getMax());
                });
            });
            completionCrateFoci(builder, focusRolls, fundamentalRolls);
            completionCrateFruit(builder, fruitRolls);
        }
        if(level >= 50) {
            completionCrateBoosterPacks(builder, packRolls);
            completionCrateRares(builder, rareRolls);
        }
        if(level >= 100) {
            builder.entry(entryBuilder -> {
                entryBuilder.pool(1, poolBuilder -> {
                    poolBuilder.item(1, xyz.iwolfking.woldsvaults.init.ModItems.ARCANE_ESSENCE.getRegistryName().toString(), arcaneEssenceRolls.getMin(), arcaneEssenceRolls.getMax());
                });
            });
        }

        if(additionalEntriesBuilder != null) {
            builder.entry(additionalEntriesBuilder);
        }

    }

    private void completionCrateFoci(AbstractLootTableProvider.LootBuilder builder, IntRoll focusRolls, IntRoll fundamentalRolls) {
        builder.entry(entryBuilder -> {
            entryBuilder.pool(1, poolBuilder -> {
                poolBuilder.item(1, ModItems.WANING_FOCUS.getRegistryName().toString(), 1, 1);
                poolBuilder.item(1, ModItems.WAXING_FOCUS.getRegistryName().toString(), 1, 1);
                poolBuilder.item(1, ModItems.CHAOTIC_FOCUS.getRegistryName().toString(), 1, 1);
            }).rolls(focusRolls.getMin(), focusRolls.getMax());
        });
        builder.entry(entryBuilder -> {
            entryBuilder.pool(1, poolBuilder -> {
                poolBuilder.item(1, ModItems.FUNDAMENTAL_FOCUS.getRegistryName().toString(), 1, 1);
            }).rolls(fundamentalRolls.getMin(), fundamentalRolls.getMax());
        });
    }

    private void completionCrateFruit(AbstractLootTableProvider.LootBuilder builder, IntRoll fruitRolls) {
        builder.entry(entryBuilder -> {
            entryBuilder.pool(1, poolBuilder -> {
                poolBuilder.item(1, ModItems.BITTER_LEMON.getRegistryName().toString(), 1, 1);
                poolBuilder.item(6, ModItems.SWEET_KIWI.getRegistryName().toString(), 2, 4);
                poolBuilder.item(4, ModItems.GRAPES.getRegistryName().toString(), 1, 2);
            }).rolls(fruitRolls.getMin(), fruitRolls.getMax());
        });
    }

    private void completionCrateBoosterPacks(AbstractLootTableProvider.LootBuilder builder, IntRoll packRolls) {
        builder.entry(entryBuilder -> {
            entryBuilder.pool(1, poolBuilder -> {
                boosterPack(poolBuilder, 36, VaultMod.id("stat_pack"));
                boosterPack(poolBuilder, 4, VaultMod.id("arcane_pack"));
                boosterPack(poolBuilder, 1, VaultMod.id("mega_arcane_pack"));
                boosterPack(poolBuilder, 2, VaultMod.id("mega_stat_pack"));
                boosterPack(poolBuilder, 18, VaultMod.id("mix_pack"));
                boosterPack(poolBuilder, 2, VaultMod.id("mega_mix_pack"));
                boosterPack(poolBuilder, 10, VaultMod.id("resource_pack"));
                boosterPack(poolBuilder, 16, VaultMod.id("evolution_pack"));
                boosterPack(poolBuilder, 2, VaultMod.id("mega_evolution_pack"));
            }).rolls(packRolls.getMin(), packRolls.getMax());
        });
    }

    private void completionCrateRares(AbstractLootTableProvider.LootBuilder builder, IntRoll rareRolls) {
        builder.entry(entryBuilder -> {
            entryBuilder.pool(6, poolBuilder -> {
                poolBuilder.item(4, ModItems.SOUL_VORTEX.getRegistryName().toString(), 1, 1);
                poolBuilder.item(5, ModItems.TRINKET.getRegistryName().toString(), 1, 1);
                poolBuilder.item(5, xyz.iwolfking.woldsvaults.init.ModItems.CATALYST_BOX.getRegistryName().toString(), 2, 2);
            }).pool(8, poolBuilder -> {
                poolBuilder.item(18, ModItems.MANGO.getRegistryName().toString(), 1, 1);
                poolBuilder.item(12, ModItems.SOUR_ORANGE.getRegistryName().toString(), 1, 1);
                poolBuilder.item(5, xyz.iwolfking.woldsvaults.init.ModItems.WISDOM_FRUIT.getRegistryName().toString(), 1, 2);
                poolBuilder.item(12, xyz.iwolfking.woldsvaults.init.ModItems.HASTY_POMEGRANATE.getRegistryName().toString(), 1, 2);
            }).pool(8, poolBuilder -> {
                poolBuilder.item(6, ModItems.DUNGEON_CAPSTONE.getRegistryName().toString(), 1, 1);
                poolBuilder.item(1, ModItems.TREASURE_CAPSTONE.getRegistryName().toString(), 1, 1);
                poolBuilder.item(12, ModItems.EYE_OF_AVARICE.getRegistryName().toString(), 1, 1);
            }).pool(8, poolBuilder -> {
                poolBuilder.item(8, ModItems.POG.getRegistryName().toString(), 1, 1);
                inscription(poolBuilder, 8, VaultMod.id("random"));
            }).rolls(rareRolls.getMin(), rareRolls.getMax());
        });
    }

    private void addGenericGreedPools(AbstractLootTableProvider.LootBuilder builder) {
        builder.entry(entryBuilder -> {
            entryBuilder.pool(1, poolBuilder -> {
                poolBuilder.item(1, ModItems.CRYONIC_FOCUS.getRegistryName().toString(), 1, 1);
                poolBuilder.item(1, ModItems.PYRETIC_FOCUS.getRegistryName().toString(), 1, 1);
                poolBuilder.item(1, ModItems.OPPORTUNISTIC_FOCUS.getRegistryName().toString(), 1, 1);
                poolBuilder.item(1, ModItems.EMPOWERED_CHAOTIC_FOCUS.getRegistryName().toString(), 1, 1);
                poolBuilder.item(2, ModItems.VORPAL_FOCUS.getRegistryName().toString(), 2, 2);
                poolBuilder.item(2, ModItems.WANING_FOCUS.getRegistryName().toString(), 2, 2);
                poolBuilder.item(2, ModItems.WAXING_FOCUS.getRegistryName().toString(), 2, 2);
                poolBuilder.item(1, xyz.iwolfking.woldsvaults.init.ModItems.ECCENTRIC_FOCUS.getRegistryName().toString(), 2, 2);
            }).rolls(3, 3);
        });
        builder.entry(entryBuilder -> {
            entryBuilder.pool(1, poolBuilder -> {
                poolBuilder.item(3, ModBlocks.VAULT_GOLD.getRegistryName().toString(), 4, 9);
                poolBuilder.item(1, ModBlocks.VAULT_PLATINUM.getRegistryName().toString(), 3, 5);
            }).rolls(3, 3);
        });
        builder.entry(entryBuilder -> {
            entryBuilder.pool(1, poolBuilder -> {
                poolBuilder.item(1, Blocks.AIR.getRegistryName().toString(), 1, 1);
                vaultMap(poolBuilder, 1, "gear_completion", -1);
            }).rolls(1, 1);
        });
        builder.entry(entryBuilder -> {
            entryBuilder.pool(1, poolBuilder -> {
                poolBuilder.item(16, ModItems.SOUL_VORTEX.getRegistryName().toString(), 1, 1);
                poolBuilder.item(16, ModItems.SPICY_HEARTY_BURGER.getRegistryName().toString(), 1, 4);
                poolBuilder.item(2, ModItems.COMPANION_EGG.getRegistryName().toString(), 1, 1);
                poolBuilder.item(16, ModItems.POG.getRegistryName().toString(), 3, 3);
                poolBuilder.item(16, ModItems.SOUR_ORANGE.getRegistryName().toString(), 3, 3);
                poolBuilder.item(1, ModItems.MYSTIC_PEAR.getRegistryName().toString(), 1, 1);
                poolBuilder.item(12, ModItems.UNIDENTIFIED_TREASURE_KEY.getRegistryName().toString(), 2, 2);
                poolBuilder.item(16, ModItems.BITTER_LEMON.getRegistryName().toString(), 6, 6);
                poolBuilder.item(10, ModItems.CARD_JUICE.getRegistryName().toString(), 32, 32);
                poolBuilder.item(12, ModItems.RECHARGE_CORE.getRegistryName().toString(), 1, 1);
                poolBuilder.item(10, ModItems.JEWEL_POUCH.getRegistryName().toString(), 16, 16);
                poolBuilder.item(8, xyz.iwolfking.woldsvaults.init.ModItems.OMEGA_BOX.getRegistryName().toString(), 1, 4);
                poolBuilder.item(8, xyz.iwolfking.woldsvaults.init.ModItems.INSCRIPTION_BOX.getRegistryName().toString(), 1, 4);
                poolBuilder.item(8, xyz.iwolfking.woldsvaults.init.ModItems.CATALYST_BOX.getRegistryName().toString(), 2, 4);
                poolBuilder.item(12, xyz.iwolfking.woldsvaults.init.ModItems.ALTAR_DECATALYZER.getRegistryName().toString(), 8, 8);
                poolBuilder.item(14, xyz.iwolfking.woldsvaults.init.ModItems.SOUL_ICHOR.getRegistryName().toString(), 8, 8);
                poolBuilder.item(2, xyz.iwolfking.woldsvaults.init.ModItems.UBER_CHAOS_CATALYST.getRegistryName().toString(), 1, 1);
                poolBuilder.item(1, xyz.iwolfking.woldsvaults.init.ModItems.ALL_SEEING_EYE_CAPSTONE.getRegistryName().toString(), 1, 1);
                poolBuilder.item(10, xyz.iwolfking.woldsvaults.init.ModItems.AUGMENT_BOX.getRegistryName().toString(), 1, 4);
                poolBuilder.item(12, xyz.iwolfking.woldsvaults.init.ModItems.COMPANION_REROLLER.getRegistryName().toString(), 1, 1);
                poolBuilder.item(12, xyz.iwolfking.woldsvaults.init.ModItems.GEM_BOX.getRegistryName().toString(), 32, 32);
                poolBuilder.item(8, xyz.iwolfking.woldsvaults.init.ModItems.REPAIR_AUGMENTER.getRegistryName().toString(), 1, 1);
                poolBuilder.item(4, xyz.iwolfking.woldsvaults.init.ModItems.CONCEALED_CHAOS.getRegistryName().toString(), 1, 1);
                poolBuilder.item(4, xyz.iwolfking.woldsvaults.init.ModItems.VAULT_DECO_SCROLL.getRegistryName().toString(), 1, 1);
                poolBuilder.item(10, xyz.iwolfking.woldsvaults.init.ModItems.HASTY_POMEGRANATE.getRegistryName().toString(), 3, 3);
                deckCore(poolBuilder, 6, "@completion_crate");
                deckCore(poolBuilder, 3, "@completion_crate", "greater");
            }).rolls(1, 1);
        });
    }

    private void gearPiece(AbstractLootTableProvider.PoolBuilder poolBuilder, int weight, Item gearPiece, String gearRollTypePool) {
        poolBuilder.itemNbt(weight, gearPiece.getRegistryName().toString(), 1, 1, nbt -> {
            nbt.put("the_vault:gear_roll_type_pool", gearRollTypePool);
        });
    }

    private void vaultMap(AbstractLootTableProvider.PoolBuilder poolBuilder, int weight, String gearRollTypePool, int tier) {
        poolBuilder.itemNbt(weight, xyz.iwolfking.woldsvaults.init.ModItems.MAP.getRegistryName().toString(), 1, 1, nbt -> {
            nbt.put("the_vault:gear_roll_type_pool", gearRollTypePool);
            nbt.put("the_vault:map_tier", tier);
        });
    }

    private void boosterPack(AbstractLootTableProvider.PoolBuilder poolBuilder, int weight, ResourceLocation packType) {
        poolBuilder.itemNbt(weight, ModItems.BOOSTER_PACK.getRegistryName().toString(), 1, 1, nbt -> {
            nbt.put("id", packType.toString());
        });
    }

    private void inscription(AbstractLootTableProvider.PoolBuilder poolBuilder, int weight, ResourceLocation pool) {
        poolBuilder.itemNbt(weight, ModItems.INSCRIPTION.getRegistryName().toString(), 1, 1, nbt -> {
            nbt.put("pool", pool.toString());
        });
    }

    private void deckCore(AbstractLootTableProvider.PoolBuilder poolBuilder, int weight, String pool, String modifierRoll) {
        poolBuilder.itemNbt(weight, ModItems.DECK_SOCKET.getRegistryName().toString(), 1, 1, nbt -> {
            nbt.put("Modifier", pool.toString());
            nbt.put("ModifierRoll", modifierRoll);
        });
    }

    private void deckCore(AbstractLootTableProvider.PoolBuilder poolBuilder, int weight, String pool) {
        poolBuilder.itemNbt(weight, ModItems.DECK_SOCKET.getRegistryName().toString(), 1, 1, nbt -> {
            nbt.put("Modifier", pool.toString());
        });
    }

    private void infusedCatalyst(AbstractLootTableProvider.PoolBuilder poolBuilder, int weight, String pool) {
        poolBuilder.itemNbt(weight, ModItems.VAULT_CATALYST_INFUSED.getRegistryName().toString(), 1, 1, nbt -> {
            nbt.put("pool", pool.toString());
        });
    }

    private void generateTreasureChest(
            ResourceLocation id,
            ResourceLocation inscriptionPool,
            ResourceLocation standardCatalystPool,
            ResourceLocation bonusCatalystPool,
            @Nullable ResourceLocation crystalPool,
            int modBoxMaxCount,
            @Nullable Consumer<AbstractLootTableProvider.PoolBuilder> commonExtra,
            @Nullable Consumer<AbstractLootTableProvider.PoolBuilder> rareExtra,
            @Nullable Consumer<AbstractLootTableProvider.PoolBuilder> omegaExtra
    ) {
        add(id, builder ->
                treasureChestEntry(
                        builder,
                        9,
                        pool -> {
                            pool
                                    .item(4, ModItems.MOD_BOX, 1, modBoxMaxCount)
                                    .itemSnbt(4, ModItems.VAULT_CATALYST_INFUSED, 1, 1, "{\"pool\":\"" + standardCatalystPool + "\"}")
                                    .item(2, ModItems.SOUR_ORANGE, 1, 1)
                                    .item(2, ModItems.PYLON_CAPSTONE, 1, 1)
                                    .item(2, ModItems.VENDOOR_CAPSTONE, 1, 1)
                                    .item(2, ModItems.CRYSTAL_SEAL_CHAOS, 1, 1)
                                    .item(4, ModItems.CRYSTAL_SEAL_CAKE, 1, 1);
                            if (commonExtra != null) {
                                commonExtra.accept(pool);
                            }
                        },
                        pool -> {
                            pool
                                    .itemSnbt(4, ModItems.VAULT_CATALYST_INFUSED, 1, 1, "{\"pool\":\"" + bonusCatalystPool + "\"}")
                                    .item(3, ModItems.RESILIENT_FOCUS, 1, 1)
                                    .item(2, ModItems.RECHARGE_CORE, 1, 1)
                                    .item(1, ModItems.CRYSTAL_SEAL_RAID_INFINITE, 1, 1)
                                    .item(4, ModItems.PYRETIC_FOCUS, 1, 1)
                                    .item(4, ModItems.EMPOWERED_CHAOTIC_FOCUS, 1, 1)
                                    .item(4, ModItems.UNIQUE_SHARD, 1, 1)
                                    .item(4, ModItems.DUNGEON_CAPSTONE, 1, 1)
                                    .item(4, ModItems.TRINKET, 1, 1);
                            if (rareExtra != null) {
                                rareExtra.accept(pool);
                            }
                        },
                        pool -> {
                            pool
                                    .item(4, ModItems.TEMPORAL_SHARD, 1, 1)
                                    .item(4, ModItems.OPPORTUNISTIC_FOCUS, 1, 1)
                                    .itemNbt(4, ModItems.SIGIL, 1, 1, nbt -> nbt.put("SigilPool", "treasure"))
                                    .item(5, ModItems.TREASURE_CHEST_SCROLL, 1, 1)
                                    .item(1, xyz.iwolfking.woldsvaults.init.ModItems.WOLD_STAR_CHUNK, 1, 1)
                                    .item(4, ModItems.MYSTIC_PEAR, 1, 1)
                                    .item(5, xyz.iwolfking.woldsvaults.init.ModItems.INSCRIPTION_BOX, 1, 1)
                                    .item(5, xyz.iwolfking.woldsvaults.init.ModItems.OMEGA_BOX, 1, 1)
                                    .itemNbt(2, ModItems.INSCRIPTION, 1, 1, nbt -> nbt.put("pool", inscriptionPool.toString()))
                                    .item(4, ModItems.KNOWLEDGE_STAR, 1, 1)
                                    .item(2, ModItems.VORPAL_FOCUS, 1, 1)
                                    .itemNbt(4, ModItems.DECK_SOCKET, 1, 1, nbt -> nbt.put("Modifier", "@treasure_sand"));
                            if (crystalPool != null) {
                                pool.reference(4, crystalPool.toString());
                            }
                            if (omegaExtra != null) {
                                omegaExtra.accept(pool);
                            }
                        }
                )
        );

        ResourceLocation mapId = ResourceLocation.fromNamespaceAndPath(id.getNamespace(), id.getPath().replace("_lvl50", "") + "_map");
        add(mapId, builder ->
                mapTreasureChestEntry(
                        builder,
                        9,
                        inscriptionPool,
                        standardCatalystPool,
                        bonusCatalystPool,
                        modBoxMaxCount,
                        commonExtra,
                        rareExtra,
                        omegaExtra
                )
        );
    }

    protected void treasureChestEntry(
            AbstractLootTableProvider.LootBuilder builder,
            int rolls,
            Consumer<AbstractLootTableProvider.PoolBuilder> common,
            Consumer<AbstractLootTableProvider.PoolBuilder> rare,
            Consumer<AbstractLootTableProvider.PoolBuilder> omega
    ) {
        treasureChestEntry(builder, rolls, rolls, common, rare, omega);
    }

    protected void treasureChestEntry(
            AbstractLootTableProvider.LootBuilder builder,
            int minRolls,
            int maxRolls,
            Consumer<AbstractLootTableProvider.PoolBuilder> common,
            Consumer<AbstractLootTableProvider.PoolBuilder> rare,
            Consumer<AbstractLootTableProvider.PoolBuilder> omega
    ) {
        builder.entry(entry -> {
            entry.rolls(minRolls, maxRolls);
            entry.pool(60, common);
            entry.pool(30, rare);
            entry.pool(10, omega);
        });
    }

    private void mapTreasureChestEntry(
            AbstractLootTableProvider.LootBuilder builder,
            int rolls,
            ResourceLocation inscriptionPool,
            ResourceLocation standardCatalystPool,
            ResourceLocation bonusCatalystPool,
            int modBoxMaxCount,
            @Nullable Consumer<AbstractLootTableProvider.PoolBuilder> commonExtra,
            @Nullable Consumer<AbstractLootTableProvider.PoolBuilder> rareExtra,
            @Nullable Consumer<AbstractLootTableProvider.PoolBuilder> omegaExtra
    ) {
        builder.entry(entry -> {
            entry.rolls(rolls, rolls);
            entry.pool(60, pool -> {
                pool
                        .item(4, ModItems.MOD_BOX, 1, modBoxMaxCount)
                        .itemSnbt(4, ModItems.VAULT_CATALYST_INFUSED, 1, 1, "{\"pool\":\"" + standardCatalystPool + "\"}")
                        .item(4, ModItems.SOUR_ORANGE, 1, 1)
                        .item(2, ModItems.PYLON_CAPSTONE, 1, 1)
                        .item(2, ModItems.VENDOOR_CAPSTONE, 1, 1)
                        .item(4, ModItems.CRYSTAL_SEAL_CHAOS, 1, 1);
                if (commonExtra != null) {
                    commonExtra.accept(pool);
                }
            });
            entry.pool(30, pool -> {
                pool
                        .itemSnbt(4, ModItems.VAULT_CATALYST_INFUSED, 1, 1, "{\"pool\":\"" + bonusCatalystPool + "\"}")
                        .item(4, ModItems.RESILIENT_FOCUS, 1, 1)
                        .item(4, ModItems.RECHARGE_CORE, 1, 1)
                        .item(4, ModItems.CRYSTAL_SEAL_RAID_INFINITE, 1, 1)
                        .item(4, ModItems.PYRETIC_FOCUS, 1, 1)
                        .item(4, ModItems.EMPOWERED_CHAOTIC_FOCUS, 1, 1)
                        .item(4, ModItems.UNIQUE_SHARD, 1, 1)
                        .item(4, ModItems.DUNGEON_CAPSTONE, 1, 1)
                        .item(2, ModItems.TRINKET, 1, 1);
                if (rareExtra != null) {
                    rareExtra.accept(pool);
                }
            });
            entry.pool(10, pool -> {
                pool
                        .item(2, ModItems.TEMPORAL_SHARD, 1, 1)
                        .item(2, ModItems.OPPORTUNISTIC_FOCUS, 1, 1)
                        .itemNbt(4, ModItems.SIGIL, 1, 1, nbt -> nbt.put("SigilPool", "treasure"))
                        .item(4, ModItems.TREASURE_CHEST_SCROLL, 1, 1)
                        .item(4, xyz.iwolfking.woldsvaults.init.ModItems.WOLD_STAR_CHUNK, 1, 1)
                        .item(4, ModItems.MYSTIC_PEAR, 1, 1)
                        .item(4, xyz.iwolfking.woldsvaults.init.ModItems.INSCRIPTION_BOX, 1, 1)
                        .item(4, xyz.iwolfking.woldsvaults.init.ModItems.OMEGA_BOX, 1, 1)
                        .itemNbt(5, ModItems.INSCRIPTION, 1, 1, nbt -> nbt.put("pool", inscriptionPool.toString()))
                        .item(4, ModItems.KNOWLEDGE_STAR, 1, 1)
                        .itemNbt(4, ModItems.DECK_SOCKET, 1, 1, nbt -> nbt.put("Modifier", "@treasure_sand"))
                        .itemNbt(2, ModItems.DECK_SOCKET, 1, 1, nbt -> {
                            nbt.put("Modifier", "@treasure_sand");
                            nbt.put("ModifierRoll", "greater");
                        })
                        .itemNbt(1, xyz.iwolfking.woldsvaults.init.ModItems.MAP, 1, 1, nbt -> {
                            nbt.put("the_vault:gear_roll_type_pool", "gear_treasure_map");
                            nbt.put("the_vault:map_tier", -1);
                        });
                if (omegaExtra != null) {
                    omegaExtra.accept(pool);
                }
            });
        });
    }

    protected void addLeveledChestTable(
            ResourceLocation id,
            int level,
            int minRolls,
            int maxRolls,
            LeveledPoolConfigurer common,
            LeveledPoolConfigurer rare,
            LeveledPoolConfigurer epic,
            LeveledPoolConfigurer omega
    ) {
        add(id, builder -> builder.entry(entry -> {
            entry.rolls(minRolls, maxRolls);
            entry.pool(70, pool -> common.configure(pool, level));
            entry.pool(20, pool -> rare.configure(pool, level));
            entry.pool(8, pool -> epic.configure(pool, level));
            entry.pool(2, pool -> omega.configure(pool, level));
        }));
    }

    protected void generateLeveledChest(
            ResourceLocation baseId,
            int[] levels,
            int minRolls,
            int maxRolls,
            LeveledPoolConfigurer common,
            LeveledPoolConfigurer rare,
            LeveledPoolConfigurer epic,
            LeveledPoolConfigurer omega,
            boolean appendLvl
    ) {
        for (int level : levels) {
            if(appendLvl) {
                ResourceLocation levelId = ResourceLocation.fromNamespaceAndPath(
                        baseId.getNamespace(),
                        baseId.getPath() + "_lvl" + level
                );
                addLeveledChestTable(levelId, level, minRolls, maxRolls, common, rare, epic, omega);
            }
            else {
                addLeveledChestTable(baseId, level, minRolls, maxRolls, common, rare, epic, omega);
            }

        }
    }




}
