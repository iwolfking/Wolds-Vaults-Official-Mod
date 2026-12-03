package xyz.iwolfking.woldsvaults.gods.charms;

import iskallia.vault.VaultMod;
import iskallia.vault.core.vault.influence.VaultGod;
import iskallia.vault.gear.VaultGearRarity;
import iskallia.vault.gear.VaultGearState;
import iskallia.vault.gear.attribute.VaultGearAttribute;
import iskallia.vault.gear.attribute.VaultGearModifier;
import iskallia.vault.gear.attribute.ability.AbilityLevelAttribute;
import iskallia.vault.gear.attribute.custom.RandomGodVaultModifierAttribute;
import iskallia.vault.gear.attribute.custom.effect.EffectAvoidanceListGearAttribute;
import iskallia.vault.gear.attribute.custom.effect.EffectGearAttribute;
import iskallia.vault.gear.attribute.talent.TalentLevelAttribute;
import iskallia.vault.gear.data.VaultGearData;
import iskallia.vault.item.gear.VaultCharmItem;
import iskallia.vault.item.gear.VaultUsesHelper;
import iskallia.vault.world.data.ServerVaults;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.ListTag;
import net.minecraft.nbt.Tag;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import xyz.iwolfking.woldsvaults.gods.GodPiety;
import xyz.iwolfking.woldsvaults.gods.trees.velara.VelaraBadEffects;
import xyz.iwolfking.woldsvaults.items.gear.MythicVaultCharmItem;

import javax.annotation.Nullable;
import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Random;
import java.util.Set;
import xyz.iwolfking.woldsvaults.api.core.WoldLogger;
import iskallia.vault.gear.attribute.type.VaultGearAttributeTypeMerger;
import iskallia.vault.init.ModConfigs;
import iskallia.vault.init.ModGearAttributes;
import iskallia.vault.skill.base.Skill;
import iskallia.vault.skill.expertise.type.LegendaryExpertise;
import iskallia.vault.skill.tree.ExpertiseTree;
import iskallia.vault.world.data.PlayerExpertisesData;
import java.util.Locale;
import java.util.Optional;
import java.util.UUID;
import net.minecraftforge.registries.ForgeRegistries;
import xyz.iwolfking.woldsvaults.models.MythicCharms;

/**
 * Roll tables, identify logic and piety rescaling for mythic god charms. Identification stores each
 * affix draw in NBT and the visible modifiers are materialized from those draws at current piety; a
 * draw below its piety threshold stays dormant until piety reaches it.
 */
public final class MythicCharmRolls {
    public static final String TEMPORAL_TOTAL_TAG = "woldsMythicTemporalTicks";
    public static final String TEMPORAL_REMAINING_TAG = "woldsMythicTemporalRemaining";
    public static final String TEMPORAL_VAULT_TAG = "woldsMythicTemporalVault";
    public static final String UNITS_TAG = "woldsMythicUnits";
    public static final String BLESSING_ID_TAG = "woldsMythicBlessingId";
    public static final String PINNED_TAG = "woldsMythicPinned";
    public static final String ROLLS_TAG = "woldsMythicRolls";
    public static final float LEGENDARY_MULTIPLIER = 1.5F;
    private static final int TEMPORAL_TICKS_PER_UNIT = 6 * 20;
    private static final int PREFIX_COUNT = 3;
    private static final int SUFFIX_COUNT = 3;
    private static final String OFFENSIVE_ABILITY_GROUP = "OFFENSIVE";

    private enum Kind {
        FLOAT, DOUBLE, INT, LEVEL, EFFECT, ABILITY_GROUP, TALENT, AVOIDANCE, TEMPORAL
    }

    private record Roll(String key, @Nullable VaultGearAttribute<?> attribute, float min, float max, float step,
                        Kind kind, String conflictGroup, String target) {
    }

    /** One identification draw: its affix slot, roll key, quality step and legendary flag. */
    public record StoredRoll(VaultGearModifier.AffixType slot, String key, int quality, boolean legendary) {
    }

    private MythicCharmRolls() {
    }

    private static Roll pct(VaultGearAttribute<Float> attribute, float min, float max, float step) {
        return new Roll(attribute.getRegistryName().toString(), attribute, min, max, step, Kind.FLOAT, "", "");
    }

    private static Roll pctDouble(VaultGearAttribute<Double> attribute, float min, float max, float step) {
        return new Roll(attribute.getRegistryName().toString(), attribute, min, max, step, Kind.DOUBLE, "", "");
    }

    private static Roll pctGrouped(VaultGearAttribute<Float> attribute, float min, float max, float step, String group) {
        return new Roll(attribute.getRegistryName().toString(), attribute, min, max, step, Kind.FLOAT, group, "");
    }

    private static Roll flatInt(VaultGearAttribute<Integer> attribute, float min, float max, float step) {
        return new Roll(attribute.getRegistryName().toString(), attribute, min, max, step, Kind.INT, "", "");
    }

