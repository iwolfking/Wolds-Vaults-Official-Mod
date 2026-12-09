package xyz.iwolfking.woldsvaults.api.data.loot;

import iskallia.vault.VaultMod;
import iskallia.vault.init.ModBlocks;
import net.minecraft.world.item.Items;
import xyz.iwolfking.vhapi.api.datagen.gen.AbstractLootTableProvider;
import xyz.iwolfking.woldsvaults.api.lib.LeveledPoolConfigurer;
import xyz.iwolfking.woldsvaults.init.ModItems;

public class ChestLoot {
    public static class Ornate {
        public static LeveledPoolConfigurer common = (pool, level) -> {
            int minCarbon = level == 20 ? 2 : 3;
            int maxCarbon = level == 0 ? 6 : 5;
            pool
                    .item(12, ModBlocks.ORNATE_CHAIN.asItem(), 1, 1)
                    .item(12, iskallia.vault.init.ModItems.ORNATE_INGOT, 1, 2)
                    .item(8, iskallia.vault.init.ModItems.VELVET, 1, 1)
                    .item(16, ModBlocks.SOOT.asItem(), 1, 2)
                    .item(6, iskallia.vault.init.ModItems.CARBON_NUGGET, minCarbon, maxCarbon);
        };

        public static LeveledPoolConfigurer rare = (pool, level) -> {
            int wildWeight = level >= 30 ? 10 : 12;
            int minCarbon = level == 0 ? 4 : 3;
            pool
                    .item(wildWeight, iskallia.vault.init.ModItems.WILD_FOCUS, 1, 1)
                    .item(8, iskallia.vault.init.ModItems.CARBON_NUGGET, minCarbon, 6)
                    .item(1, iskallia.vault.init.ModItems.CARBON, 1, 1);
            if(level >= 65) {
                pool.item(2, iskallia.vault.init.ModItems.VAULT_SCRAP, 1, 2);
            }
         };

        public static LeveledPoolConfigurer epic = (pool, level) -> {
            pool.item(10, iskallia.vault.init.ModItems.AMPLIFYING_FOCUS, 1, 1);
            if (level >= 20) {
                pool.item(6, iskallia.vault.init.ModItems.NULLIFYING_FOCUS, 1, 1);
            }
            if (level >= 30) {
                pool.item(8, iskallia.vault.init.ModItems.CHAOTIC_FOCUS, 1, 1);
            }
            if(level >= 65) {
                pool.item(1, ModItems.SUPPLY_BOX, 1, 1);
            }
        };

        public static LeveledPoolConfigurer omega = (pool, level) -> {
            if(level == 0) {
                pool.item(88, iskallia.vault.init.ModItems.NULLIFYING_FOCUS, 1, 1);
            }

            pool.item(12, iskallia.vault.init.ModItems.ORNATE_CHEST_SCROLL, 1, 1);
            addOrnateGear(pool, level, 8, 20, 8);

            if(level >= 30) {
                pool.item(9, iskallia.vault.init.ModItems.FUNDAMENTAL_FOCUS, 1, 1);
            }

            if(level >= 65) {
                pool.item(12, iskallia.vault.init.ModItems.WANING_FOCUS, 1, 1);
                pool.item(12, iskallia.vault.init.ModItems.WAXING_FOCUS, 1, 1);
                pool.item(1, iskallia.vault.init.ModItems.VAULT_NECKLACE, 1, 1);
            }
        };

        public static LeveledPoolConfigurer mapCommon = (pool, level) -> {
            pool
                    .item(2, ModItems.SUPPLY_BOX, 1, 1)
                    .item(1, iskallia.vault.init.ModItems.VAULT_ALLOY, 1, 1)
                    .item(12, ModBlocks.ORNATE_CHAIN.asItem(), 1, 1)
                    .item(12, iskallia.vault.init.ModItems.ORNATE_INGOT, 1, 2)
                    .item(8, iskallia.vault.init.ModItems.VELVET, 1, 1)
                    .item(16, ModBlocks.SOOT.asItem(), 1, 2)
                    .item(6, iskallia.vault.init.ModItems.CARBON_NUGGET, 3, 5);
        };

        public static LeveledPoolConfigurer mapRare = (pool, level) -> pool
                .item(10, iskallia.vault.init.ModItems.WILD_FOCUS, 1, 1)
                .item(8, iskallia.vault.init.ModItems.CARBON_NUGGET, 3, 6)
                .item(2, iskallia.vault.init.ModItems.CARBON, 1, 1)
                .item(2, iskallia.vault.init.ModItems.VAULT_SCRAP, 1, 1);

