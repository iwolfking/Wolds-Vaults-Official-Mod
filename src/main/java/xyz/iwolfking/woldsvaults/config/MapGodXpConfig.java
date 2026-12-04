package xyz.iwolfking.woldsvaults.config;

import com.google.gson.annotations.Expose;
import iskallia.vault.config.Config;

import javax.annotation.Nullable;
import java.util.List;
import java.util.Map;

/**
 * What god-experience vault maps pay, generated as {@code vault_configs/maps/god_xp/map_god_xp.json}: the Bonus XP
 * implicit band per map tier (unrolled, and after an artisan re-roll), the base experience per objective key, the
 * objectives whose award ignores difficulty, and the per-step growth of hyper cycles and bingo lines.
 */
public class MapGodXpConfig extends Config implements WoldsTable {
    @Expose public List<Band> unrolledBonusBands;
    @Expose public List<Band> rolledBonusBands;
    @Expose public Map<String, Double> baseXp;
    @Expose public List<String> flatDifficulty;
    @Expose public double hyperGrowthPerCycle;
    @Expose public Map<String, Double> bingoGrowthPerLine;

    /** The lowest and highest Bonus XP percent one map tier rolls. */
    public static class Band {
        @Expose public int min;
        @Expose public int max;

        public Band() {
        }

        public Band(int min, int max) {
            this.min = min;
            this.max = max;
        }
    }

    @Override
    public String getName() {
        return "map_god_xp";
    }

    @Override
    protected void reset() {
    }

    @Nullable
    @Override
    public String validate() {
        if (this.unrolledBonusBands == null || this.unrolledBonusBands.isEmpty() || this.rolledBonusBands == null) {
            return "the bonus bands are missing";
        }
        if (this.unrolledBonusBands.size() != this.rolledBonusBands.size()) {
            return "unrolledBonusBands and rolledBonusBands list different tier counts";
        }
        String bands = checkBands(this.unrolledBonusBands, "unrolledBonusBands");
        if (bands == null) {
            bands = checkBands(this.rolledBonusBands, "rolledBonusBands");
        }
        if (bands != null) {
            return bands;
        }
        if (this.baseXp == null || this.baseXp.isEmpty()) {
            return "baseXp is empty";
        }
        for (Map.Entry<String, Double> entry : this.baseXp.entrySet()) {
            if (entry.getValue() == null || entry.getValue() < 0.0D) {
                return "baseXp for '" + entry.getKey() + "' is missing or negative";
            }
        }
        if (this.flatDifficulty == null) {
            return "flatDifficulty is missing";
        }
        if (this.hyperGrowthPerCycle <= 0.0D) {
            return "hyperGrowthPerCycle must be positive";
        }
        if (this.bingoGrowthPerLine == null) {
            return "bingoGrowthPerLine is missing";
        }
        for (Map.Entry<String, Double> entry : this.bingoGrowthPerLine.entrySet()) {
            if (entry.getValue() == null || entry.getValue() <= 0.0D) {
                return "bingoGrowthPerLine for '" + entry.getKey() + "' must be positive";
            }
        }
        return null;
    }

    @Nullable
    private static String checkBands(List<Band> bands, String field) {
        for (int i = 0; i < bands.size(); i++) {
            Band band = bands.get(i);
            if (band == null || band.min < 0 || band.max < band.min) {
                return field + " tier " + (i + 1) + " needs 0 <= min <= max";
            }
        }
        return null;
    }
}