    private static Roll level(VaultGearAttribute<Integer> attribute, float perUnit) {
        return new Roll(attribute.getRegistryName().toString(), attribute, perUnit, perUnit, 0.0F, Kind.LEVEL, "", "");
    }

    private static Roll effectLevel(String effectId, float perUnit) {
        return new Roll("effect:" + effectId, ModGearAttributes.EFFECT,
                perUnit, perUnit, 0.0F, Kind.EFFECT, "", effectId);
    }

    private static Roll abilityGroupLevel(float perUnit) {
        return new Roll("ability_group:" + OFFENSIVE_ABILITY_GROUP, ModGearAttributes.ABILITY_LEVEL,
                perUnit, perUnit, 0.0F, Kind.ABILITY_GROUP, "", OFFENSIVE_ABILITY_GROUP);
    }

    private static Roll talentLevel(String talentId, float perUnit, String group) {
        return new Roll("talent:" + talentId, ModGearAttributes.TALENT_LEVEL,
                perUnit, perUnit, 0.0F, Kind.TALENT, group, talentId);
    }

    private static Roll avoidance(float min, float max, float step) {
        return new Roll("effect_avoidance", ModGearAttributes.EFFECT_LIST_AVOIDANCE,
                min, max, step, Kind.AVOIDANCE, "", "");
    }

    private static Roll temporal() {
        return new Roll("temporal", null, 0.0F, 0.0F, 0.0F, Kind.TEMPORAL, "", "");
    }

    private static Roll multi(VaultGearAttribute<Float> attribute) {
        return pct(attribute, 0.0005F, 0.002F, 0.0001F);
    }

    private static List<Roll> implicits(VaultGod god) {
        return switch (god) {
            case IDONA -> List.of(
                    multi(xyz.iwolfking.woldsvaults.init.ModGearAttributes.ATTACK_DAMAGE_MULTIPLIER),
                    multi(xyz.iwolfking.woldsvaults.init.ModGearAttributes.ABILITY_POWER_MULTIPLIER),
                    temporal());
            case VELARA -> List.of(
                    multi(xyz.iwolfking.woldsvaults.init.ModGearAttributes.ARMOR_MULTIPLIER),
                    multi(xyz.iwolfking.woldsvaults.init.ModGearAttributes.HEALTH_MULTIPLIER),
                    temporal());
            case WENDARR -> List.of(
                    multi(xyz.iwolfking.woldsvaults.init.ModGearAttributes.MOVEMENT_SPEED_MULTIPLIER),
                    pct(ModGearAttributes.FRUIT_EFFECTIVENESS, 0.0075F, 0.015F, 0.0001F),
                    multi(xyz.iwolfking.woldsvaults.init.ModGearAttributes.AIR_MOVEMENT_SPEED_MULTIPLIER));
            case TENOS -> List.of(
                    multi(xyz.iwolfking.woldsvaults.init.ModGearAttributes.ITEM_QUANTITY_MULTIPLIER),
                    multi(xyz.iwolfking.woldsvaults.init.ModGearAttributes.ITEM_RARITY_MULTIPLIER),
                    temporal());
        };
    }

    private static List<Roll> prefixes(VaultGod god) {
        return switch (god) {
            case IDONA -> List.of(
                    pct(ModGearAttributes.DAMAGE_INCREASE, 0.01F, 0.02F, 0.0025F),
                    pct(ModGearAttributes.ABILITY_POWER_PERCENT, 0.01F, 0.02F, 0.0025F),
                    pct(ModGearAttributes.AREA_OF_EFFECT, 0.005F, 0.01F, 0.0025F),
                    pctDouble(ModGearAttributes.ATTACK_SPEED_PERCENT, 0.0025F, 0.005F, 0.0025F),
                    pct(ModGearAttributes.THORNS_DAMAGE_FLAT, 2.0F, 5.0F, 0.5F),
                    pct(ModGearAttributes.SOUL_QUANTITY, 0.04F, 0.08F, 0.01F));
            case VELARA -> List.of(
                    flatInt(ModGearAttributes.ARMOR, 0.4F, 0.8F, 0.2F),
                    pct(ModGearAttributes.HEALTH, 0.25F, 0.5F, 0.25F),
                    avoidance(0.001F, 0.002F, 0.00025F),
                    pct(ModGearAttributes.HEALING_EFFECTIVENESS, 0.01F, 0.015F, 0.0025F),
                    pctGrouped(ModGearAttributes.BLOCK, 0.002F, 0.004F, 0.001F, "velara_avoid"),
                    pctGrouped(xyz.iwolfking.woldsvaults.init.ModGearAttributes.DODGE_PERCENT, 0.001F, 0.002F, 0.0005F, "velara_avoid"));
            case WENDARR -> List.of(
                    pct(ModGearAttributes.COOLDOWN_REDUCTION, 0.009F, 0.018F, 0.003F),
                    pct(ModGearAttributes.EFFECT_DURATION, 0.0075F, 0.015F, 0.0025F),
                    pct(ModGearAttributes.MANA_REGEN_ADDITIVE_PERCENTILE, 0.02F, 0.03F, 0.005F),
                    pct(xyz.iwolfking.woldsvaults.init.ModGearAttributes.FRUIT_SAVER, 0.0002F, 0.0003F, 0.00005F));
            case TENOS -> List.of(
                    pct(ModGearAttributes.ITEM_QUANTITY, 0.02F, 0.03F, 0.005F),
                    pct(ModGearAttributes.ITEM_RARITY, 0.02F, 0.03F, 0.005F),
                    pct(ModGearAttributes.AREA_OF_EFFECT, 0.005F, 0.01F, 0.0025F),
                    pct(ModGearAttributes.MANA_REGEN_ADDITIVE_PERCENTILE, 0.02F, 0.03F, 0.005F),
                    pct(ModGearAttributes.MANA_ADDITIVE_PERCENTILE, 0.003F, 0.006F, 0.001F),
                    multi(xyz.iwolfking.woldsvaults.init.ModGearAttributes.TRAP_DISARM_MULTIPLIER));
        };
    }