        public static LeveledPoolConfigurer mapEpic = epic;

        public static LeveledPoolConfigurer mapOmega = (pool, level) -> {
            pool
                    .item(36, iskallia.vault.init.ModItems.WANING_FOCUS, 1, 1)
                    .item(36, iskallia.vault.init.ModItems.WAXING_FOCUS, 1, 1)
                    .item(18, iskallia.vault.init.ModItems.FUNDAMENTAL_FOCUS, 1, 1)
                    .item(4, iskallia.vault.init.ModItems.OPPORTUNISTIC_FOCUS, 1, 1)
                    .item(20, iskallia.vault.init.ModItems.ORNATE_CHEST_SCROLL, 1, 1);
            addOrnateMapGear(pool, level, 44, 40, 56, 36);
            pool.item(8, iskallia.vault.init.ModItems.VAULT_NECKLACE, 1, 1);
        };

        public static LeveledPoolConfigurer strongboxCommon = (pool, level) ->
                addOrnateGear(pool, level, 16, 16, 16, 16, "strong_common");

        public static LeveledPoolConfigurer strongboxRare = (pool, level) ->
                addOrnateGear(pool, level, 16, 16, 16, 16, "strong_rare");

        public static LeveledPoolConfigurer strongboxEpic = (pool, level) ->
                addOrnateGear(pool, level, 16, 16, 16, 16, "strong_epic");

        public static LeveledPoolConfigurer strongboxOmega = (pool, level) -> {
            pool.item(4, iskallia.vault.init.ModItems.VAULT_NECKLACE, 1, 1);
            addOrnateGear(pool, level, 16, 16, 16, 16, "strong_omega");
        };

        public static LeveledPoolConfigurer strongboxMapEpic = (pool, level) ->
                addOrnateGear(pool, level, 16, 16, 16, 16, "map_loot");

        public static LeveledPoolConfigurer strongboxMapOmega = (pool, level) -> {
            pool.item(4, iskallia.vault.init.ModItems.VAULT_NECKLACE, 1, 1);
            addOrnateGear(pool, level, 16, 16, 16, 16, "map_loot");
        };

        private static void addOrnateMapGear(
                AbstractLootTableProvider.PoolBuilder pool,
                int level,
                int woldGearWeight,
                int newGearWeight,
                int armorWeight,
                int standardGearWeight
        ) {
            addOrnateGear(pool, level, woldGearWeight, newGearWeight, armorWeight, standardGearWeight, "map_loot");
        }

        private static void addOrnateGear(
                AbstractLootTableProvider.PoolBuilder pool,
                int level,
                int heavyWeaponWeight,
                int lightWeaponWeight,
                int armorWeight
        ) {
            addOrnateGear(pool, level, heavyWeaponWeight, heavyWeaponWeight, armorWeight, lightWeaponWeight, "ornate0");
        }

        private static void addOrnateGear(
                AbstractLootTableProvider.PoolBuilder pool,
                int level,
                int woldGearWeight,
                int newGearWeight,
                int armorWeight,
                int standardGearWeight,
                String gearRollType
        ) {
            String snbt = "{\"the_vault:gear_roll_type_pool\":" + "\"" + gearRollType + "\"}";
            pool
                    .itemSnbt(woldGearWeight, ModItems.BATTLESTAFF, 1, 1, snbt)
                    .itemSnbt(newGearWeight, ModItems.SCEPTER, 1, 1, snbt)
                    .itemSnbt(newGearWeight, ModItems.DAGGER_MAIN, 1, 1, snbt)
                    .itemSnbt(woldGearWeight, ModItems.TRIDENT, 1, 1, snbt)
                    .itemSnbt(armorWeight, iskallia.vault.init.ModItems.BOOTS, 1, 1, snbt)
                    .itemSnbt(armorWeight, iskallia.vault.init.ModItems.LEGGINGS, 1, 1, snbt)
                    .itemSnbt(armorWeight, iskallia.vault.init.ModItems.CHESTPLATE, 1, 1, snbt)
                    .itemSnbt(armorWeight, iskallia.vault.init.ModItems.HELMET, 1, 1, snbt)
                    .itemSnbt(standardGearWeight, iskallia.vault.init.ModItems.SWORD, 1, 1, snbt)
                    .itemSnbt(standardGearWeight, iskallia.vault.init.ModItems.AXE, 1, 1, snbt)
                    .itemSnbt(standardGearWeight, iskallia.vault.init.ModItems.SHIELD, 1, 1, snbt)
                    .itemSnbt(standardGearWeight, iskallia.vault.init.ModItems.WAND, 1, 1, snbt)
                    .itemSnbt(standardGearWeight, iskallia.vault.init.ModItems.FOCUS, 1, 1, snbt);
            if(level >= 50) {
                pool.itemSnbt(newGearWeight, ModItems.RANG, 1, 1, snbt);
            }
        }
    }

