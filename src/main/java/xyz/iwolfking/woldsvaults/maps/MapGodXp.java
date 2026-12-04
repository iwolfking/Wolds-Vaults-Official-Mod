package xyz.iwolfking.woldsvaults.maps;

import iskallia.vault.core.vault.Vault;
import iskallia.vault.core.vault.influence.VaultGod;
import iskallia.vault.core.vault.objective.BingoObjective;
import iskallia.vault.core.vault.objective.Objectives;
import iskallia.vault.core.vault.objective.ScavengerBingoObjective;
import iskallia.vault.gear.data.AttributeGearData;
import iskallia.vault.gear.VaultGearState;
import iskallia.vault.gear.data.VaultGearData;
import iskallia.vault.gear.modification.GearModification;
import iskallia.vault.init.ModGearModifications;
import net.minecraft.world.item.ItemStack;
import xyz.iwolfking.woldsvaults.config.MapGodXpConfig;
import xyz.iwolfking.woldsvaults.init.ModConfigs;
import xyz.iwolfking.woldsvaults.init.ModGearAttributes;
import xyz.iwolfking.woldsvaults.objectives.BallisticBingoObjective;
import xyz.iwolfking.woldsvaults.objectives.HyperVaultObjective;

import javax.annotation.Nullable;
import java.util.Map;
import java.util.Optional;
import java.util.Random;
import java.util.UUID;
import xyz.iwolfking.woldsvaults.api.core.WoldLogger;

/**
 * God-experience vault maps: the god a map is bound to, how big its bonus-XP implicit rolls, and what
 * the mapped vault pays out on completion, read from the map god xp table.
 */
public final class MapGodXp {
    private static final String HYPER = "hyper";

    private static final Random SHARED_RANDOM = new Random();

    private static final Map<String, String> ALIASES = Map.of(
            "scaling_scavenger_bingo", "scavenger_bingo",
            "scaling_unhinged_scavenger_bingo", "unhinged_scavenger_bingo",
            "scaling_ballistic_bingo", "ballistic_bingo");

    private MapGodXp() {
    }

    /** Stored map tier is 0-5; this is the display tier 1-6 the bands are tabled against. */
    public static int displayTier(ItemStack stack) {
        return clampTier(VaultGearData.read(stack).getFirstValue(ModGearAttributes.MAP_TIER).orElse(0) + 1);
    }

    private static int clampTier(int displayTier) {
        MapGodXpConfig config = ModConfigs.MAP_GOD_XP;
        int tiers = config == null ? 1 : config.unrolledBonusBands.size();
        return Math.min(Math.max(displayTier, 1), tiers);
    }

    /** A Bonus XP roll in the tier's band; 0 with an error when the map god xp table is not installed. */
    public static int rollBonusPercent(int displayTier, boolean modified, Random random) {
        MapGodXpConfig config = table();
        if (config == null) {
            return 0;
        }
        MapGodXpConfig.Band band = (modified ? config.rolledBonusBands : config.unrolledBonusBands).get(clampTier(displayTier) - 1);
        return band.min + random.nextInt(band.max - band.min + 1);
    }

    /** Same roll for callers with no random of their own, such as the artisan-station hook. */
    public static int rollBonusPercent(int displayTier, boolean modified) {
        return rollBonusPercent(displayTier, modified, SHARED_RANDOM);
    }

    /**
     * Whether an artisan modification leaves a map's Bonus XP alone. Adding a modifier - the
     * Amplifying Focus, the only item bound to that operation - is free, so a map can be filled
     * with vault modifiers without paying the implicit; every other focus still re-rolls it.
     */
    public static boolean preservesBonusXp(GearModification modification) {
        return modification == ModGearModifications.ADD_MODIFIER;
    }

    /** Re-rolls a map's Bonus XP into its tier's "rolled" band, on any artisan modification. */
    public static void onMapModified(ItemStack stack) {
        VaultGearData data = VaultGearData.read(stack);
        if (!data.hasAttribute(ModGearAttributes.MAP_BONUS_XP)) {
            return;
        }
        int displayTier = data.getFirstValue(ModGearAttributes.MAP_TIER).orElse(0) + 1;
        data.createOrReplaceAttributeValue(ModGearAttributes.MAP_BONUS_XP, rollBonusPercent(displayTier, true));
        data.write(stack);
    }

    public static VaultGod rollGod(Random random) {
        return VaultGod.values()[random.nextInt(VaultGod.values().length)];
    }