    private static List<Roll> suffixes(VaultGod god) {
        return switch (god) {
            case IDONA -> List.of(
                    pct(ModGearAttributes.DAMAGE_DWELLER, 0.02F, 0.04F, 0.005F),
                    pct(ModGearAttributes.DAMAGE_ASSASSIN, 0.02F, 0.04F, 0.005F),
                    pct(ModGearAttributes.DAMAGE_CHAMPION, 0.02F, 0.04F, 0.005F),
                    pct(ModGearAttributes.DAMAGE_TANK, 0.02F, 0.04F, 0.005F),
                    pct(xyz.iwolfking.woldsvaults.init.ModGearAttributes.DAMAGE_BOSS, 0.001F, 0.002F, 0.00025F),
                    abilityGroupLevel(1.0F / 50.0F));
            case VELARA -> List.of(
                    effectLevel("minecraft:regeneration", 1.0F / 25.0F),
                    pct(ModGearAttributes.HEALTH_PERCENTILE, 0.003F, 0.006F, 0.001F),
                    pct(ModGearAttributes.ARMOR_PERCENTILE, 0.003F, 0.006F, 0.001F),
                    pct(ModGearAttributes.RESISTANCE, 0.002F, 0.004F, 0.001F),
                    pct(ModGearAttributes.LEECH, 0.0002F, 0.0004F, 0.0001F));
            case WENDARR -> List.of(
                    talentLevel("Quickening", 1.0F / 25.0F, "wendarr_talent"),
                    talentLevel("Ethereal", 1.0F / 25.0F, "wendarr_talent"),
                    pct(xyz.iwolfking.woldsvaults.init.ModGearAttributes.TEMPORAL_SHARD_DURATION, 0.001F, 0.002F, 0.0002F),
                    level(xyz.iwolfking.woldsvaults.init.ModGearAttributes.ADDITIONAL_STACKING_STACKS, 1.0F / 15.0F),
                    pct(ModGearAttributes.FRUIT_EFFECTIVENESS, 0.0025F, 0.005F, 0.0025F));
            case TENOS -> List.of(
                    effectLevel("minecraft:luck", 1.0F / 50.0F),
                    effectLevel("minecraft:haste", 1.0F / 50.0F),
                    effectLevel("minecraft:speed", 1.0F / 50.0F),
                    pct(xyz.iwolfking.woldsvaults.init.ModGearAttributes.ASPECT_OF_TREASURE_LITE, 0.001F, 0.002F, 0.00025F),
                    pct(xyz.iwolfking.woldsvaults.init.ModGearAttributes.OMEGA_CASCADING, 0.001F, 0.0025F, 0.0005F));
        };
    }

    private static List<ResourceLocation> temporalPool(VaultGod god) {
        return switch (god) {
            case IDONA -> List.of(
                    VaultMod.id("glued_mobs"), VaultMod.id("lunar"), VaultMod.id("overpower"),
                    VaultMod.id("soul_fest"), VaultMod.id("kill_nova"));
            case VELARA -> List.of(
                    VaultMod.id("ultimate_regeneration"), VaultMod.id("rock_solid"), VaultMod.id("kill_totem_wrath"));
            case TENOS -> List.of(
                    VaultMod.id("pylon_hunter"), VaultMod.id("loot_goblin"), VaultMod.id("door_hunter"));
            case WENDARR -> List.of();
        };
    }

    /** Identifies a mythic charm: binds a god, draws its affixes, materializes them at piety. */
    public static void initialize(ItemStack stack, @Nullable Player player) {
        initialize(stack, player, -1);
    }