    public static class Wooden {
        public static LeveledPoolConfigurer common = (pool, level) -> {
            int driftwoodWeight = level >= 30 ? 2 : 4;
            pool
                    .item(14, iskallia.vault.init.ModItems.WOODEN_CHUNK, 1, 3)
                    .item(12, iskallia.vault.init.ModItems.SANDY_ROCKS, 1, 2)
                    .item(10, ModBlocks.VAULT_SWEETS_ITEM, 1, 1)
                    .item(driftwoodWeight, iskallia.vault.init.ModItems.DRIFTWOOD, 1, 1)
                    .item(2, iskallia.vault.init.ModItems.VAULT_PLATING, 1, 1);
        };

        public static LeveledPoolConfigurer rare = (pool, level) -> {
            int driftwoodWeight = level >= 30 ? 9 : 14;
            pool
                    .item(14, iskallia.vault.init.ModItems.WOODEN_CHUNK, 1, 3)
                    .item(12, iskallia.vault.init.ModItems.SANDY_ROCKS, 1, 2)
                    .item(10, ModBlocks.VAULT_SWEETS_ITEM, 1, 1)
                    .item(driftwoodWeight, iskallia.vault.init.ModItems.DRIFTWOOD, 1, 1)
                    .item(2, iskallia.vault.init.ModItems.VAULT_PLATING, 1, 1);
        };

        public static LeveledPoolConfigurer epic = (pool, level) -> pool
                .item(2, Items.SHULKER_SHELL, 1, 1)
                .item(10, iskallia.vault.init.ModItems.VAULT_ESSENCE, 1, 2)
                .item(10, iskallia.vault.init.ModItems.SILVER_SCRAP, 1, 1);

        public static LeveledPoolConfigurer omega = (pool, level) -> {
            pool
                    .item(2, iskallia.vault.init.ModItems.WOODEN_CHEST_SCROLL, 1, 1)
                    .item(2, xyz.iwolfking.woldsvaults.init.ModItems.VAULT_DIAMOND_NUGGET, 1, 3)
                    .item(4, iskallia.vault.init.ModItems.CARBON_NUGGET, 1, 4);
            if (level >= 20) {
                pool.item(2, iskallia.vault.init.ModItems.MOD_BOX, 1, 1);
            }
        };
    }

    public static class Gilded {
        public static LeveledPoolConfigurer common = (pool, level) -> pool
                .item(8, ModBlocks.GILDED_SCONCE_ITEM, 1, 1)
                .item(12, iskallia.vault.init.ModItems.GILDED_INGOT, 1, 2)
                .item(8, iskallia.vault.init.ModItems.TOPAZ_SHARD, 1, 1)
                .item(10, Items.EXPERIENCE_BOTTLE, 1, 1);

        public static LeveledPoolConfigurer rare = (pool, level) -> {
            if (level == 0) {
                pool
                        .item(12, iskallia.vault.init.ModItems.MAGIC_SILK, 1, 1)
                        .item(8, iskallia.vault.init.ModItems.VAULT_ESSENCE, 1, 1);
            } else if(level >= 20){
                pool
                        .item(16, iskallia.vault.init.ModItems.MAGIC_SILK, 1, 1)
                        .item(10, iskallia.vault.init.ModItems.VAULT_ESSENCE, 1, 1)
                        .item(10, iskallia.vault.init.ModItems.ANCIENT_COPPER_INGOT, 1, 2);
            }
        };

