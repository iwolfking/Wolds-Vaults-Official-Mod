package xyz.iwolfking.woldsvaults.datagen;

import iskallia.vault.VaultMod;
import iskallia.vault.config.LegacyLootTablesConfig;
import net.minecraft.data.DataGenerator;
import xyz.iwolfking.vhapi.api.datagen.AbstractLegacyLootTableProvider;
import xyz.iwolfking.woldsvaults.WoldsVaults;

import java.util.LinkedHashMap;
import java.util.Map;

public class ModLegacyLootTablesProvider extends AbstractLegacyLootTableProvider {
    private static final int[] STANDARD_LEVELS = new int[]{0, 5, 20, 50, 100};

    protected ModLegacyLootTablesProvider(DataGenerator generator) {
        super(generator, WoldsVaults.MOD_ID);
    }

    @Override
    public void registerConfigs() {
        add("wold_objectives", builder -> {
            Map<Integer, LegacyLootTablesConfig.Level> levelsByMin = createLevelMap();

            addObjective(levelsByMin, "boss", "the_vault:base_crate_0");
            addObjective(levelsByMin, "scavenger", "the_vault:base_crate_3_0");
            addObjective(levelsByMin, "cake", "the_vault:cake_crate");
            addObjective(levelsByMin, "monolith", "the_vault:base_crate_0");
            addObjective(levelsByMin, "monolith", "the_vault:base_crate_0");
            addObjective(levelsByMin, "elixir", "the_vault:base_crate_0");
            addObjective(levelsByMin, "paradox", "the_vault:completion_paradox");
            addObjective(levelsByMin, "rune_boss", "the_vault:base_crate_0");
            addObjective(levelsByMin, "bingo", "the_vault:base_crate_0");
            addObjective(levelsByMin, "bingo_full", "the_vault:bingo_bonus");
            addObjective(levelsByMin, "herald", "the_vault:base_crate_0");
            addObjective(levelsByMin, "brutal_bosses", "the_vault:base_crate_cursed_3_0");
            addObjective(levelsByMin, "hyper", "the_vault:hyperboss_crate_0");
            addObjective(levelsByMin, "unhinged_scavenger", "the_vault:base_crate_cursed_2_0");
            addObjective(levelsByMin, "haunted_braziers", "the_vault:base_crate_cursed_0");
            addObjective(levelsByMin, "enchanted_elixir", "the_vault:base_crate_cursed_0");
            addObjective(levelsByMin, "zealot", "the_vault:zealot_crate_0");
            addObjective(levelsByMin, "ballistic_bingo", "the_vault:base_crate_cursed_50");
            addObjective(levelsByMin, "ballistic_bingo_full", "the_vault:bingo_bonus_cursed");
            addObjective(levelsByMin, "alchemy", "the_vault:base_crate_cursed_3_0");
            addObjective(levelsByMin, "corrupted", "the_vault:corrupted_crate_0");
            addObjective(levelsByMin, "chaos", "the_vault:chaos_crate_0");
            builder.setArtifactChance(100, 0.25F);
            builder.setArtifactChance(50, 0.2F);
            builder.setArtifactChance(20, 0.1F);
            builder.setArtifactChance(5, 0.05F);
            builder.setArtifactChance(0, 0.01F);
            builder.setBountyCrate(100, VaultMod.id("bounty_crate_repeatable_50").toString());
            builder.setTreasureGoblin(100, VaultMod.id("entities/lvl0/treasure_goblin").toString());
            builder.setChampion(100, VaultMod.id("champion_loot_lvl50").toString());
            builder.setGladiatorCrate(100, VaultMod.id("completion_crate_lvl0").toString());
            builder.setAltar(100, VaultMod.id("altar/altar_25").toString());

            levelsByMin.values().forEach(builder::addLevel);
        });

        add("chaos_objective", builder -> {
            Map<Integer, LegacyLootTablesConfig.Level> levelsByMin = createLevelMap();
            addObjective(levelsByMin, "chaos", "woldsvaults:chaos_crate_0");
            levelsByMin.values().forEach(builder::addLevel);
        });
    }

    private Map<Integer, LegacyLootTablesConfig.Level> createLevelMap() {
        Map<Integer, LegacyLootTablesConfig.Level> map = new LinkedHashMap<>();
        for (int minLevel : STANDARD_LEVELS) {
            LegacyLootTablesConfig.Level level = new LegacyLootTablesConfig.Level(minLevel);
            level.COMPLETION_CRATE = new LinkedHashMap<>();
            map.put(minLevel, level);
        }
        return map;
    }

    private void addObjective(Map<Integer, LegacyLootTablesConfig.Level> levelsByMin, String objectiveName, String baseCrate) {
        for (Map.Entry<Integer, LegacyLootTablesConfig.Level> entry : levelsByMin.entrySet()) {
            int minLevel = entry.getKey();
            LegacyLootTablesConfig.Level level = entry.getValue();

            String crateName = resolveCrateForLevel(baseCrate, minLevel);
            level.COMPLETION_CRATE.put(objectiveName, crateName);
        }
    }

    private String resolveCrateForLevel(String baseCrate, int minLevel) {
        if (minLevel == 0 || minLevel == 5 || !baseCrate.endsWith("_0")) {
            return baseCrate;
        }
        return baseCrate.substring(0, baseCrate.length() - 1) + minLevel;
    }
}