    /** As above with a scale-unit override; an overridden charm is pinned and never rescales. */
    public static void initialize(ItemStack stack, @Nullable Player player, int unitsOverride) {
        Random random = new Random();
        VaultGearData data = VaultGearData.read(stack);
        VaultGod god = data.getFirstValue(ModGearAttributes.CHARM_VAULT_GOD)
                .orElseGet(() -> VaultGod.values()[random.nextInt(VaultGod.values().length)]);
        data.createOrReplaceAttributeValue(ModGearAttributes.CHARM_VAULT_GOD, god);
        data.setRarity(VaultGearRarity.valueOf("MYTHIC"));
        data.createOrReplaceAttributeValue(ModGearAttributes.GEAR_MODEL,
                MythicCharms.of(god).getId());
        data.write(stack);
        int units = unitsOverride >= 0 ? unitsOverride
                : (player != null ? GodPiety.scaleUnits(player, god) : 0);
        List<StoredRoll> rolls = new ArrayList<>();
        int implicitCount = 2 + (random.nextBoolean() ? 1 : 0);
        draw(implicits(god), implicitCount, VaultGearModifier.AffixType.IMPLICIT, god, rolls, random);
        draw(prefixes(god), PREFIX_COUNT, VaultGearModifier.AffixType.PREFIX, god, rolls, random);
        draw(suffixes(god), SUFFIX_COUNT, VaultGearModifier.AffixType.SUFFIX, god, rolls, random);
        applyLegendary(data, player, god, rolls, random);
        writeRolls(stack, rolls);
        stack.getOrCreateTag().putBoolean(PINNED_TAG, unitsOverride >= 0);
        stack.getOrCreateTag().putInt(TEMPORAL_TOTAL_TAG, 0);
        stack.getOrCreateTag().putInt(TEMPORAL_REMAINING_TAG, 0);
        materialize(stack, units);
        VaultUsesHelper.setUses(stack, 30);
    }

    /** Re-materializes at current piety. Identified, unpinned mythics only, and outside a vault. */
    public static void rescale(ItemStack stack, ServerPlayer player) {
        if (!MythicVaultCharmItem.isMythic(stack) || !VaultCharmItem.isIdentified(stack)
                || stack.getOrCreateTag().getBoolean(PINNED_TAG)
                || ServerVaults.get(player.getLevel()).isPresent()) {
            return;
        }
        VaultGod god = VaultCharmItem.getGod(stack).orElse(null);
        if (god == null) {
            return;
        }
        int units = GodPiety.scaleUnits(player, god);
        if (units == storedUnits(stack)) {
            return;
        }
        materialize(stack, units);
    }

    /** Refills the blessing clock the first time the charm is seen in a given vault. */
    public static void resetTemporalForVault(ItemStack stack, UUID vaultId) {
        CompoundTag tag = stack.getOrCreateTag();
        if (tag.getInt(TEMPORAL_TOTAL_TAG) <= 0) {
            return;
        }
        String stored = tag.getString(TEMPORAL_VAULT_TAG);
        if (stored.equals(vaultId.toString())) {
            return;
        }
        tag.putString(TEMPORAL_VAULT_TAG, vaultId.toString());
        tag.putInt(TEMPORAL_REMAINING_TAG, tag.getInt(TEMPORAL_TOTAL_TAG));
    }

    /** The charm's unclamped piety scale units; falls back to the base clamped reputation tag. */
    public static int storedUnits(ItemStack stack) {
        CompoundTag tag = stack.getTag();
        if (tag != null && tag.contains(UNITS_TAG, Tag.TAG_ANY_NUMERIC)) {
            return tag.getInt(UNITS_TAG);
        }
        return VaultCharmItem.getGodReputation(stack);
    }

    /** Per-10-piety hints, index-aligned with the affix group's materialized modifiers. */
    public static List<String> rollHints(ItemStack stack, VaultGearModifier.AffixType type) {
        VaultGod god = VaultCharmItem.getGod(stack).orElse(null);
        if (god == null) {
            return List.of();
        }
        List<String> hints = new ArrayList<>();
        int scale = storedUnits(stack) + 1;
        for (StoredRoll stored : readRolls(stack)) {
            if (stored.slot() != type) {
                continue;
            }
            if (stored.key().startsWith("temporal:")) {
                hints.add(" (+" + (TEMPORAL_TICKS_PER_UNIT / 20) + "s per " + GodPiety.PIETY_PER_UNIT + " Piety)");
                continue;
            }
            Roll roll = lookup(god, stored);
            if (roll == null || buildModifier(roll, stored, scale) == null) {
                continue;
            }
            hints.add(hintFor(roll, stored));
        }
        return hints;
    }

    private static String hintFor(Roll roll, StoredRoll stored) {
        float legendaryMultiplier = stored.legendary() ? LEGENDARY_MULTIPLIER : 1.0F;
        return switch (roll.kind()) {
            case FLOAT, DOUBLE, AVOIDANCE, INT -> " (+" + amount(roll, qualityValue(roll, stored.quality()) * legendaryMultiplier)
                    + " per " + GodPiety.PIETY_PER_UNIT + " Piety, rolls " + rollRange(roll) + ")";
            case LEVEL, EFFECT, ABILITY_GROUP, TALENT -> " (" + levelRate(roll, legendaryMultiplier) + ")";
            default -> "";
        };
    }