        public static LeveledPoolConfigurer epic = (pool, level) -> {
            if (level == 0) {
                pool
                        .item(16, iskallia.vault.init.ModItems.VAULT_DIAMOND, 1, 1)
                        .item(4, iskallia.vault.init.ModItems.GILDED_CHEST_SCROLL, 1, 1)
                        .item(3, iskallia.vault.init.ModItems.GEMSTONE, 1, 1);
            } else if (level == 20) {
                pool
                        .item(16,  iskallia.vault.init.ModItems.VAULT_DIAMOND, 1, 1)
                        .item(10,  iskallia.vault.init.ModItems.DREAMSTONE, 1, 1)
                        .item(6, iskallia.vault.init.ModItems.GILDED_CHEST_SCROLL, 1, 1)
                        .item(5, iskallia.vault.init.ModItems.GEMSTONE, 1, 1);
            } else {
                pool
                        .item(14, iskallia.vault.init.ModItems.VAULT_DIAMOND, 1, 1)
                        .item(6, iskallia.vault.init.ModItems.DREAMSTONE, 1, 1)
                        .item(4, iskallia.vault.init.ModItems.GEMSTONE, 1, 1);
            }
        };

         public static LeveledPoolConfigurer omega = (pool, level) -> {
            if (level == 0) {
                pool
                        .item(20, iskallia.vault.init.ModItems.JEWEL_POUCH, 1, 1)
                        .item(60, iskallia.vault.init.ModItems.VAULT_DIAMOND, 1, 1)
                        .item(10, iskallia.vault.init.ModItems.GILDED_CHEST_SCROLL, 1, 1)
                        .itemNbt(20, iskallia.vault.init.ModItems.MAGNET, 1, 1, nbt -> nbt.put("the_vault:gear_roll_type_pool", "ornate0"));
            } else if (level == 20) {
                pool
                        .item(27, iskallia.vault.init.ModItems.JEWEL_POUCH, 1, 1)
                        .item(126, iskallia.vault.init.ModItems.VAULT_DIAMOND, 1, 1)
                        .item(15, iskallia.vault.init.ModItems.GILDED_CHEST_SCROLL, 1, 1)
                        .itemNbt(36, iskallia.vault.init.ModItems.MAGNET, 1, 1, nbt -> nbt.put("the_vault:gear_roll_type_pool", "ornate0"))
                        .item(2, iskallia.vault.init.ModItems.TRINKET, 1, 1);
            } else {
                pool
                        .item(75, iskallia.vault.init.ModItems.JEWEL_POUCH, 1, 1)
                        .item(450, iskallia.vault.init.ModItems.VAULT_DIAMOND, 1, 1)
                        .item(250, iskallia.vault.init.ModItems.DREAMSTONE, 1, 1)
                        .item(75, iskallia.vault.init.ModItems.KEY_PIECE, 1, 1)
                        .item(30, iskallia.vault.init.ModItems.GILDED_CHEST_SCROLL, 1, 1)
                        .itemNbt(100, iskallia.vault.init.ModItems.MAGNET, 1, 1, nbt -> nbt.put("the_vault:gear_roll_type_pool", "ornate0"))
                        .itemNbt(45, ModItems.PLUSHIE, 1, 1, nbt -> nbt.put("the_vault:gear_roll_type_pool", "ornate0"))
                        .itemNbt(45, ModItems.LOOT_SACK, 1, 1, nbt -> nbt.put("the_vault:gear_roll_type_pool", "ornate0"))
                        .item(15, iskallia.vault.init.ModItems.TRINKET, 1, 1);
            }
        };

        public static LeveledPoolConfigurer mapCommon = (pool, level) -> {
            common.configure(pool, level);
            pool.item(8, iskallia.vault.init.ModItems.VAULT_ESSENCE, 1, 4);
        };

        public static LeveledPoolConfigurer mapRare = (pool, level) -> pool
                .item(16, iskallia.vault.init.ModItems.MAGIC_SILK, 1, 2)
                .item(10, iskallia.vault.init.ModItems.VAULT_ESSENCE, 3, 5)
                .item(10, iskallia.vault.init.ModItems.ANCIENT_COPPER_INGOT, 1, 2);

        public static LeveledPoolConfigurer mapEpic = (pool, level) -> pool
                .item(3, iskallia.vault.init.ModItems.JEWEL_POUCH, 1, 1)
                .item(14, iskallia.vault.init.ModItems.VAULT_DIAMOND, 1, 1)
                .item(6, iskallia.vault.init.ModItems.DREAMSTONE, 1, 1);