    /**
     * The god a map is bound to. An unidentified map has none: its god rolls when it is identified. An identified
     * map with no stored god (made before the binding existed) falls back to one derived from its gear uuid.
     */
    public static Optional<VaultGod> godOf(ItemStack stack) {
        VaultGearData data = VaultGearData.read(stack);
        if (data.getState() != VaultGearState.IDENTIFIED) {
            return Optional.empty();
        }
        Optional<String> stored = data.getFirstValue(ModGearAttributes.MAP_GOD);
        if (stored.isPresent()) {
            VaultGod god = VaultGod.fromName(stored.get());
            if (god != null) {
                return Optional.of(god);
            }
            WoldLogger.errorOnce("map_god_unknown_" + stored.get(),
                    "Vault map carries unknown god '{}'; falling back to its uuid-derived god.", stored.get());
        } else {
            WoldLogger.errorOnce("map_god_missing",
                    "An identified vault map has no stored god; falling back to its uuid-derived god.");
        }
        return AttributeGearData.readUUID(stack).map(MapGodXp::godFromUuid);
    }

    private static VaultGod godFromUuid(UUID uuid) {
        int index = Math.floorMod(Long.hashCode(uuid.getMostSignificantBits() ^ uuid.getLeastSignificantBits()),
                VaultGod.values().length);
        return VaultGod.values()[index];
    }

    public static int bonusPercentOf(ItemStack stack) {
        return VaultGearData.read(stack).getFirstValue(ModGearAttributes.MAP_BONUS_XP).orElse(0);
    }

    /** Base god xp for a completed mapped vault; hyper and bingo scale, unlisted objectives give 0. */
    public static double baseXp(Vault vault, String objectiveKey) {
        if (objectiveKey == null) {
            return 0.0D;
        }
        MapGodXpConfig config = table();
        if (config == null) {
            return 0.0D;
        }
        String canonical = canonical(objectiveKey);
        Double base = config.baseXp.get(canonical);
        if (base == null) {
            return 0.0D;
        }
        if (HYPER.equals(canonical)) {
            return base * Math.pow(config.hyperGrowthPerCycle, HyperVaultObjective.getCycleCount(vault));
        }
        Double lineGrowth = config.bingoGrowthPerLine.get(canonical);
        return lineGrowth == null ? base : base * Math.pow(lineGrowth, bingoLines(vault));
    }

    @Nullable
    private static MapGodXpConfig table() {
        MapGodXpConfig config = ModConfigs.MAP_GOD_XP;
        if (config == null) {
            WoldLogger.errorOnce("map_god_xp_missing", "The maps/god_xp/map_god_xp table is not installed; vault maps roll no Bonus XP and pay no god xp.");
        }
        return config;
    }

    private static String canonical(String objectiveKey) {
        return ALIASES.getOrDefault(objectiveKey, objectiveKey);
    }

    /** Completed bingo lines across whichever bingo objective the vault is running. */
    private static int bingoLines(Vault vault) {
        Optional<Objectives> objectives = vault.getOptional(Vault.OBJECTIVES);
        if (objectives.isEmpty()) {
            WoldLogger.error("Mapped vault has no objectives when counting bingo lines for god xp; counting zero.");
            return 0;
        }
        Objectives all = objectives.get();
        int lines = all.findFirst(BingoObjective.class).map(BingoObjective::getBingos).orElse(0);
        Optional<BallisticBingoObjective> ballistic = all.findFirst(BallisticBingoObjective.class);
        if (ballistic.isPresent()) {
            lines = Math.max(lines, ballistic.get().getBingos());
        }
        lines = Math.max(lines, all.findFirst(ScavengerBingoObjective.class)
                .map(ScavengerBingoObjective::getCompletedBingos).orElse(0));
        return lines;
    }

    /**
     * One player's award: {@code base(objective) * cbrt(difficulty) * (1 + bonus%)}, rounded. An
     * objective listed in the table's flat difficulty list drops the difficulty term.
     */
    public static long award(Vault vault, String objectiveKey, double difficultyMultiplier, int bonusPercent) {
        MapGodXpConfig config = table();
        double base = baseXp(vault, objectiveKey);
        if (config == null || base <= 0.0D) {
            return 0L;
        }
        double difficulty = config.flatDifficulty.contains(canonical(objectiveKey))
                ? 1.0D : Math.cbrt(Math.max(difficultyMultiplier, 1.0D));
        return Math.round(base * difficulty * (1.0D + bonusPercent / 100.0D));
    }
}