    /** A per-unit roll value as the tooltip prints it: a percent, or a flat amount for flat rolls. */
    private static String amount(Roll roll, float perUnit) {
        DecimalFormat format = new DecimalFormat("0.###");
        boolean flat = roll.kind() == Kind.INT
                || (roll.kind() == Kind.FLOAT && roll.attribute() == ModGearAttributes.THORNS_DAMAGE_FLAT);
        return flat ? format.format(perUnit) : format.format(perUnit * 100.0F) + "%";
    }

    /** The per-piety range a roll can draw, as the tooltip prints it. */
    private static String rollRange(Roll roll) {
        String low = amount(roll, roll.min());
        String high = amount(roll, roll.max());
        return "+" + (low.equals(high) ? low : low + " to " + high);
    }

    private static String levelRate(Roll roll, float legendaryMultiplier) {
        return "+1 per " + Math.round(GodPiety.PIETY_PER_UNIT / (roll.min() * legendaryMultiplier)) + " Piety";
    }

    /** One roll a mythic charm can draw: its name, its per-piety value range and its gear text color. */
    public record RollPreview(String name, String range, int color) {
    }

    /** Every roll a mythic charm of {@code god} can draw into {@code slot}, in table order. */
    public static List<RollPreview> previews(VaultGod god, VaultGearModifier.AffixType slot) {
        List<RollPreview> previews = new ArrayList<>();
        for (Roll roll : table(god, slot)) {
            String range = switch (roll.kind()) {
                case FLOAT, DOUBLE, AVOIDANCE, INT -> rollRange(roll) + " per " + GodPiety.PIETY_PER_UNIT + " Piety";
                case LEVEL, EFFECT, ABILITY_GROUP, TALENT -> levelRate(roll, 1.0F);
                case TEMPORAL -> "+" + (TEMPORAL_TICKS_PER_UNIT / 20) + "s per " + GodPiety.PIETY_PER_UNIT + " Piety";
            };
            VaultGearAttribute<?> attribute = roll.kind() == Kind.TEMPORAL ? ModGearAttributes.RANDOM_VAULT_GOD_MODIFIER
                    : roll.attribute();
            previews.add(new RollPreview(roll.kind() == Kind.TEMPORAL ? "Temporal blessing" : displayName(roll), range,
                    attribute.getReader().getRgbColor()));
        }
        return previews;
    }

    /** Stored draws that materialize to no modifier at the given units - shown as dormant. */
    public static List<String> dormantRollNames(ItemStack stack, int units) {
        VaultGod god = VaultCharmItem.getGod(stack).orElse(null);
        if (god == null) {
            return List.of();
        }
        List<String> names = new ArrayList<>();
        int scale = units + 1;
        for (StoredRoll stored : readRolls(stack)) {
            if (stored.key().startsWith("temporal:")) {
                continue;
            }
            Roll roll = lookup(god, stored);
            if (roll == null) {
                continue;
            }
            if (buildModifier(roll, stored, scale) == null) {
                names.add(displayName(roll));
            }
        }
        return names;
    }

    private static String displayName(Roll roll) {
        return switch (roll.kind()) {
            case EFFECT -> {
                MobEffect effect = resolveEffect(roll.target());
                yield (effect == null ? roll.target() : effect.getDisplayName().getString()) + " levels";
            }
            case ABILITY_GROUP -> "Offensive Ability levels";
            case TALENT -> roll.target() + " Talent levels";
            default -> roll.attribute() != null ? roll.attribute().getReader().getModifierName() : roll.key();
        };
    }

    private static void draw(List<Roll> table, int count, VaultGearModifier.AffixType slot, VaultGod god,
                             List<StoredRoll> out, Random random) {
        List<Roll> available = new ArrayList<>(table);
        Set<String> usedGroups = new HashSet<>();
        int drawn = 0;
        while (drawn < count && !available.isEmpty()) {
            Roll roll = available.remove(random.nextInt(available.size()));
            if (!roll.conflictGroup().isEmpty() && !usedGroups.add(roll.conflictGroup())) {
                continue;
            }
            if (roll.kind() == Kind.TEMPORAL) {
                List<ResourceLocation> pool = temporalPool(god);
                if (pool.isEmpty()) {
                    continue;
                }
                ResourceLocation modifierId = pool.get(random.nextInt(pool.size()));
                out.add(new StoredRoll(slot, "temporal:" + modifierId, 0, false));
            } else {
                out.add(new StoredRoll(slot, roll.key(), rollQuality(roll, random), false));
            }
            drawn++;
        }
        if (drawn < count) {
            WoldLogger.error("Mythic charm drew only {}/{} {} affixes; the {} roll table is too small.",
                    drawn, count, slot.name().toLowerCase(Locale.ROOT), god.getName());
        }
    }

    private static int rollQuality(Roll roll, Random random) {
        return random.nextInt(maxQuality(roll) + 1);
    }