        public static LeveledPoolConfigurer mapOmega = (pool, level) -> {
            String mapLootSnbt = "{\"the_vault:gear_roll_type_pool\":\"map_loot\"}";
            pool
                    .item(75, iskallia.vault.init.ModItems.JEWEL_POUCH, 1, 2)
                    .item(450, iskallia.vault.init.ModItems.VAULT_DIAMOND, 1, 1)
                    .item(250, iskallia.vault.init.ModItems.DREAMSTONE, 1, 1)
                    .item(40, iskallia.vault.init.ModItems.GILDED_CHEST_SCROLL, 1, 1)
                    .item(35, iskallia.vault.init.ModItems.KEY_PIECE, 1, 1)
                    .itemSnbt(125, iskallia.vault.init.ModItems.MAGNET, 1, 1, mapLootSnbt)
                    .itemSnbt(75, ModItems.PLUSHIE, 1, 1, mapLootSnbt)
                    .itemSnbt(45, ModItems.LOOT_SACK, 1, 1, mapLootSnbt)
                    .item(20, iskallia.vault.init.ModItems.TRINKET, 1, 1);
        };

        public static LeveledPoolConfigurer strongboxCommon = (pool, level) ->
                pool.item(1, iskallia.vault.init.ModItems.JEWEL_POUCH, 1, 1);

        public static LeveledPoolConfigurer strongboxRare = (pool, level) ->
                pool.item(1, iskallia.vault.init.ModItems.JEWEL_POUCH, 1, 1);

        public static LeveledPoolConfigurer strongboxEpic = (pool, level) -> pool
                .item(3, iskallia.vault.init.ModItems.JEWEL_POUCH, 1, 1)
                .item(6, iskallia.vault.init.ModItems.DREAMSTONE, 1, 1)
                .itemSnbt(3, iskallia.vault.init.ModItems.MAGNET, 1, 1, "{\"the_vault:gear_roll_type_pool\":\"strong_common\"}")
                .itemSnbt(3, ModItems.PLUSHIE, 1, 1, "{\"the_vault:gear_roll_type_pool\":\"strong_common\"}")
                .itemSnbt(3, ModItems.LOOT_SACK, 1, 1, "{\"the_vault:gear_roll_type_pool\":\"strong_common\"}");

        public static LeveledPoolConfigurer strongboxOmega = (pool, level) -> pool
                .item(60, iskallia.vault.init.ModItems.JEWEL_POUCH, 1, 1)
                .item(20, iskallia.vault.init.ModItems.GILDED_CHEST_SCROLL, 1, 1)
                .item(20, iskallia.vault.init.ModItems.KEY_PIECE, 1, 1)
                .item(40, ModItems.ALTAR_DECATALYZER, 1, 1)
                .itemSnbt(90, iskallia.vault.init.ModItems.MAGNET, 1, 1, "{\"the_vault:gear_roll_type_pool\":\"strong_rare\"}")
                .itemSnbt(70, ModItems.PLUSHIE, 1, 1, "{\"the_vault:gear_roll_type_pool\":\"strong_rare\"}")
                .itemSnbt(70, ModItems.LOOT_SACK, 1, 1, "{\"the_vault:gear_roll_type_pool\":\"strong_rare\"}")
                .item(25, iskallia.vault.init.ModItems.TRINKET, 1, 1);

        public static LeveledPoolConfigurer strongboxEpicMap = (pool, level) -> pool
                .item(3, iskallia.vault.init.ModItems.JEWEL_POUCH, 1, 1)
                .item(6, iskallia.vault.init.ModItems.DREAMSTONE, 1, 1)
                .itemSnbt(3, iskallia.vault.init.ModItems.MAGNET, 1, 1, "{\"the_vault:gear_roll_type_pool\":\"map_loot\"}")
                .itemSnbt(3, ModItems.PLUSHIE, 1, 1, "{\"the_vault:gear_roll_type_pool\":\"map_loot\"}")
                .itemSnbt(3, ModItems.LOOT_SACK, 1, 1, "{\"the_vault:gear_roll_type_pool\":\"map_loot\"}");

        public static LeveledPoolConfigurer strongboxOmegaMap = (pool, level) -> pool
                .item(60, iskallia.vault.init.ModItems.JEWEL_POUCH, 1, 1)
                .item(20, iskallia.vault.init.ModItems.GILDED_CHEST_SCROLL, 1, 1)
                .item(20, iskallia.vault.init.ModItems.KEY_PIECE, 1, 1)
                .itemSnbt(90, iskallia.vault.init.ModItems.MAGNET, 1, 1, "{\"the_vault:gear_roll_type_pool\":\"map_loot\"}")
                .itemSnbt(70, ModItems.PLUSHIE, 1, 1, "{\"the_vault:gear_roll_type_pool\":\"map_loot\"}")
                .itemSnbt(70, ModItems.LOOT_SACK, 1, 1, "{\"the_vault:gear_roll_type_pool\":\"map_loot\"}")
                .item(25, iskallia.vault.init.ModItems.TRINKET, 1, 1);
    }

