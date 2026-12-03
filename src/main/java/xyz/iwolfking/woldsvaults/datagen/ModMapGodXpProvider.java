package xyz.iwolfking.woldsvaults.datagen;

import net.minecraft.data.DataGenerator;
import xyz.iwolfking.woldsvaults.config.MapGodXpConfig;
import xyz.iwolfking.woldsvaults.datagen.lib.AbstractWoldsTableProvider;

import java.util.LinkedHashMap;
import java.util.List;

/**
 * God experience from vault maps: the Bonus XP implicit bands per map tier, the base award per objective key, the
 * objectives that ignore difficulty, and how hyper cycles and bingo lines grow the base.
 */
public class ModMapGodXpProvider extends AbstractWoldsTableProvider {

    public ModMapGodXpProvider(DataGenerator generator) {
        super(generator, "maps/god_xp");
    }

    @Override
    public void registerConfigs() {
        MapGodXpConfig table = new MapGodXpConfig();
        table.unrolledBonusBands = List.of(
                new MapGodXpConfig.Band(80, 125),
                new MapGodXpConfig.Band(115, 150),
                new MapGodXpConfig.Band(140, 165),
                new MapGodXpConfig.Band(150, 175),
                new MapGodXpConfig.Band(160, 190),
                new MapGodXpConfig.Band(175, 200));
        table.rolledBonusBands = List.of(
                new MapGodXpConfig.Band(0, 25),
                new MapGodXpConfig.Band(0, 35),
                new MapGodXpConfig.Band(0, 45),
                new MapGodXpConfig.Band(0, 55),
                new MapGodXpConfig.Band(0, 65),
                new MapGodXpConfig.Band(0, 75));

        table.baseXp = new LinkedHashMap<>();
        table.baseXp.put("monolith", 1000.0D);
        table.baseXp.put("haunted_braziers", 1500.0D);
        table.baseXp.put("elixir", 2000.0D);
        table.baseXp.put("scavenger", 2000.0D);
        table.baseXp.put("unhinged_scavenger", 2000.0D);
        table.baseXp.put("brutal_bosses", 2500.0D);
        table.baseXp.put("boss", 2500.0D);
        table.baseXp.put("rune_boss", 3000.0D);
        table.baseXp.put("enchanted_elixir", 3000.0D);
        table.baseXp.put("hyper", 3000.0D);
        table.baseXp.put("alchemy", 3000.0D);
        table.baseXp.put("bingo", 3000.0D);
        table.baseXp.put("scavenger_bingo", 3000.0D);
        table.baseXp.put("unhinged_scavenger_bingo", 3000.0D);
        table.baseXp.put("chaos", 4000.0D);
        table.baseXp.put("corrupted", 6000.0D);
        table.baseXp.put("ballistic_bingo", 4000.0D);
        table.baseXp.put("zealot", 5000.0D);

        table.flatDifficulty = List.of("monolith", "haunted_braziers");
        table.hyperGrowthPerCycle = 1.1D;

        table.bingoGrowthPerLine = new LinkedHashMap<>();
        table.bingoGrowthPerLine.put("bingo", 1.02D);
        table.bingoGrowthPerLine.put("scavenger_bingo", 1.02D);
        table.bingoGrowthPerLine.put("unhinged_scavenger_bingo", 1.02D);
        table.bingoGrowthPerLine.put("ballistic_bingo", 1.025D);

        this.table("map_god_xp", table);
    }
}