    private static int maxQuality(Roll roll) {
        if (roll.step() <= 0.0F || roll.max() <= roll.min()) {
            return 0;
        }
        return Math.round((roll.max() - roll.min()) / roll.step());
    }

    /** Upgrades one prefix or suffix draw to a maxed legendary, on the base gear chance. */
    private static void applyLegendary(VaultGearData data, @Nullable Player player, VaultGod god,
                                       List<StoredRoll> rolls, Random random) {
        boolean forced = data.get(ModGearAttributes.IS_LEGENDARY,
                VaultGearAttributeTypeMerger.anyTrue());
        if (!forced) {
            boolean loot = data.getFirstValue(ModGearAttributes.IS_LOOT).orElse(false);
            float chance = ModConfigs.VAULT_GEAR_COMMON.getLegendaryModifierChance()
                    + legendaryExpertiseChance(player);
            if (!loot || random.nextFloat() >= chance) {
                return;
            }
        }
        List<Integer> eligible = new ArrayList<>();
        for (int i = 0; i < rolls.size(); i++) {
            VaultGearModifier.AffixType slot = rolls.get(i).slot();
            if (slot == VaultGearModifier.AffixType.PREFIX || slot == VaultGearModifier.AffixType.SUFFIX) {
                eligible.add(i);
            }
        }
        if (eligible.isEmpty()) {
            return;
        }
        int pick = eligible.get(random.nextInt(eligible.size()));
        StoredRoll chosen = rolls.get(pick);
        Roll roll = lookup(god, chosen);
        int quality = roll == null ? chosen.quality() : maxQuality(roll);
        rolls.set(pick, new StoredRoll(chosen.slot(), chosen.key(), quality, true));
    }

    private static float legendaryExpertiseChance(@Nullable Player player) {
        if (!(player instanceof ServerPlayer serverPlayer)) {
            return 0.0F;
        }
        float extra = 0.0F;
        ExpertiseTree expertises = PlayerExpertisesData
                .get(serverPlayer.getLevel()).getExpertises(serverPlayer);
        for (LegendaryExpertise expertise
                : expertises.getAll(LegendaryExpertise.class,
                Skill::isUnlocked)) {
            extra += expertise.getExtraLegendaryChance();
        }
        return extra;
    }

    private static float qualityValue(Roll roll, int quality) {
        return roll.min() + roll.step() * quality;
    }

    private static int thresholdValue(Roll roll, int scale, boolean legendary) {
        float perUnit = roll.min();
        float value = perUnit * scale;
        if (legendary) {
            value *= LEGENDARY_MULTIPLIER;
        }
        return (int) Math.floor(value);
    }

    /** Rebuilds every modifier from the stored draws at the given piety units, and settles the clock. */
    @SuppressWarnings({"unchecked", "rawtypes"})
    public static void materialize(ItemStack stack, int units) {
        VaultGearData data = VaultGearData.read(stack);
        VaultGod god = data.getFirstValue(ModGearAttributes.CHARM_VAULT_GOD).orElse(null);
        if (god == null) {
            return;
        }
        for (VaultGearModifier.AffixType type : new VaultGearModifier.AffixType[]{
                VaultGearModifier.AffixType.IMPLICIT, VaultGearModifier.AffixType.PREFIX, VaultGearModifier.AffixType.SUFFIX}) {
            new ArrayList<>(data.getModifiers(type)).forEach(data::removeModifier);
        }
        int scale = units + 1;
        int newTemporalTotal = 0;
        for (StoredRoll stored : readRolls(stack)) {
            if (stored.key().startsWith("temporal:")) {
                ResourceLocation modifierId = ResourceLocation.parse(stored.key().substring("temporal:".length()));
                int time = TEMPORAL_TICKS_PER_UNIT * scale;
                if (stored.legendary()) {
                    time = Math.round(time * LEGENDARY_MULTIPLIER);
                }
                newTemporalTotal = time;
                VaultGearModifier<RandomGodVaultModifierAttribute> temporal = new VaultGearModifier<>(
                        ModGearAttributes.RANDOM_VAULT_GOD_MODIFIER,
                        new RandomGodVaultModifierAttribute(modifierId, 1, time, god));
                if (stored.legendary()) {
                    temporal.addCategory(VaultGearModifier.AffixCategory.LEGENDARY);
                }
                data.addModifier(stored.slot(), temporal);
                continue;
            }
            Roll roll = lookup(god, stored);
            if (roll == null) {
                WoldLogger.error("Mythic charm stored roll {} no longer exists in the {} tables; dropping it.",
                        stored.key(), god.getName());
                continue;
            }
            VaultGearModifier<?> modifier = buildModifier(roll, stored, scale);
            if (modifier == null) {
                continue;
            }
            if (stored.legendary()) {
                modifier.addCategory(VaultGearModifier.AffixCategory.LEGENDARY);
            }
            data.addModifier(stored.slot(), modifier);
        }
        data.createOrReplaceAttributeValue(ModGearAttributes.PREFIXES, PREFIX_COUNT);
        data.createOrReplaceAttributeValue(ModGearAttributes.SUFFIXES, SUFFIX_COUNT);
        data.write(stack);
        CompoundTag tag = stack.getOrCreateTag();
        int oldTemporalTotal = tag.getInt(TEMPORAL_TOTAL_TAG);
        if (newTemporalTotal != oldTemporalTotal) {
            int remaining = tag.getInt(TEMPORAL_REMAINING_TAG) + (newTemporalTotal - oldTemporalTotal);
            tag.putInt(TEMPORAL_TOTAL_TAG, newTemporalTotal);
            tag.putInt(TEMPORAL_REMAINING_TAG, Math.max(0, Math.min(remaining, newTemporalTotal)));
        }
        tag.putInt(UNITS_TAG, units);
        VaultCharmItem.setGodReputation(stack, units);
    }