    public static class Living {
        public static LeveledPoolConfigurer common = (pool, level) -> {
            pool
                    .item(16, iskallia.vault.init.ModItems.LIVING_ROCK, 1, 2)
                    .item(8, iskallia.vault.init.ModItems.MOSSY_BONE, 1, 1)
                    .item(10, iskallia.vault.init.ModItems.OVERGROWN_WOODEN_CHUNK, 1, 2)
                    .item(16, iskallia.vault.init.ModItems.ROTTEN_MEAT, 1, 2)
                    .item(8, iskallia.vault.init.ModItems.KNOWLEDGE_STAR_ESSENCE, 1, 1)
                    .item(4, iskallia.vault.init.ModItems.VAULT_MEAT, 1, 3);
        };

        public static LeveledPoolConfigurer rare = (pool, level) -> {
            pool
                    .item(100, iskallia.vault.init.ModItems.BURGER_PATTY, 1, 1)
                    .item(100, iskallia.vault.init.ModItems.BURGER_BUN, 1, 2)
                    .item(100, iskallia.vault.init.ModItems.BURGER_CHEESE, 1,1)
                    .item(100, iskallia.vault.init.ModItems.KNOWLEDGE_STAR_ESSENCE, 1, 2)
                    .item(120, iskallia.vault.init.ModItems.VAULT_MEAT, 1, 4);
            if(level >= 20) {
                pool.item(50, iskallia.vault.init.ModItems.BURGER_TOMATO, 1,1);
            }
            if(level >= 30) {
                pool.item(40, iskallia.vault.init.ModItems.BURGER_LETTUCE, 1,1);
            }
            if(level >= 50) {
                pool.item(30, iskallia.vault.init.ModItems.BURGER_PICKLES, 1,1);
            }
            if(level >= 70) {
                pool.item(20, iskallia.vault.init.ModItems.BURGER_SAUCE, 1,1);
            }
        };

        public static LeveledPoolConfigurer epic = (pool, level) -> {
            pool.item(60, iskallia.vault.init.ModItems.LIVING_ROCK, 4, 8)
                    .item(80, iskallia.vault.init.ModItems.KNOWLEDGE_STAR_ESSENCE, 1, 2);
            if(level >= 30) {
                pool.item(10, ModItems.SOUL_ICHOR, 1, 1);
            }
        };


        public static LeveledPoolConfigurer omega = (pool, level) -> {
            pool
                    .item(8, iskallia.vault.init.ModItems.LIVING_CHEST_SCROLL, 1, 1)
                    .item(10, iskallia.vault.init.ModItems.MYSTERY_EGG, 1, 3)
                    .item(35, iskallia.vault.init.ModItems.KNOWLEDGE_STAR_ESSENCE, 2, 4);
            if(level >= 20) {
                pool.item(8, iskallia.vault.init.ModItems.INSCRIPTION_PIECE, 1, 1);
                pool.item(10, ModBlocks.VAULT_MOSS.asItem(), 1, 1);
            }
            if(level >= 30) {
                pool.itemNbt(4, iskallia.vault.init.ModItems.INSCRIPTION, 1, 1, nbt -> {
                    nbt.put("pool", VaultMod.id("random").toString());
                });
            }
            if(level >= 40) {
                pool.itemNbt(1, iskallia.vault.init.ModItems.VAULT_GOD_CHARM, 1, 1, nbt -> {
                   nbt.put(VaultMod.sId("gear_roll_type_pool"), "charms");
                });
            }
            if(level >= 50) {
                pool.item(20, iskallia.vault.init.ModItems.SWEET_KIWI, 1, 1);
            }
        };