    @Nullable
    @SuppressWarnings({"unchecked", "rawtypes"})
    private static VaultGearModifier<?> buildModifier(Roll roll, StoredRoll stored, int scale) {
        float legendaryMultiplier = stored.legendary() ? LEGENDARY_MULTIPLIER : 1.0F;
        switch (roll.kind()) {
            case FLOAT: {
                float value = qualityValue(roll, stored.quality()) * scale * legendaryMultiplier;
                return new VaultGearModifier<>((VaultGearAttribute) roll.attribute(), value);
            }
            case DOUBLE: {
                double value = (double) qualityValue(roll, stored.quality()) * scale * legendaryMultiplier;
                return new VaultGearModifier<>((VaultGearAttribute) roll.attribute(), value);
            }
            case INT: {
                int value = Math.round(qualityValue(roll, stored.quality()) * scale * legendaryMultiplier);
                return value > 0 ? new VaultGearModifier<>((VaultGearAttribute) roll.attribute(), value) : null;
            }
            case LEVEL: {
                int value = thresholdValue(roll, scale, stored.legendary());
                return value > 0 ? new VaultGearModifier<>((VaultGearAttribute) roll.attribute(), value) : null;
            }
            case EFFECT: {
                int value = thresholdValue(roll, scale, stored.legendary());
                MobEffect effect = resolveEffect(roll.target());
                if (effect == null) {
                    WoldLogger.error("Mythic charm effect roll {} could not resolve its mob effect; dropping it.", roll.key());
                    return null;
                }
                return value > 0 ? new VaultGearModifier<>((VaultGearAttribute) roll.attribute(),
                        new EffectGearAttribute(effect, value)) : null;
            }
            case ABILITY_GROUP: {
                int value = thresholdValue(roll, scale, stored.legendary());
                return value > 0 ? new VaultGearModifier<>((VaultGearAttribute) roll.attribute(),
                        new AbilityLevelAttribute(roll.target(), value)) : null;
            }
            case TALENT: {
                int value = thresholdValue(roll, scale, stored.legendary());
                return value > 0 ? new VaultGearModifier<>((VaultGearAttribute) roll.attribute(),
                        new TalentLevelAttribute(roll.target(), value)) : null;
            }
            case AVOIDANCE: {
                float chance = qualityValue(roll, stored.quality()) * scale * legendaryMultiplier;
                List<MobEffect> badEffects = VelaraBadEffects.resolve();
                if (badEffects.isEmpty()) {
                    return null;
                }
                return new VaultGearModifier<>((VaultGearAttribute) roll.attribute(),
                        new EffectAvoidanceListGearAttribute(badEffects, VelaraBadEffects.KEY, chance));
            }
            default:
                return null;
        }
    }

    @Nullable
    private static MobEffect resolveEffect(String id) {
        return ForgeRegistries.MOB_EFFECTS.getValue(ResourceLocation.parse(id));
    }

    private static List<Roll> table(VaultGod god, VaultGearModifier.AffixType slot) {
        return switch (slot) {
            case IMPLICIT -> implicits(god);
            case PREFIX -> prefixes(god);
            case SUFFIX -> suffixes(god);
        };
    }

    @Nullable
    private static Roll lookup(VaultGod god, StoredRoll stored) {
        for (Roll roll : table(god, stored.slot())) {
            if (roll.key().equals(stored.key())) {
                return roll;
            }
        }
        return null;
    }

    /** True for a temporal blessing draw, whose key names the vault modifier it grants. */
    public static boolean isTemporal(String key) {
        return key.startsWith("temporal:");
    }

    /** True when a {@code god} charm can draw {@code key} into {@code slot}. */
    public static boolean knowsKey(VaultGod god, VaultGearModifier.AffixType slot, String key) {
        if (isTemporal(key)) {
            ResourceLocation id = ResourceLocation.tryParse(key.substring("temporal:".length()));
            return slot == VaultGearModifier.AffixType.IMPLICIT && id != null && temporalPool(god).contains(id)
                    && implicits(god).stream().anyMatch(roll -> roll.kind() == Kind.TEMPORAL);
        }
        return lookup(god, new StoredRoll(slot, key, 0, false)) != null;
    }

    /** The modifier one draw materializes to at {@code units}; empty when it is dormant, temporal or unknown. */
    public static Optional<VaultGearModifier<?>> materializeDraw(VaultGod god, StoredRoll draw, int units) {
        if (isTemporal(draw.key())) {
            return Optional.empty();
        }
        Roll roll = lookup(god, draw);
        return roll == null ? Optional.empty() : Optional.ofNullable(buildModifier(roll, draw, units + 1));
    }

    /**
     * Every way {@code draws} differ from what identifying a {@code god} mythic charm can produce: affix counts,
     * repeated keys or conflict groups, quality outside the roll range, and the legendary rule (one prefix or suffix,
     * at its top quality). Empty when an identification could roll exactly these draws.
     */
    public static List<String> legalityIssues(VaultGod god, List<StoredRoll> draws) {
        List<String> issues = new ArrayList<>();
        int implicits = 0;
        int prefixes = 0;
        int suffixes = 0;
        int legendaries = 0;
        Set<String> keys = new HashSet<>();
        Set<String> groups = new HashSet<>();
        for (StoredRoll draw : draws) {
            switch (draw.slot()) {
                case IMPLICIT -> implicits++;
                case PREFIX -> prefixes++;
                case SUFFIX -> suffixes++;
            }
            String slotKey = draw.slot().name() + "|" + (isTemporal(draw.key()) ? "temporal" : draw.key());
            if (!keys.add(slotKey)) {
                issues.add(draw.slot().name().toLowerCase(Locale.ROOT) + " " + draw.key()
                        + " is drawn twice; identification draws each roll once");
            }
            if (draw.legendary()) {
                legendaries++;
            }
            if (isTemporal(draw.key())) {
                if (draw.legendary()) {
                    issues.add("temporal " + draw.key() + " is legendary; only a prefix or suffix can be");
                }
                continue;
            }
            Roll roll = lookup(god, draw);
            if (roll == null) {
                continue;
            }
            if (!roll.conflictGroup().isEmpty() && !groups.add(draw.slot().name() + "|" + roll.conflictGroup())) {
                issues.add(draw.key() + " shares conflict group " + roll.conflictGroup() + " with another draw");
            }
            int max = maxQuality(roll);
            if (draw.quality() < 0 || draw.quality() > max) {
                issues.add(draw.key() + " quality " + draw.quality() + " is outside the roll range 0 to " + max);
            }
            if (draw.legendary() && draw.slot() == VaultGearModifier.AffixType.IMPLICIT) {
                issues.add("implicit " + draw.key() + " is legendary; only a prefix or suffix can be");
            } else if (draw.legendary() && draw.quality() != max) {
                issues.add("legendary " + draw.key() + " has quality " + draw.quality() + "; a legendary draw is at its top "
                        + "quality " + max);
            }
        }
        if (implicits < 2 || implicits > 3) {
            issues.add(implicits + " implicits; identification draws 2 or 3");
        }
        if (prefixes != Math.min(PREFIX_COUNT, prefixes(god).size())) {
            issues.add(prefixes + " prefixes; identification draws " + Math.min(PREFIX_COUNT, prefixes(god).size()));
        }
        if (suffixes != Math.min(SUFFIX_COUNT, suffixes(god).size())) {
            issues.add(suffixes + " suffixes; identification draws " + Math.min(SUFFIX_COUNT, suffixes(god).size()));
        }
        if (legendaries > 1) {
            issues.add(legendaries + " legendary draws; identification makes at most one");
        }
        return issues;
    }

    /** Stores {@code rolls} as the charm's identification draws, replacing any it had. */
    public static void writeRolls(ItemStack stack, List<StoredRoll> rolls) {
        ListTag list = new ListTag();
        for (StoredRoll roll : rolls) {
            CompoundTag entry = new CompoundTag();
            entry.putByte("s", (byte) roll.slot().ordinal());
            entry.putString("k", roll.key());
            entry.putInt("q", roll.quality());
            entry.putBoolean("l", roll.legendary());
            list.add(entry);
        }
        stack.getOrCreateTag().put(ROLLS_TAG, list);
    }

    /** The charm's stored identification draws, in order. */
    public static List<StoredRoll> readRolls(ItemStack stack) {
        CompoundTag tag = stack.getTag();
        if (tag == null || !tag.contains(ROLLS_TAG, Tag.TAG_LIST)) {
            return List.of();
        }
        List<StoredRoll> rolls = new ArrayList<>();
        ListTag list = tag.getList(ROLLS_TAG, Tag.TAG_COMPOUND);
        VaultGearModifier.AffixType[] slots = VaultGearModifier.AffixType.values();
        for (int i = 0; i < list.size(); i++) {
            CompoundTag entry = list.getCompound(i);
            int slot = entry.getByte("s");
            if (slot < 0 || slot >= slots.length) {
                continue;
            }
            rolls.add(new StoredRoll(slots[slot], entry.getString("k"), entry.getInt("q"), entry.getBoolean("l")));
        }
        return rolls;
    }
}