        public static LeveledPoolConfigurer mapRare = (pool, level) -> pool
                .item(30, iskallia.vault.init.ModItems.BURGER_PATTY, 1, 1)
                .item(30, iskallia.vault.init.ModItems.BURGER_BUN, 1, 1)
                .item(30, iskallia.vault.init.ModItems.BURGER_CHEESE, 1, 1)
                .item(29, iskallia.vault.init.ModItems.BURGER_TOMATO, 1, 1)
                .item(28, iskallia.vault.init.ModItems.BURGER_LETTUCE, 1, 1)
                .item(27, iskallia.vault.init.ModItems.BURGER_PICKLES, 1, 1)
                .item(26, iskallia.vault.init.ModItems.BURGER_SAUCE, 1, 1)
                .item(100, iskallia.vault.init.ModItems.KNOWLEDGE_STAR_ESSENCE, 1, 2)
                .item(120, iskallia.vault.init.ModItems.VAULT_MEAT, 1, 2);

        public static LeveledPoolConfigurer mapOmega = (pool, level) -> pool
                .item(55, iskallia.vault.init.ModItems.SWEET_KIWI, 1, 2)
                .item(220, iskallia.vault.init.ModItems.KNOWLEDGE_STAR_ESSENCE, 2, 3)
                .item(90, iskallia.vault.init.ModItems.MYSTERY_EGG, 1, 1)
                .item(60, ModBlocks.VAULT_MOSS.asItem(), 1, 1)
                .item(42, iskallia.vault.init.ModItems.LIVING_CHEST_SCROLL, 1, 1)
                .item(32, iskallia.vault.init.ModItems.INSCRIPTION_PIECE, 1, 1)
                .itemNbt(4, iskallia.vault.init.ModItems.VAULT_GOD_CHARM, 1, 1, nbt ->
                        nbt.put(VaultMod.sId("gear_roll_type_pool"), "charms"))
                .itemNbt(6, iskallia.vault.init.ModItems.INSCRIPTION, 1, 1, nbt ->
                        nbt.put("pool", VaultMod.id("random").toString()))
                .item(8, iskallia.vault.init.ModItems.BURGER_CHILI, 1, 1)
                .item(32, ModItems.SOUL_ICHOR, 1, 1);

        public static LeveledPoolConfigurer strongboxCommon = (pool, level) -> pool
                .item(16, iskallia.vault.init.ModItems.LIVING_ROCK, 1, 2)
                .item(8, iskallia.vault.init.ModItems.MOSSY_BONE, 1, 1)
                .item(10, iskallia.vault.init.ModItems.OVERGROWN_WOODEN_CHUNK, 1, 2)
                .item(16, iskallia.vault.init.ModItems.ROTTEN_MEAT, 1, 2)
                .item(8, iskallia.vault.init.ModItems.KNOWLEDGE_STAR_ESSENCE, 1, 1)
                .item(4, iskallia.vault.init.ModItems.VAULT_MEAT, 1, 3);

        public static LeveledPoolConfigurer strongboxRare = (pool, level) -> pool
                .item(100, iskallia.vault.init.ModItems.LIVING_ROCK, 4, 8)
                .item(100, iskallia.vault.init.ModItems.KNOWLEDGE_STAR_ESSENCE, 1, 2)
                .item(220, iskallia.vault.init.ModItems.VAULT_MEAT, 1, 2);

        public static LeveledPoolConfigurer strongboxEpic = (pool, level) -> pool
                .item(60, iskallia.vault.init.ModItems.LIVING_ROCK, 4, 8)
                .item(20, ModItems.SOUL_ICHOR, 1, 2)
                .item(80, iskallia.vault.init.ModItems.KNOWLEDGE_STAR_ESSENCE, 1, 2);

        public static LeveledPoolConfigurer strongboxOmega = (pool, level) -> pool
                .item(60, iskallia.vault.init.ModItems.KNOWLEDGE_STAR_ESSENCE, 2, 3)
                .item(40, iskallia.vault.init.ModItems.MYSTERY_EGG, 1, 1)
                .item(56, ModBlocks.VAULT_MOSS.asItem(), 1, 1)
                .item(16, iskallia.vault.init.ModItems.LIVING_CHEST_SCROLL, 1, 1)
                .item(8, iskallia.vault.init.ModItems.INSCRIPTION_PIECE, 1, 1)
                .itemNbt(10, iskallia.vault.init.ModItems.VAULT_GOD_CHARM, 1, 1, nbt ->
                        nbt.put(VaultMod.sId("gear_roll_type_pool"), "charms"))
                .itemNbt(4, iskallia.vault.init.ModItems.INSCRIPTION, 1, 1, nbt ->
                        nbt.put("pool", VaultMod.id("random").toString()));
    }
}
