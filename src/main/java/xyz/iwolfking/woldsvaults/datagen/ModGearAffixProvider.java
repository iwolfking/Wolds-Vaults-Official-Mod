package xyz.iwolfking.woldsvaults.datagen;

import com.google.gson.JsonParser;
import iskallia.vault.VaultMod;
import net.minecraft.data.DataGenerator;
import xyz.iwolfking.vhapi.api.datagen.AbstractGearAffixProvider;
import xyz.iwolfking.woldsvaults.WoldsVaults;
import xyz.iwolfking.woldsvaults.init.ModGearAttributes;

public class ModGearAffixProvider extends AbstractGearAffixProvider {
    public ModGearAffixProvider(DataGenerator generator) {
        super(generator, WoldsVaults.MOD_ID);
    }

    @Override
    public void registerConfigs() {
        add("wolds", b -> {
            addSwordAffixes(b);
            addAxeAffixes(b);
            addUniqueAffixes(b);
            addTridentAffixes(b);
            addBattlestaffAffixes(b);
            addRodAffixes(b);
            addScepterAffixes(b);
            addDaggerAffixes(b);
            addDaggerSubAffixes(b);
            addUnusualAffixes(b);
        });
        add("wolds_mythic", b -> {
            addAxeMythicAffixes(b);
            addBattlestaffMythicAffixes(b);
            addBootsMythicAffixes(b);
            addChestplateMythicAffixes(b);
            addDaggerMythicAffixes(b);
            addDaggerSubMythicAffixes(b);
            addFocusMythicAffixes(b);
            addHelmetMythicAffixes(b);
            addLeggingsMythicAffixes(b);
            addLootSackMythicAffixes(b);
            addMagnetMythicAffixes(b);
            addPlushieMythicAffixes(b);
            addRangMythicAffixes(b);
            addRodMythicAffixes(b);
            addScepterMythicAffixes(b);
            addShieldMythicAffixes(b);
            addSwordMythicAffixes(b);
            addTridentMythicAffixes(b);
            addWandMythicAffixes(b);
        });
    }

    private void addSwordAffixes(Builder b) {
        b
            .affix("base_weapon_type_cutlass", ModGearAttributes.WEAPON_TYPE, a -> a
                .value(v -> v.addProperty("value", "Cutlass"))
                .tags("weaponType"))
            .affix("base_weapon_type_rapier", ModGearAttributes.WEAPON_TYPE, a -> a
                .value(v -> v.addProperty("value", "Rapier"))
                .tags("weaponType"))
            .affix("base_weapon_type_sword", ModGearAttributes.WEAPON_TYPE, a -> a
                .value(v -> v.addProperty("value", "Sword"))
                .tags("weaponType"));
    }

    private void addAxeAffixes(Builder b) {
        b
            .affix("base_weapon_type_anchor", ModGearAttributes.WEAPON_TYPE, a -> a
                .value(v -> v.addProperty("value", "Anchor"))
                .tags("weaponType"))
            .affix("base_weapon_type_hammer", ModGearAttributes.WEAPON_TYPE, a -> a
                .value(v -> v.addProperty("value", "Hammer"))
                .tags("weaponType"))
            .affix("base_weapon_type_mace", ModGearAttributes.WEAPON_TYPE, a -> a
                .value(v -> v.addProperty("value", "Mace"))
                .tags("weaponType"))
            .affix("base_weapon_type_pickaxe", ModGearAttributes.WEAPON_TYPE, a -> a
                .value(v -> v.addProperty("value", "Pickaxe"))
                .tags("weaponType"))
            .affix("base_weapon_type_axe", ModGearAttributes.WEAPON_TYPE, a -> a
                .value(v -> v.addProperty("value", "Axe"))
                .tags("weaponType"));
    }

    private void addUniqueAffixes(Builder b) {
        b
            .affix("weapon_type_spear", ModGearAttributes.WEAPON_TYPE, a -> a
                .value(v -> v.addProperty("value", "Spear"))
                .tags("weaponType"))
            .affix("trident_damage_low", iskallia.vault.init.ModGearAttributes.ATTACK_DAMAGE, a -> a
                .curve(52.4837, 414.8218, 1.85, n -> n.step(1)))
            .affix("trident_damage", iskallia.vault.init.ModGearAttributes.ATTACK_DAMAGE, a -> a
                .curve(73.4771, 580.7505, 1.85, n -> n.step(1)))
            .affix("trident_loyalty_zeus", ModGearAttributes.TRIDENT_LOYALTY, a -> a
                .curve(1.5, 5, 0.65, n -> n.step(1).spread(0.289)))
            .affix("wolds_trident_loyalty", ModGearAttributes.TRIDENT_LOYALTY, a -> a
                .curve(1.5, 3.5, 0.55, n -> n.step(1).spread(0.225)))
            .affix("u_lucky_lucky_tm", iskallia.vault.init.ModGearAttributes.EFFECT, a -> a
                .value(v -> {
                    v.addProperty("effectKey", "minecraft:luck");
                    v.addProperty("amplifier", 1);
                }))
            .affix("u_cursed_unlucky", iskallia.vault.init.ModGearAttributes.EFFECT, a -> a
                .value(v -> {
                    v.addProperty("effectKey", "minecraft:unluck");
                    v.addProperty("amplifier", 1);
                }))
            .affix("mod_prime_amp_level", iskallia.vault.init.ModGearAttributes.TALENT_LEVEL, a -> a
                .value(v -> v.addProperty("talentKey", "Prime_Amplification"))
                .steps("levelChange", 0, 0, s -> s.band(0, 1, 2)))
            .affix("mod_empower_level", iskallia.vault.init.ModGearAttributes.ABILITY_LEVEL, a -> a
                .value(v -> v.addProperty("abilityKey", "Empower"))
                .steps("levelChange", 0, 0, s -> s.band(0, 1, 2)))
            .affix("mod_nova_level", iskallia.vault.init.ModGearAttributes.ABILITY_LEVEL, a -> a
                .value(v -> v.addProperty("abilityKey", "Nova"))
                .steps("levelChange", 0, 0, s -> s.band(0, 1, 2)))
            .affix("mod_javelin_base_level", iskallia.vault.init.ModGearAttributes.ABILITY_LEVEL, a -> a
                .value(v -> v.addProperty("abilityKey", "Javelin_Base"))
                .steps("levelChange", 0, 0, s -> s.band(0, 1, 2)))
            .affix("mod_implode_level", iskallia.vault.init.ModGearAttributes.ABILITY_LEVEL, a -> a
                .value(v -> v.addProperty("abilityKey", "Implode"))
                .steps("levelChange", 0, 0, s -> s.band(0, 1, 2)))
            .affix("mod_imploding_javelin", ModGearAttributes.IMPLODING_JAVELIN, a -> a
                .value(v -> v.addProperty("flag", true)))
            .affix("mod_dripping_lava", ModGearAttributes.DRIPPING_LAVA, a -> a
                .value(v -> v.addProperty("flag", true)))
            .affix("javelin_cooldown_increase", iskallia.vault.init.ModGearAttributes.ABILITY_COOLDOWN_PERCENT, a -> a
                .value(v -> v.addProperty("abilityKey", "Javelin_Base"))
                .range(12, 16, n -> n.step(0.5)))
            .affix("javelin_mana_cost", iskallia.vault.init.ModGearAttributes.ABILITY_MANACOST_PERCENT, a -> a
                .value(v -> v.addProperty("abilityKey", "Javelin_Base"))
                .range(1.5, 3, n -> n.step(0.01)))
            .affix("mod_hit_hearts_fork", iskallia.vault.init.ModGearAttributes.HIT_HEARTS, a -> a
                .curve(0.175, 0.625, 0.85, n -> n.step(0.01).spread(0.252)))
            .affix("mod_tank_damage_fork", iskallia.vault.init.ModGearAttributes.DAMAGE_TANK, a -> a
                .range(0.5, 1, n -> n.step(0.01)))
            .affix("mod_soul_quantity_fork", iskallia.vault.init.ModGearAttributes.SOUL_QUANTITY_PERCENTILE, a -> a
                .range(0.25, 0.25, n -> n.step(0)))
            .affix("windup_time_zeus", ModGearAttributes.TRIDENT_WINDUP, a -> a
                .curve(0.5, 0.625, 0.2, n -> n.step(0.01).spread(0.1)))
            .affix("second_judgement_zeus", ModGearAttributes.SECOND_JUDGEMENT, a -> a
                .curve(0.375, 0.625, 0.2, n -> n.step(0.01).spread(0.267)))
            .affix("mod_burning_hit_lava_chicken", ModGearAttributes.BURNING_HIT_CHANCE, a -> a
                .curve(0.09, 0.18, 0.55, n -> n.step(0.01)))
            .affix("channeling_chance_zeus", ModGearAttributes.CHANNELING_CHANCE, a -> a
                .curve(0.375, 0.875, 1.4, n -> n.step(0.01).spread(0.225)))
            .affix("mod_poison_nova_level", iskallia.vault.init.ModGearAttributes.ABILITY_LEVEL, a -> a
                .value(v -> v.addProperty("abilityKey", "Nova_Dot"))
                .steps("levelChange", 0, 0, s -> s.band(0, 1, 2).band(50, 3, 3).band(75, 4, 4)))
            .affix("shocking_hit_zeus", iskallia.vault.init.ModGearAttributes.SHOCKING_HIT_CHANCE, a -> a
                .range(0.25, 0.25, n -> n.step(0)))
            .affix("mod_effect_cloud_chance_unique", ModGearAttributes.INCREASED_EFFECT_CLOUD_CHANCE, a -> a
                .curve(0.015, 0.105, 1.25, n -> n.step(0.01).spread(0.221)))
            .affix("mod_diffuse_level", iskallia.vault.init.ModGearAttributes.ABILITY_LEVEL, a -> a
                .value(v -> v.addProperty("abilityKey", "Expunge_Base"))
                .steps("levelChange", 0, 0, s -> s.band(0, 1, 2).band(50, 3, 3).band(75, 4, 4)))
            .affix("mod_poison_trail", iskallia.vault.init.ModGearAttributes.EFFECT_TRAIL, a -> a
                .value(v -> v.addProperty("effectId", "minecraft:poison"))
                .curve(170, 270, 1.4, n -> n.step(20).container("durationTicks").spread(0.126)));
    }

    private void addTridentAffixes(Builder b) {
        b
            .affix("base_weapon_type_anchor_trident", ModGearAttributes.WEAPON_TYPE, a -> a
                .value(v -> v.addProperty("value", "Trident"))
                .tags("weaponType"))
            .affix("base_weapon_type_hammer_trident", ModGearAttributes.WEAPON_TYPE, a -> a
                .value(v -> v.addProperty("value", "Spear"))
                .tags("weaponType"));
    }

    private void addBattlestaffAffixes(Builder b) {
        b
            .affix("base_weapon_type_staff", ModGearAttributes.WEAPON_TYPE, a -> a
                .value(v -> v.addProperty("value", "Staff"))
                .tags("weaponType"))
            .affix("base_weapon_type_halberd", ModGearAttributes.WEAPON_TYPE, a -> a
                .value(v -> v.addProperty("value", "Halberd"))
                .tags("weaponType"))
            .affix("base_weapon_type_battlestaff", ModGearAttributes.WEAPON_TYPE, a -> a
                .value(v -> v.addProperty("value", "Battlestaff"))
                .tags("weaponType"))
            .affix("base_magic_burst_combo", ModGearAttributes.DAMAGE_BURST_COMBO, a -> a
                .value(v -> {
                    v.addProperty("scaledAttribute", VaultMod.sId("ability_power"));
                    v.addProperty("associatedEffect", "woldsvaults:magic_burst_combo");
                    v.addProperty("effectDuration", 80);
                })
                .curve(0.375, 0.825, 0.9, n -> n.step(0.01).container("damageMultiplier").spread(0.222))
                .range(4, 6, n -> n.step(1).container("requiredHits")))
            .affix("base_physical_burst_combo", ModGearAttributes.DAMAGE_BURST_COMBO, a -> a
                .value(v -> {
                    v.addProperty("scaledAttribute", VaultMod.sId("attack_damage"));
                    v.addProperty("associatedEffect", "woldsvaults:damage_burst_combo");
                    v.addProperty("effectDuration", 80);
                })
                .curve(0.275, 0.63, 0.9, n -> n.step(0.01).container("damageMultiplier").spread(0.209))
                .range(4, 6, n -> n.step(1).container("requiredHits")))
            .affix("base_mana_burst_combo", ModGearAttributes.DAMAGE_BURST_COMBO, a -> a
                .value(v -> {
                    v.addProperty("scaledAttribute", VaultMod.sId("mana_additive"));
                    v.addProperty("associatedEffect", "woldsvaults:mana_burst_combo");
                    v.addProperty("effectDuration", 80);
                })
                .curve(0.375, 1.25, 0.9, n -> n.step(0.01).container("damageMultiplier").spread(0.286))
                .range(4, 6, n -> n.step(1).container("requiredHits")))
            .affix("base_current_health_burst_combo", ModGearAttributes.HEALTH_SCALING_COMBO, a -> a
                .value(v -> {
                    v.addProperty("scalingType", "CURRENT_HEALTH");
                    v.addProperty("associatedEffect", "woldsvaults:health_burst_combo");
                    v.addProperty("effectDuration", 80);
                })
                .curve(0.06, 0.13, 0.95, n -> n.step(0.01).container("healthMultiplier"))
                .range(4, 6, n -> n.step(1).container("requiredHits")))
            .affix("base_max_health_burst_combo", ModGearAttributes.HEALTH_SCALING_COMBO, a -> a
                .value(v -> {
                    v.addProperty("scalingType", "MAX_HEALTH");
                    v.addProperty("associatedEffect", "woldsvaults:health_burst_combo");
                    v.addProperty("effectDuration", 80);
                })
                .curve(0.04, 0.085, 0.7, n -> n.step(0.01).container("healthMultiplier").spread(0.129))
                .range(4, 6, n -> n.step(1).container("requiredHits")))
            .affix("base_bleed_effect_combo", ModGearAttributes.EFFECT_COMBO, a -> a
                .value(v -> {
                    v.addProperty("effectId", VaultMod.sId("bleed"));
                    v.addProperty("associatedEffect", "woldsvaults:bleed_effect_combo");
                    v.addProperty("effectDuration", 80);
                })
                .curve(1, 3, 0.8, n -> n.step(1).container("amplifier").spread(0))
                .curve(80, 120, 0.8, n -> n.step(10).container("duration").spread(0))
                .range(4, 6, n -> n.step(1).container("requiredHits")))
            .affix("base_poison_effect_combo", ModGearAttributes.EFFECT_COMBO, a -> a
                .value(v -> {
                    v.addProperty("effectId", "minecraft:poison");
                    v.addProperty("associatedEffect", "woldsvaults:poison_effect_combo");
                    v.addProperty("effectDuration", 80);
                })
                .curve(2, 6.5, 0.9, n -> n.step(1).container("amplifier").spread(0.327))
                .curve(90, 140, 1, n -> n.step(10).container("duration").spread(0.115))
                .range(4, 6, n -> n.step(1).container("requiredHits")))
            .affix("base_wither_effect_combo", ModGearAttributes.EFFECT_COMBO, a -> a
                .value(v -> {
                    v.addProperty("effectId", "minecraft:wither");
                    v.addProperty("associatedEffect", "woldsvaults:wither_effect_combo");
                    v.addProperty("effectDuration", 80);
                })
                .curve(1.5, 3.5, 0.8, n -> n.step(1).container("amplifier").spread(0.225))
                .curve(90, 140, 1, n -> n.step(10).container("duration").spread(0.115))
                .range(4, 6, n -> n.step(1).container("requiredHits")))
            .affix("base_invoke_frost_nova", ModGearAttributes.INVOKE_ABILITY_COMBO, a -> a
                .value(v -> {
                    v.addProperty("abilityId", "Nova_Slow");
                    v.addProperty("associatedEffect", "woldsvaults:chilling_combo");
                    v.addProperty("effectDuration", 80);
                })
                .curve(2, 4.5, 0.6, n -> n.step(1).container("level").spread(0.251))
                .range(4, 6, n -> n.step(1).container("requiredHits")))
            .affix("base_invoke_expunge", ModGearAttributes.INVOKE_ABILITY_COMBO, a -> a
                .value(v -> {
                    v.addProperty("abilityId", "Expunge_Base");
                    v.addProperty("associatedEffect", "woldsvaults:diffuse_combo");
                    v.addProperty("effectDuration", 80);
                })
                .curve(1.5, 4, 1, n -> n.step(1).container("level").spread(0.178))
                .range(4, 6, n -> n.step(1).container("requiredHits")));
    }

    private void addRodAffixes(Builder b) {
        b
            .affix("wolds_base_durability", iskallia.vault.init.ModGearAttributes.DURABILITY, a -> a
                .curve(1146.511, 10070.1883, 2.1, n -> n.step(1)))
            .affix("wolds_base_attack_damage", iskallia.vault.init.ModGearAttributes.ATTACK_DAMAGE, a -> a
                .curve(45.7123, 361.3025, 1.85, n -> n.step(1)))
            .affix("wolds_mod_soul_chance", iskallia.vault.init.ModGearAttributes.SOUL_QUANTITY, a -> a
                .curve(0.1336, 0.9379, 0.45, n -> n.step(0.01).greater(1.769).legendary(2.506))
                .tags("focusSoulChance"))
            .affix("mod_double_hit_chance", iskallia.vault.init.ModGearAttributes.DOUBLE_HIT_CHANCE, a -> a
                .curve(0.12, 0.304, 0.95, n -> n.step(0.05)))
            .affix("mod_lucky_hit", iskallia.vault.init.ModGearAttributes.LUCKY_HIT_CHANCE, a -> a
                .range(0.0347, 0.1737, n -> n.step(0.01).greater(2.087).legendary(2.824))
                .tags("focusLuckyHitChance"))
            .affix("mod_on_hit_aoe", iskallia.vault.init.ModGearAttributes.ON_HIT_AOE, a -> a
                .curve(1, 3, 0.35, n -> n.step(1).spread(0).greater(1.333).legendary(1.667)))
            .affix("wolds_mod_on_hit_chain", iskallia.vault.init.ModGearAttributes.ON_HIT_CHAIN, a -> a
                .curve(1.2273, 6.1364, 1.35, n -> n.step(1).greater(1.267).legendary(1.667))
                .tags("focusChaining"))
            .affix("wolds_mod_durability", iskallia.vault.init.ModGearAttributes.DURABILITY, a -> a
                .curve(1092.5281, 3641.8817, 1.1, n -> n.step(1).greater(1.4).legendary(1.8))
                .tags("focusDurability"))
            .affix("wolds_mod_attack_damage", iskallia.vault.init.ModGearAttributes.ATTACK_DAMAGE, a -> a
                .curve(12.3916, 89.1999, 1.55, n -> n.step(0.5).greater(1.495).legendary(2.491))
                .tags("focusAttackDamage"))
            .affix("mod_hit_hearts", iskallia.vault.init.ModGearAttributes.HIT_HEARTS, a -> a
                .curve(0.0747, 0.28, 1.45, n -> n.step(0.01).greater(1.333).legendary(1.911))
                .tags("focusHitHearts"))
            .affix("wolds_mod_echoing_chance", ModGearAttributes.ECHOING_CHANCE, a -> a
                .curve(0.0559, 0.1988, 2.1, n -> n.step(0.01).greater(1.125).legendary(1.281))
                .tags("focusEchoingChance"));
    }

    private void addScepterAffixes(Builder b) {
        b
            .affix("base_weapon_type", ModGearAttributes.WEAPON_TYPE, a -> a
                .value(v -> v.addProperty("value", "Wand"))
                .tags("weaponType"))
            .affix("base_ability_power", iskallia.vault.init.ModGearAttributes.ABILITY_POWER, a -> a
                .curve(400.3764, 2936.779, 0.95, n -> n.step(0.5)))
            .affix("base_sparkles_type", ModGearAttributes.SCEPTER_SPARKLES, a -> a
                .value(v -> v.addProperty("flag", true)))
            .affix("base_beam_type", ModGearAttributes.SCEPTER_BEAM, a -> a
                .value(v -> v.addProperty("flag", true)))
            .affix("base_invoke_type_fireball", ModGearAttributes.SCEPTER_INVOKE, a -> a
                .value(v -> v.addProperty("abilityId", "Fireball_Base"))
                .curve(2.5, 9, 0.6, n -> n.step(1).container("level").spread(0.405))
                .curve(80, 65, 0.7, n -> n.step(10).container("chargeTicks").spread(0.278)))
            .affix("base_invoke_type_nova", ModGearAttributes.SCEPTER_INVOKE, a -> a
                .value(v -> v.addProperty("abilityId", "Nova_Base"))
                .curve(2.5, 9, 0.6, n -> n.step(1).container("level").spread(0.405))
                .curve(60, 55, 0.75, n -> n.step(10).container("chargeTicks").spread(0.348)))
            .affix("base_invoke_type_implode", ModGearAttributes.SCEPTER_INVOKE, a -> a
                .value(v -> v.addProperty("abilityId", "Mana_Shield_Implode"))
                .curve(2.5, 12.5, 0.6, n -> n.step(1).container("level").spread(0.317))
                .range(50, 80, n -> n.step(10).container("chargeTicks")))
            .affix("base_invoke_type_arcane_prism", ModGearAttributes.SCEPTER_INVOKE, a -> a
                .value(v -> v.addProperty("abilityId", "Arcane_Prism"))
                .curve(2.5, 9, 0.6, n -> n.step(1).container("level").spread(0.405))
                .curve(80, 65, 0.7, n -> n.step(10).container("chargeTicks").spread(0.278)))
            .affix("base_invoke_type_lightning_ball", ModGearAttributes.SCEPTER_INVOKE, a -> a
                .value(v -> v.addProperty("abilityId", "Chain_Lightning_Orbs"))
                .curve(2.5, 12.5, 0.6, n -> n.step(1).container("level").spread(0.317))
                .range(50, 80, n -> n.step(10).container("chargeTicks")))
            .affix("base_invoke_type_charged_bolts", ModGearAttributes.SCEPTER_INVOKE, a -> a
                .value(v -> v.addProperty("abilityId", "Chain_Lightning_Charged_Bolts"))
                .curve(2.5, 12.5, 0.6, n -> n.step(1).container("level").spread(0.317))
                .curve(55, 47.5, 0.7, n -> n.step(10).container("chargeTicks").spread(0.344)))
            .affix("base_invoke_type_necromancy", ModGearAttributes.SCEPTER_INVOKE, a -> a
                .value(v -> v.addProperty("abilityId", "Necromancy_Base"))
                .curve(2.5, 12.5, 0.6, n -> n.step(1).container("level").spread(0.317))
                .curve(55, 47.5, 0.7, n -> n.step(10).container("chargeTicks").spread(0.344)))
            .affix("base_magibash_type", ModGearAttributes.SCEPTER_MAGIBASH, a -> a
                .value(v -> v.addProperty("flag", true)))
            .affix("wolds_mod_ability_power", iskallia.vault.init.ModGearAttributes.ABILITY_POWER, a -> a
                .curve(95.5821, 688.038, 1.55, n -> n.step(0.5).greater(1.495).legendary(2.491))
                .tags("focusAP", "focusAbilityDamage"))
            .affix("mod_effect_radius", iskallia.vault.init.ModGearAttributes.AREA_OF_EFFECT, a -> a
                .curve(0.087, 0.143, 1.25, n -> n.step(0.01).spread(0.3).greater(2.043).legendary(2.565))
                .tags("focusEffectRadius"))
            .affix("mod_healing_effect", iskallia.vault.init.ModGearAttributes.HEALING_EFFECTIVENESS, a -> a
                .curve(0.1201, 0.1821, 1.2, n -> n.step(0.01).spread(0.3).greater(2.191).legendary(3))
                .tags("focusHealingEff"))
            .affix("mod_stun_chance", iskallia.vault.init.ModGearAttributes.ON_HIT_STUN, a -> a
                .curve(0.0316, 0.1152, 0.85, n -> n.step(0.01).greater(1.927).legendary(2.762))
                .tags("focusStun", "focusStunChance"))
            .affix("wolds_mod_effect_duration", iskallia.vault.init.ModGearAttributes.EFFECT_DURATION, a -> a
                .range(0.0418, 0.2789, n -> n.step(0.01).greater(2.217).legendary(3.087))
                .tags("focusDuration", "focusEffectDuration"))
            .affix("mod_ability_cooldown_skip", iskallia.vault.init.ModGearAttributes.ABILITY_COOLDOWN_SKIP_CHANCE, a -> a
                .curve(0.045, 0.18, 1.4, n -> n.step(0.01).spread(0.199).greater(1.278).legendary(1.556))
                .tags("focusAbilitySkip"))
            .affix("mod_hexing_chance", ModGearAttributes.HEXING_CHANCE, a -> a
                .curve(0.045, 0.18, 1.4, n -> n.step(0.01).spread(0.199).greater(1.278).legendary(1.556))
                .tags("focusHexingChance"))
            .affix("mod_fire_element", ModGearAttributes.FIRE_ELEMENT, a -> a
                .value(v -> v.addProperty("flag", true))
                .tags("focusElement"))
            .affix("mod_ice_element", ModGearAttributes.ICE_ELEMENT, a -> a
                .value(v -> v.addProperty("flag", true))
                .tags("focusElement"))
            .affix("mod_poison_element", ModGearAttributes.POISON_ELEMENT, a -> a
                .value(v -> v.addProperty("flag", true))
                .tags("focusElement"))
            .affix("mod_lightning_element", ModGearAttributes.LIGHTNING_ELEMENT, a -> a
                .value(v -> v.addProperty("flag", true))
                .tags("focusElement"));
    }

    private void addDaggerAffixes(Builder b) {
        b
            .affix("base_weapon_type_dagger", ModGearAttributes.WEAPON_TYPE, a -> a
                .value(v -> v.addProperty("value", "Dagger"))
                .tags("weaponType"))
            .affix("wolds_base_attack_damage_dagger", iskallia.vault.init.ModGearAttributes.ATTACK_DAMAGE, a -> a
                .curve(48.3752, 382.3492, 1.85, n -> n.step(1)))
            .affix("wolds_base_attack_speed", iskallia.vault.init.ModGearAttributes.ATTACK_SPEED, a -> a
                .curve(-2.05, -1.945, 0.2, n -> n.step(0.01).spread(0.024)))
            .affix("mod_lucky_hit_dagger", iskallia.vault.init.ModGearAttributes.LUCKY_HIT_CHANCE, a -> a
                .range(0.0284, 0.1421, n -> n.step(0.01).greater(2.087).legendary(2.824))
                .tags("focusLuckyHitChance"))
            .affix("mod_double_hit_chance_dagger", iskallia.vault.init.ModGearAttributes.DOUBLE_HIT_CHANCE, a -> a
                .curve(0.0814, 0.2063, 0.95, n -> n.step(0.05)));
    }

    private void addDaggerSubAffixes(Builder b) {
        b
            .affix("wolds_base_durability_dagger_sub", iskallia.vault.init.ModGearAttributes.DURABILITY, a -> a
                .curve(1130.2834, 9927.6555, 2.1, n -> n.step(1)))
            .affix("wolds_base_attack_damage_dagger_sub", iskallia.vault.init.ModGearAttributes.ATTACK_DAMAGE, a -> a
                .curve(29.2914, 231.5142, 1.85, n -> n.step(1)))
            .affix("mod_chaining", iskallia.vault.init.ModGearAttributes.ON_HIT_CHAIN, a -> a
                .curve(1, 3, 0.65, n -> n.step(1).spread(0).greater(1.333).legendary(1.667)))
            .affix("mod_reaving", ModGearAttributes.REAVING_DAMAGE, a -> a
                .curve(0.13, 0.265, 0.45, n -> n.step(0.01).greater(1.245).legendary(1.66)))
            .affix("wolds_mod_durability_dagger_sub", iskallia.vault.init.ModGearAttributes.DURABILITY, a -> a
                .curve(1709.9098, 5699.8892, 1.1, n -> n.step(1).greater(1.4).legendary(1.8))
                .tags("focusDurability"))
            .affix("mod_lucky_hit_dagger_sub", iskallia.vault.init.ModGearAttributes.LUCKY_HIT_CHANCE, a -> a
                .range(0.0274, 0.1368, n -> n.step(0.01).greater(2.087).legendary(2.824))
                .tags("focusLuckyHitChance"));
    }

    private void addUnusualAffixes(Builder b) {
        b
            .affix("mod_movement_speed_unusual", VaultMod.id("movement_speed"), a -> a
                .curve(0.04, 0.18, 1.05, n -> n.step(0.01).spread(0.235))
                .tags("noLegendary"))
            .affix("mod_copiously_unusual", VaultMod.id("copiously"), a -> a
                .curve(0.06, 0.18, 0.8, n -> n.step(0.01))
                .tags("noLegendary"))
            .affix("mod_kinetic_immunity_unusual", VaultMod.id("kinetic_immunity"), a -> a
                .value(v -> v.addProperty("flag", true))
                .tags("noLegendary"))
            .affix("mod_dura_reduction_unusual", VaultMod.id("durability_wear_reduction"), a -> a
                .curve(0.075, 0.455, 0.95, n -> n.step(0.01).spread(0.205))
                .tags("noLegendary"))
            .affix("mod_lucky_hit_unusual", iskallia.vault.init.ModGearAttributes.LUCKY_HIT_CHANCE, a -> a
                .curve(0.025, 0.08, 1.15, n -> n.step(0.01).spread(0.308))
                .tags("noLegendary"))
            .affix("mod_reaving_damage_unusual", VaultMod.id("reaving_damage"), a -> a
                .curve(0.065, 0.21, 0.55, n -> n.step(0.01).spread(0.184))
                .tags("noLegendary"))
            .affix("mod_on_hit_aoe_unusual", iskallia.vault.init.ModGearAttributes.ON_HIT_AOE, a -> a
                .curve(2, 4, 0.95, n -> n.step(1).spread(0))
                .tags("noLegendary"))
            .affix("mod_resistance_unusual", VaultMod.id("resistance"), a -> a
                .curve(0.03, 0.095, 0.75, n -> n.step(0.01))
                .tags("noLegendary"))
            .affix("mod_damage_increase_unusual", VaultMod.id("damage_increase"), a -> a
                .curve(0.06, 0.28, 0.9, n -> n.step(0.01).spread(0.17))
                .tags("noLegendary"))
            .affix("mod_leech_unusual", VaultMod.id("leech"), a -> a
                .curve(0.015, 0.0325, 2.35, n -> n.step(0.01).spread(0.203))
                .tags("noLegendary"))
            .affix("mod_crit_mit_unusual", VaultMod.id("critical_hit_mitigation"), a -> a
                .curve(0.075, 0.23, 0.45, n -> n.step(0.01).spread(0.237))
                .tags("noLegendary"))
            .affix("mod_mana_additive_unusual", VaultMod.id("mana_additive"), a -> a
                .curve(15, 55.5, 1, n -> n.step(1))
                .tags("noLegendary"))
            .affix("mod_mana_regen_unusual", VaultMod.id("mana_regen"), a -> a
                .curve(0.075, 0.45, 0.95, n -> n.step(0.01))
                .tags("noLegendary"))
            .affix("mod_cooldown_unusual", iskallia.vault.init.ModGearAttributes.COOLDOWN_REDUCTION, a -> a
                .curve(0.045, 0.19, 0.75, n -> n.step(0.01))
                .tags("noLegendary"))
            .affix("mod_effect_cloud_chance", ModGearAttributes.INCREASED_EFFECT_CLOUD_CHANCE, a -> a
                .curve(0.015, 0.035, 1.3, n -> n.step(0.01).spread(0.225))
                .tags("noLegendary"))
            .affix("mod_effect_duration_unusual", iskallia.vault.init.ModGearAttributes.EFFECT_DURATION, a -> a
                .curve(0.04, 0.19, 1.35, n -> n.step(0.01).spread(0.114))
                .tags("noLegendary"))
            .affix("mod_effect_radius_unusual", iskallia.vault.init.ModGearAttributes.AREA_OF_EFFECT, a -> a
                .curve(0.05, 0.185, 1.05, n -> n.step(0.01).spread(0.195))
                .tags("noLegendary"))
            .affix("mod_knockback_resistance_unusual", VaultMod.id("knockback_resistance"), a -> a
                .curve(0.075, 0.275, 0.65, n -> n.step(0.01))
                .tags("noLegendary"))
            .affix("mod_ability_increase_unusual", iskallia.vault.init.ModGearAttributes.ABILITY_POWER_PERCENT, a -> a
                .curve(0.04, 0.125, 0.55, n -> n.step(0.01).spread(0.217))
                .tags("noLegendary"))
            .affix("mod_health_eff_unusual", iskallia.vault.init.ModGearAttributes.HEALING_EFFECTIVENESS, a -> a
                .curve(0.06, 0.185, 0.55, n -> n.step(0.01))
                .tags("noLegendary"))
            .affix("mod_hexing_chance_unusual", VaultMod.id("hexing_chance"), a -> a
                .curve(0.03, 0.115, 1.35, n -> n.step(0.01))
                .tags("noLegendary"))
            .affix("mod_ability_power_unusual", iskallia.vault.init.ModGearAttributes.ABILITY_POWER, a -> a
                .curve(75.1, 1113.4, 1.15, n -> n.step(1).spread(0.124))
                .tags("noLegendary"))
            .affix("mod_chaining_unusual", iskallia.vault.init.ModGearAttributes.ON_HIT_CHAIN, a -> a
                .curve(1.5, 3.5, 0.95, n -> n.step(1).spread(0.225))
                .tags("noLegendary"))
            .affix("mod_dodge_chance_unusual", VaultMod.id("dodge_percent"), a -> a
                .curve(0.03, 0.075, 4, n -> n.step(0.01).spread(0.5))
                .tags("noLegendary"))
            .affix("mod_item_quantity_unusual", VaultMod.id("item_quantity"), a -> a
                .curve(0.045, 0.22, 0.65, n -> n.step(0.01).spread(0.224))
                .tags("noLegendary"))
            .affix("mod_item_rarity_unusual", VaultMod.id("item_rarity"), a -> a
                .curve(0.045, 0.22, 0.65, n -> n.step(0.01).spread(0.224))
                .tags("noLegendary"))
            .affix("mod_trap_disarming_unusual", VaultMod.id("trap_disarming"), a -> a
                .curve(0.06, 0.18, 0.8, n -> n.step(0.01))
                .tags("noLegendary"))
            .affix("mod_reach_unusual", VaultMod.id("reach"), a -> a
                .curve(0.2, 1.23, 0.75, n -> n.step(0.01).spread(0.24))
                .tags("noLegendary"));
    }

    private void addAxeMythicAffixes(Builder b) {
        b
            .affix("base_durability_mythic", iskallia.vault.init.ModGearAttributes.DURABILITY, a -> a
                .curve(7266.1073, 18000, 0.9, n -> n.step(1))
                .tags("resilientFocusTarget"))
            .affix("base_divine_mythic", ModGearAttributes.DIVINE, a -> a
                .value(v -> v.addProperty("flag", true)))
            .affix("base_no_divine_mythic", ModGearAttributes.DIVINE, a -> a
                .value(v -> v.addProperty("flag", false)))
            .affix("base_weapon_type_anchor_mythic", ModGearAttributes.WEAPON_TYPE, a -> a
                .value(v -> v.addProperty("value", "Anchor"))
                .tags("weaponType"))
            .affix("base_weapon_type_hammer_mythic", ModGearAttributes.WEAPON_TYPE, a -> a
                .value(v -> v.addProperty("value", "Hammer"))
                .tags("weaponType"))
            .affix("base_weapon_type_mace_mythic", ModGearAttributes.WEAPON_TYPE, a -> a
                .value(v -> v.addProperty("value", "Mace"))
                .tags("weaponType"))
            .affix("base_weapon_type_pickaxe_mythic", ModGearAttributes.WEAPON_TYPE, a -> a
                .value(v -> v.addProperty("value", "Pickaxe"))
                .tags("weaponType"))
            .affix("base_weapon_type_axe_mythic", ModGearAttributes.WEAPON_TYPE, a -> a
                .value(v -> v.addProperty("value", "Axe"))
                .tags("weaponType"))
            .affix("base_attack_damage_mythic", iskallia.vault.init.ModGearAttributes.ATTACK_DAMAGE, a -> a
                .curve(96.22, 760.5066, 1.85, n -> n.step(1)))
            .affix("base_attack_speed_mythic", iskallia.vault.init.ModGearAttributes.ATTACK_SPEED, a -> a
                .range(-2.9, -2.7, n -> n.step(0.01)))
            .affix("base_double_hit_chance_mythic", iskallia.vault.init.ModGearAttributes.DOUBLE_HIT_CHANCE, a -> a
                .curve(0.1, 0.35, 0.65, n -> n.step(0.05).spread(0.198).greater(1.286).legendary(1.643)))
            .affix("mod_lucky_hit_chance_mythic", iskallia.vault.init.ModGearAttributes.LUCKY_HIT_CHANCE, a -> a
                .range(0.0229, 0.1147, n -> n.step(0.01).greater(2.087).legendary(2.824))
                .tags("focusLuckyHitChance"))
            .affix("mod_reaving_damage_mythic", VaultMod.id("reaving_damage"), a -> a
                .range(0.2, 0.35, n -> n.step(0.01).greater(1.364).legendary(1.818))
                .tags("focusReavingDamage"))
            .affix("mod_on_hit_aoe_mythic", iskallia.vault.init.ModGearAttributes.ON_HIT_AOE, a -> a
                .range(4, 6, n -> n.step(1).greater(1.3).legendary(1.5)))
            .affix("mod_on_hit_chain_mythic", iskallia.vault.init.ModGearAttributes.ON_HIT_CHAIN, a -> a
                .curve(1.7727, 8.8636, 1.35, n -> n.step(1).greater(1.267).legendary(1.667))
                .tags("focusChaining"))
            .affix("mod_damage_illagers_mythic", VaultMod.id("damage_illagers"), a -> a
                .range(0.75, 1.25, n -> n.step(0.01).greater(1.6).legendary(2.1))
                .tags("focusDamageIllager"))
            .affix("mod_damage_spiders_mythic", VaultMod.id("damage_spiders"), a -> a
                .range(0.75, 1.25, n -> n.step(0.01).greater(1.6).legendary(2.1))
                .tags("focusDamageSpiders", "noLegendary"))
            .affix("mod_damage_undead_mythic", VaultMod.id("damage_undead"), a -> a
                .range(0.75, 1.25, n -> n.step(0.01).greater(1.6).legendary(2.1))
                .tags("focusDamageUndead", "noLegendary"))
            .affix("mod_damage_nether_mythic", VaultMod.id("damage_nether"), a -> a
                .range(0.75, 1.25, n -> n.step(0.01).greater(1.6).legendary(2.1))
                .tags("focusDamageNether", "noLegendary"))
            .affix("mod_damage_champion_mythic", iskallia.vault.init.ModGearAttributes.DAMAGE_CHAMPION, a -> a
                .curve(1.6818, 5.924, 1.5, n -> n.step(0.01).greater(1.437).legendary(1.841))
                .tags("focusDamageChampion"))
            .affix("mod_damage_dungeon_mythic", iskallia.vault.init.ModGearAttributes.DAMAGE_DUNGEON, a -> a
                .curve(1.6818, 5.924, 1.5, n -> n.step(0.01).greater(1.437).legendary(1.841))
                .tags("focusDamageDungeon"))
            .affix("mod_damage_assassin_mythic", iskallia.vault.init.ModGearAttributes.DAMAGE_ASSASSIN, a -> a
                .curve(1.6818, 5.924, 1.5, n -> n.step(0.01).greater(1.437).legendary(1.841))
                .tags("focusDamageAssassin"))
            .affix("mod_damage_horde_mythic", iskallia.vault.init.ModGearAttributes.DAMAGE_HORDE, a -> a
                .curve(1.6818, 5.924, 1.5, n -> n.step(0.01).greater(1.437).legendary(1.841))
                .tags("focusDamageHorde"))
            .affix("mod_damage_tank_mythic", iskallia.vault.init.ModGearAttributes.DAMAGE_TANK, a -> a
                .curve(1.6818, 5.924, 1.5, n -> n.step(0.01).greater(1.437).legendary(1.841))
                .tags("focusDamageTank"))
            .affix("mod_damage_dweller_mythic", iskallia.vault.init.ModGearAttributes.DAMAGE_DWELLER, a -> a
                .curve(1.6818, 5.924, 1.5, n -> n.step(0.01).greater(1.437).legendary(1.841))
                .tags("focusDamageDweller"))
            .affix("hithearts_mythic", iskallia.vault.init.ModGearAttributes.HIT_HEARTS, a -> a
                .curve(0.06, 0.225, 0.85, n -> n.step(0.01).greater(1.333).legendary(1.911))
                .tags("focusHitHearts"))
            .affix("mod_attack_damage_mythic", iskallia.vault.init.ModGearAttributes.ATTACK_DAMAGE, a -> a
                .curve(24.4205, 175.7881, 1.55, n -> n.step(0.5).greater(1.495).legendary(2.491))
                .tags("focusAttackDamage"))
            .affix("mod_bleed_cloud_mythic", iskallia.vault.init.ModGearAttributes.EFFECT_CLOUD, a -> a
                .value(v -> {
                    v.addProperty("tooltipDisplayName", "Bleed IV");
                    v.addProperty("potion", "minecraft:empty");
                    v.add("additionalEffects", JsonParser.parseString("[{\"effect\": \"the_vault:bleed\", \"duration\": 40, \"amplifier\": 3, \"showParticles\": true, \"showIcon\": true}]"));
                    v.addProperty("duration", 160);
                    v.addProperty("radius", 5.0);
                    v.addProperty("color", 3080192);
                    v.addProperty("affectsOwner", false);
                    v.addProperty("triggerChance", 0.02);
                })
                .tags("focusBleedingCloud"))
            .affix("mod_healing_cloud_mythic", iskallia.vault.init.ModGearAttributes.EFFECT_CLOUD, a -> a
                .value(v -> {
                    v.addProperty("tooltipDisplayName", "Healing IV");
                    v.addProperty("potion", "minecraft:empty");
                    v.add("additionalEffects", JsonParser.parseString("[{\"effect\": \"minecraft:instant_health\", \"duration\": 20, \"amplifier\": 3, \"showParticles\": true, \"showIcon\": true}]"));
                    v.addProperty("duration", 160);
                    v.addProperty("radius", 5.0);
                    v.addProperty("color", 16150747);
                    v.addProperty("affectsOwner", true);
                    v.addProperty("triggerChance", 0.02);
                })
                .tags("focusHealingCloud"))
            .affix("mod_poison_cloud_mythic", iskallia.vault.init.ModGearAttributes.EFFECT_CLOUD, a -> a
                .value(v -> {
                    v.addProperty("tooltipDisplayName", "Poison IV");
                    v.addProperty("potion", "minecraft:empty");
                    v.add("additionalEffects", JsonParser.parseString("[{\"effect\": \"minecraft:poison\", \"duration\": 60, \"amplifier\": 9, \"showParticles\": true, \"showIcon\": true}]"));
                    v.addProperty("duration", 200);
                    v.addProperty("radius", 4.0);
                    v.addProperty("color", 4236591);
                    v.addProperty("affectsOwner", false);
                    v.addProperty("triggerChance", 0.05);
                })
                .tags("focusPoisonCloud"))
            .affix("mod_slowness_cloud_mythic", iskallia.vault.init.ModGearAttributes.EFFECT_CLOUD, a -> a
                .value(v -> {
                    v.addProperty("tooltipDisplayName", "Slowness IV");
                    v.addProperty("potion", "minecraft:empty");
                    v.add("additionalEffects", JsonParser.parseString("[{\"effect\": \"minecraft:slowness\", \"duration\": 140, \"amplifier\": 3, \"showParticles\": true, \"showIcon\": true}]"));
                    v.addProperty("duration", 200);
                    v.addProperty("radius", 4.0);
                    v.addProperty("color", 7400423);
                    v.addProperty("affectsOwner", false);
                    v.addProperty("triggerChance", 0.05);
                })
                .tags("focusSlownessCloud"))
            .affix("mod_fear_cloud_mythic", iskallia.vault.init.ModGearAttributes.EFFECT_CLOUD, a -> a
                .value(v -> {
                    v.addProperty("tooltipDisplayName", "Fear IV");
                    v.addProperty("potion", "minecraft:empty");
                    v.add("additionalEffects", JsonParser.parseString("[{\"effect\": \"the_vault:taunt_repel_mob\", \"duration\": 120, \"amplifier\": 0, \"showParticles\": true, \"showIcon\": true}]"));
                    v.addProperty("duration", 260);
                    v.addProperty("radius", 4.0);
                    v.addProperty("color", 2818160);
                    v.addProperty("affectsOwner", false);
                    v.addProperty("triggerChance", 0.05);
                })
                .tags("focusFearCloud"))
            .affix("mod_chilling_cloud_mythic", iskallia.vault.init.ModGearAttributes.EFFECT_CLOUD, a -> a
                .value(v -> {
                    v.addProperty("tooltipDisplayName", "Chilling IV");
                    v.addProperty("potion", "minecraft:empty");
                    v.add("additionalEffects", JsonParser.parseString("[{\"effect\": \"the_vault:chilled\", \"duration\": 140, \"amplifier\": 0, \"showParticles\": true, \"showIcon\": true}]"));
                    v.addProperty("duration", 240);
                    v.addProperty("radius", 4.0);
                    v.addProperty("color", 3138042);
                    v.addProperty("affectsOwner", false);
                    v.addProperty("triggerChance", 0.05);
                })
                .tags("focusChillingCloud"))
            .affix("mod_echoing_chance_mythic", ModGearAttributes.ECHOING_CHANCE, a -> a
                .curve(0.0522, 0.1855, 2.1, n -> n.step(0.01).greater(1.125).legendary(1.281))
                .tags("focusEchoingChance"));
    }

    private void addBattlestaffMythicAffixes(Builder b) {
        b
            .affix("base_durability_battlestaff_mythic", iskallia.vault.init.ModGearAttributes.DURABILITY, a -> a
                .curve(9696.5003, 24020.7027, 0.9, n -> n.step(1))
                .tags("resilientFocusTarget"))
            .affix("base_weapon_type_staff_mythic", ModGearAttributes.WEAPON_TYPE, a -> a
                .value(v -> v.addProperty("value", "Staff"))
                .tags("weaponType"))
            .affix("base_weapon_type_halberd_mythic", ModGearAttributes.WEAPON_TYPE, a -> a
                .value(v -> v.addProperty("value", "Halberd"))
                .tags("weaponType"))
            .affix("base_weapon_type_battlestaff_mythic", ModGearAttributes.WEAPON_TYPE, a -> a
                .value(v -> v.addProperty("value", "Battlestaff"))
                .tags("weaponType"))
            .affix("base_attack_damage_battlestaff_mythic", iskallia.vault.init.ModGearAttributes.ATTACK_DAMAGE, a -> a
                .curve(38.488, 304.2026, 1.85, n -> n.step(1)))
            .affix("base_ap_mythic", iskallia.vault.init.ModGearAttributes.ABILITY_POWER, a -> a
                .curve(261.1151, 1915.2907, 0.95, n -> n.step(0.5)))
            .affix("mod_lucky_hit_chance_implicit_mythic", iskallia.vault.init.ModGearAttributes.LUCKY_HIT_CHANCE, a -> a
                .range(0.0187, 0.0932, n -> n.step(0.01).greater(2.087).legendary(2.824))
                .tags("focusLuckyHitChance"))
            .affix("mod_mana_regen_mythic", iskallia.vault.init.ModGearAttributes.MANA_REGEN_ADDITIVE_PERCENTILE, a -> a
                .curve(0.4144, 1.0428, 1.65, n -> n.step(0.01).spread(0.325).greater(1.662).legendary(2.325))
                .tags("focusManaRegen"))
            .affix("mod_resistance_mythic", VaultMod.id("resistance"), a -> a
                .range(0.17, 0.24, n -> n.step(0.01)))
            .affix("base_attack_speed_battlestaff_mythic", iskallia.vault.init.ModGearAttributes.ATTACK_SPEED, a -> a
                .range(-1.93, -1.8, n -> n.step(0.01)))
            .affix("base_magic_burst_combo_mythic", ModGearAttributes.DAMAGE_BURST_COMBO, a -> a
                .value(v -> {
                    v.addProperty("scaledAttribute", VaultMod.sId("ability_power"));
                    v.addProperty("associatedEffect", "woldsvaults:magic_burst_combo");
                    v.addProperty("effectDuration", 80);
                })
                .range(0.8, 1.25, n -> n.step(0.01).container("damageMultiplier"))
                .range(4, 6, n -> n.step(1).container("requiredHits")))
            .affix("base_physical_burst_combo_mythic", ModGearAttributes.DAMAGE_BURST_COMBO, a -> a
                .value(v -> {
                    v.addProperty("scaledAttribute", VaultMod.sId("attack_damage"));
                    v.addProperty("associatedEffect", "woldsvaults:damage_burst_combo");
                    v.addProperty("effectDuration", 80);
                })
                .range(0.76, 1, n -> n.step(0.01).container("damageMultiplier"))
                .range(4, 6, n -> n.step(1).container("requiredHits")))
            .affix("base_mana_burst_combo_mythic", ModGearAttributes.DAMAGE_BURST_COMBO, a -> a
                .value(v -> {
                    v.addProperty("scaledAttribute", VaultMod.sId("mana_additive"));
                    v.addProperty("associatedEffect", "woldsvaults:mana_burst_combo");
                    v.addProperty("effectDuration", 80);
                })
                .range(1.51, 2, n -> n.step(0.01).container("damageMultiplier"))
                .range(4, 6, n -> n.step(1).container("requiredHits")))
            .affix("base_current_health_burst_combo_mythic", ModGearAttributes.HEALTH_SCALING_COMBO, a -> a
                .value(v -> {
                    v.addProperty("scalingType", "CURRENT_HEALTH");
                    v.addProperty("associatedEffect", "woldsvaults:health_burst_combo");
                    v.addProperty("effectDuration", 80);
                })
                .range(0.13, 0.18, n -> n.step(0.01).container("healthMultiplier"))
                .range(4, 6, n -> n.step(1).container("requiredHits")))
            .affix("base_max_health_burst_combo_mythic", ModGearAttributes.HEALTH_SCALING_COMBO, a -> a
                .value(v -> {
                    v.addProperty("scalingType", "MAX_HEALTH");
                    v.addProperty("associatedEffect", "woldsvaults:health_burst_combo");
                    v.addProperty("effectDuration", 80);
                })
                .range(0.09, 0.1, n -> n.step(0.01).container("healthMultiplier"))
                .range(4, 6, n -> n.step(1).container("requiredHits")))
            .affix("base_bleed_effect_combo_mythic", ModGearAttributes.EFFECT_COMBO, a -> a
                .value(v -> {
                    v.addProperty("effectId", VaultMod.sId("bleed"));
                    v.addProperty("associatedEffect", "woldsvaults:bleed_effect_combo");
                    v.addProperty("effectDuration", 80);
                })
                .range(4, 5, n -> n.step(1).container("amplifier"))
                .range(120, 160, n -> n.step(10).container("duration"))
                .range(4, 6, n -> n.step(1).container("requiredHits")))
            .affix("base_poison_effect_combo_mythic", ModGearAttributes.EFFECT_COMBO, a -> a
                .value(v -> {
                    v.addProperty("effectId", "minecraft:poison");
                    v.addProperty("associatedEffect", "woldsvaults:poison_effect_combo");
                    v.addProperty("effectDuration", 80);
                })
                .range(7, 10, n -> n.step(1).container("amplifier"))
                .range(120, 160, n -> n.step(10).container("duration"))
                .range(4, 6, n -> n.step(1).container("requiredHits")))
            .affix("base_wither_effect_combo_mythic", ModGearAttributes.EFFECT_COMBO, a -> a
                .value(v -> {
                    v.addProperty("effectId", "minecraft:wither");
                    v.addProperty("associatedEffect", "woldsvaults:wither_effect_combo");
                    v.addProperty("effectDuration", 80);
                })
                .range(4, 6, n -> n.step(1).container("amplifier"))
                .range(120, 160, n -> n.step(10).container("duration"))
                .range(4, 6, n -> n.step(1).container("requiredHits")))
            .affix("base_invoke_frost_nova_mythic", ModGearAttributes.INVOKE_ABILITY_COMBO, a -> a
                .value(v -> {
                    v.addProperty("abilityId", "Nova_Slow");
                    v.addProperty("associatedEffect", "woldsvaults:chilling_combo");
                    v.addProperty("effectDuration", 80);
                })
                .range(5, 6, n -> n.step(1).container("level"))
                .range(4, 6, n -> n.step(1).container("requiredHits")))
            .affix("base_invoke_expunge_mythic", ModGearAttributes.INVOKE_ABILITY_COMBO, a -> a
                .value(v -> {
                    v.addProperty("abilityId", "Expunge_Base");
                    v.addProperty("associatedEffect", "woldsvaults:diffuse_combo");
                    v.addProperty("effectDuration", 80);
                })
                .range(5, 6, n -> n.step(1).container("level"))
                .range(4, 6, n -> n.step(1).container("requiredHits")))
            .affix("mod_lucky_hit_chance_battlestaff_mythic", iskallia.vault.init.ModGearAttributes.LUCKY_HIT_CHANCE, a -> a
                .range(0.0183, 0.0914, n -> n.step(0.01).greater(2.087).legendary(2.824))
                .tags("focusLuckyHitChance"))
            .affix("mod_soul_chance_mythic", iskallia.vault.init.ModGearAttributes.SOUL_QUANTITY, a -> a
                .curve(0.0713, 0.5007, 0.45, n -> n.step(0.01).greater(1.769).legendary(2.506))
                .tags("focusSoulChance"))
            .affix("mod_ability_increase_mythic", iskallia.vault.init.ModGearAttributes.ABILITY_POWER_PERCENT, a -> a
                .curve(0.3134, 0.9119, 0.3, n -> n.step(0.01).greater(2.436).legendary(3.2))
                .tags("focusAbilityDamage"))
            .affix("mod_damage_illagers_battlestaff_mythic", VaultMod.id("damage_illagers"), a -> a
                .curve(0.1989, 1, 0.95, n -> n.step(0.01).greater(1.426).legendary(1.994))
                .tags("focusDamageIllager"))
            .affix("mod_damage_spiders_battlestaff_mythic", VaultMod.id("damage_spiders"), a -> a
                .curve(0.1989, 1, 0.95, n -> n.step(0.01).greater(1.426).legendary(1.994))
                .tags("focusDamageSpiders", "noLegendary"))
            .affix("mod_damage_undead_battlestaff_mythic", VaultMod.id("damage_undead"), a -> a
                .curve(0.1989, 1, 0.95, n -> n.step(0.01).greater(1.426).legendary(1.994))
                .tags("focusDamageUndead", "noLegendary"))
            .affix("mod_damage_nether_battlestaff_mythic", VaultMod.id("damage_nether"), a -> a
                .curve(0.1989, 1, 0.95, n -> n.step(0.01).greater(1.426).legendary(1.994))
                .tags("focusDamageNether", "noLegendary"))
            .affix("mod_attack_damage_battlestaff_mythic", iskallia.vault.init.ModGearAttributes.ATTACK_DAMAGE, a -> a
                .curve(34.6224, 249.2255, 1.55, n -> n.step(0.5).greater(1.495).legendary(2.491))
                .tags("focusAttackDamage"))
            .affix("mod_healing_cloud_battlestaff_mythic", iskallia.vault.init.ModGearAttributes.EFFECT_CLOUD, a -> a
                .value(v -> {
                    v.addProperty("tooltipDisplayName", "Healing IV");
                    v.addProperty("potion", "minecraft:empty");
                    v.add("additionalEffects", JsonParser.parseString("[{\"effect\": \"minecraft:instant_health\", \"duration\": 20, \"amplifier\": 0, \"showParticles\": true, \"showIcon\": true}]"));
                    v.addProperty("duration", 200);
                    v.addProperty("radius", 5.0);
                    v.addProperty("color", 16150747);
                    v.addProperty("affectsOwner", true);
                    v.addProperty("triggerChance", 0.02);
                })
                .tags("focusHealingCloud"))
            .affix("mod_poison_cloud_battlestaff_mythic", iskallia.vault.init.ModGearAttributes.EFFECT_CLOUD, a -> a
                .value(v -> {
                    v.addProperty("tooltipDisplayName", "Poison IV");
                    v.addProperty("potion", "minecraft:empty");
                    v.add("additionalEffects", JsonParser.parseString("[{\"effect\": \"minecraft:poison\", \"duration\": 60, \"amplifier\": 9, \"showParticles\": true, \"showIcon\": true}]"));
                    v.addProperty("duration", 240);
                    v.addProperty("radius", 4.0);
                    v.addProperty("color", 4236591);
                    v.addProperty("affectsOwner", false);
                    v.addProperty("triggerChance", 0.05);
                })
                .tags("focusPoisonCloud"))
            .affix("mod_slowness_cloud_battlestaff_mythic", iskallia.vault.init.ModGearAttributes.EFFECT_CLOUD, a -> a
                .value(v -> {
                    v.addProperty("tooltipDisplayName", "Slowness IV");
                    v.addProperty("potion", "minecraft:empty");
                    v.add("additionalEffects", JsonParser.parseString("[{\"effect\": \"minecraft:slowness\", \"duration\": 140, \"amplifier\": 1, \"showParticles\": true, \"showIcon\": true}]"));
                    v.addProperty("duration", 240);
                    v.addProperty("radius", 4.0);
                    v.addProperty("color", 7400423);
                    v.addProperty("affectsOwner", false);
                    v.addProperty("triggerChance", 0.05);
                })
                .tags("focusSlownessCloud"))
            .affix("mod_fear_cloud_battlestaff_mythic", iskallia.vault.init.ModGearAttributes.EFFECT_CLOUD, a -> a
                .value(v -> {
                    v.addProperty("tooltipDisplayName", "Fear IV");
                    v.addProperty("potion", "minecraft:empty");
                    v.add("additionalEffects", JsonParser.parseString("[{\"effect\": \"the_vault:taunt_repel_mob\", \"duration\": 60, \"amplifier\": 0, \"showParticles\": true, \"showIcon\": true}]"));
                    v.addProperty("duration", 260);
                    v.addProperty("radius", 4.0);
                    v.addProperty("color", 2818160);
                    v.addProperty("affectsOwner", false);
                    v.addProperty("triggerChance", 0.05);
                })
                .tags("focusFearCloud"))
            .affix("mod_chilling_cloud_battlestaff_mythic", iskallia.vault.init.ModGearAttributes.EFFECT_CLOUD, a -> a
                .value(v -> {
                    v.addProperty("tooltipDisplayName", "Chilling IV");
                    v.addProperty("potion", "minecraft:empty");
                    v.add("additionalEffects", JsonParser.parseString("[{\"effect\": \"the_vault:chilled\", \"duration\": 140, \"amplifier\": 1, \"showParticles\": true, \"showIcon\": true}]"));
                    v.addProperty("duration", 240);
                    v.addProperty("radius", 4.0);
                    v.addProperty("color", 3138042);
                    v.addProperty("affectsOwner", false);
                    v.addProperty("triggerChance", 0.05);
                })
                .tags("focusChillingCloud"))
            .affix("mod_attack_speed_percent_mythic", iskallia.vault.init.ModGearAttributes.ATTACK_SPEED_PERCENT, a -> a
                .curve(0.0897, 0.275, 1.7, n -> n.step(0.01).greater(1.217).legendary(1.435))
                .tags("focusAttackSpeedPercent", "noLegendary"))
            .affix("mod_attack_range_mythic", iskallia.vault.init.ModGearAttributes.ATTACK_RANGE, a -> a
                .curve(0.206, 0.625, 0.95, n -> n.step(0.01).greater(1.22).legendary(1.549))
                .tags("focusAttackRange"))
            .affix("mod_on_hit_shock_mythic", iskallia.vault.init.ModGearAttributes.SHOCKING_HIT_CHANCE, a -> a
                .curve(0.0867, 0.385, 1.45, n -> n.step(0.01).greater(1.27).legendary(1.631))
                .tags("focusShocking"))
            .affix("mod_echoing_chance_battlestaff_mythic", ModGearAttributes.ECHOING_CHANCE, a -> a
                .curve(0.0506, 0.18, 2.1, n -> n.step(0.01).greater(1.125).legendary(1.281))
                .tags("focusEchoingChance"))
            .affix("mod_area_of_effect_mythic", iskallia.vault.init.ModGearAttributes.AREA_OF_EFFECT, a -> a
                .curve(0.0851, 0.1399, 1.25, n -> n.step(0.01).spread(0.3).greater(2.043).legendary(2.565))
                .tags("focusEffectRadius"));
    }

    private void addBootsMythicAffixes(Builder b) {
        b
            .affix("base_durability_boots_mythic", iskallia.vault.init.ModGearAttributes.DURABILITY, a -> a
                .curve(1935.4839, 17000, 2.1, n -> n.step(1))
                .tags("resilientFocusTarget"))
            .affix("base_armor_mythic", VaultMod.id("armor"), a -> a
                .curve(5.1191, 37.0302, 1.1, n -> n.step(1)))
            .affix("base_critical_hit_mitigation_mythic", VaultMod.id("critical_hit_mitigation"), a -> a
                .range(0.4, 0.5, n -> n.step(0.01)))
            .affix("base_ap_boots_mythic", iskallia.vault.init.ModGearAttributes.ABILITY_POWER, a -> a
                .range(50, 80, n -> n.step(0.5)))
            .affix("base_movement_mythic", VaultMod.id("movement_speed"), a -> a
                .range(0.2, 0.3, n -> n.step(0.01)))
            .affix("potion_effect_multijump_mythic", iskallia.vault.init.ModGearAttributes.EFFECT, a -> a
                .value(v -> v.addProperty("effectKey", "occultism:double_jump"))
                .steps("amplifier", 0, 0, s -> s.band(0, 2, 2).band(1, 3, 3)))
            .affix("mod_armor_mythic", VaultMod.id("armor"), a -> a
                .range(10, 14, n -> n.step(1).greater(1.292).legendary(1.417))
                .tags("focusArmor"))
            .affix("mod_health_mythic", VaultMod.id("health"), a -> a
                .curve(3.3333, 8, 0.95, n -> n.step(1).greater(1.167).legendary(1.333))
                .tags("focusHealth"))
            .affix("mod_mana_additive_percentile_mythic", VaultMod.id("mana_additive_percentile"), a -> a
                .range(0.45, 0.55, n -> n.step(0.01).greater(1.21).legendary(1.75))
                .tags("focusManaPercentile", "antiqueAnyMana"))
            .affix("mod_resistance_boots_mythic", VaultMod.id("resistance"), a -> a
                .range(0.14, 0.18, n -> n.step(0.01).greater(1.219).legendary(1.344))
                .tags("focusResistance"))
            .affix("mod_damage_increase_mythic", VaultMod.id("damage_increase"), a -> a
                .curve(0.5676, 1.4274, 0.3, n -> n.step(0.01).greater(2.439).legendary(3.2))
                .tags("focusDamage"))
            .affix("mod_ability_increase_boots_mythic", iskallia.vault.init.ModGearAttributes.ABILITY_POWER_PERCENT, a -> a
                .curve(0.2995, 0.8713, 0.3, n -> n.step(0.01).greater(2.436).legendary(3.2))
                .tags("focusAbilityDamage"))
            .affix("mod_knockback_resistance_mythic", VaultMod.id("knockback_resistance"), a -> a
                .range(0.1164, 0.4655, n -> n.step(0.01).greater(2.213).legendary(3.339).cap(1))
                .tags("focusKnockbackRes"))
            .affix("mod_effect_avoidance_mythic", VaultMod.id("effect_list_avoidance"), a -> a
                .value(v -> {
                    v.add("effectKeys", JsonParser.parseString("[\"minecraft:poison\", \"minecraft:wither\", \"minecraft:levitation\", \"minecraft:slowness\", \"minecraft:blindness\", \"minecraft:hunger\", \"the_vault:bleed\", \"the_vault:chilled\", \"the_vault:corruption\"]"));
                    v.addProperty("name", "the_vault.gear_attribute.effect_avoidance.avoidance.bad_effects");
                    v.addProperty("minChance", 0.27);
                    v.addProperty("maxChance", 0.35);
                    v.addProperty("step", 0.01);
                })
                .tags("focusEffAvoidance"))
            .affix("mod_effect_duration_mythic", iskallia.vault.init.ModGearAttributes.EFFECT_DURATION, a -> a
                .range(0.0332, 0.2211, n -> n.step(0.01).greater(2.217).legendary(3.087))
                .tags("focusDuration"))
            .affix("mod_item_quantity_mythic", VaultMod.id("item_quantity"), a -> a
                .range(0.16, 0.2, n -> n.step(0.01).greater(1.278).legendary(1.694))
                .tags("focusItemQuantity"))
            .affix("mod_item_rarity_mythic", VaultMod.id("item_rarity"), a -> a
                .range(0.31, 0.35, n -> n.step(0.01).greater(1.227).legendary(1.53))
                .tags("focusItemRarity"))
            .affix("mod_trap_disarming_mythic", VaultMod.id("trap_disarming"), a -> a
                .range(0.19, 0.25, n -> n.step(0.01).greater(1.318).legendary(1.773))
                .tags("focusTrapDisarming"))
            .affix("mod_mana_regen_boots_mythic", iskallia.vault.init.ModGearAttributes.MANA_REGEN_ADDITIVE_PERCENTILE, a -> a
                .curve(0.3398, 0.8551, 1.65, n -> n.step(0.01).spread(0.325).greater(1.662).legendary(2.325))
                .tags("focusManaRegen", "antiqueAnyMana"))
            .affix("mod_soul_chance_boots_mythic", iskallia.vault.init.ModGearAttributes.SOUL_QUANTITY, a -> a
                .curve(0.0528, 0.3705, 0.45, n -> n.step(0.01).greater(1.769).legendary(2.506))
                .tags("focusSoulChance"));
    }

    private void addChestplateMythicAffixes(Builder b) {
        b
            .affix("base_durability_chestplate_mythic", iskallia.vault.init.ModGearAttributes.DURABILITY, a -> a
                .curve(1935.4839, 17000, 2.1, n -> n.step(1))
                .tags("resilientFocusTarget"))
            .affix("base_ap_chestplate_mythic", iskallia.vault.init.ModGearAttributes.ABILITY_POWER, a -> a
                .range(50, 80, n -> n.step(0.5)))
            .affix("base_mana_additive_mythic", VaultMod.id("mana_additive"), a -> a
                .range(60, 100, n -> n.step(1)))
            .affix("base_block_chance_mythic", VaultMod.id("block"), a -> a
                .range(0.1, 0.15, n -> n.step(0.01)))
            .affix("base_thorns_damage_flat_mythic", VaultMod.id("thorns_damage_flat"), a -> a
                .range(40, 60, n -> n.step(0.5)))
            .affix("base_soul_leech_mythic", VaultMod.id("soul_leech_flat"), a -> a
                .range(1, 3, n -> n.step(1)))
            .affix("mod_effect_cloud_chance_mythic", ModGearAttributes.INCREASED_EFFECT_CLOUD_CHANCE, a -> a
                .range(0.05, 0.08, n -> n.step(0.01).greater(1.385).legendary(1.692))
                .tags("focusEffectCloud"))
            .affix("mod_resistance_chestplate_mythic", VaultMod.id("resistance"), a -> a
                .range(0.14, 0.18, n -> n.step(0.01).greater(1.219).legendary(1.344))
                .tags("focusResistance"))
            .affix("mod_dodge_chance_mythic", VaultMod.id("dodge_percent"), a -> a
                .range(0.06, 0.1, n -> n.step(0.01).greater(1.5).legendary(2))
                .tags("focusResistance"))
            .affix("mod_ability_increase_chestplate_mythic", iskallia.vault.init.ModGearAttributes.ABILITY_POWER_PERCENT, a -> a
                .curve(0.2995, 0.8713, 0.3, n -> n.step(0.01).greater(2.436).legendary(3.2))
                .tags("focusAbilityDamage"))
            .affix("mod_added_ability_level_expunge_mythic", VaultMod.id("added_ability_level"), a -> a
                .value(v -> v.addProperty("abilityKey", "Expunge"))
                .steps("levelChange", 2, 0, s -> s.band(25, 2, 2).band(50, 3, 3))
                .tags("focusAbilityPower", "focusAbilityPowerExpunge"))
            .affix("mod_added_ability_level_icebolt_mythic", VaultMod.id("added_ability_level"), a -> a
                .value(v -> v.addProperty("abilityKey", "Ice_Bolt"))
                .steps("levelChange", 2, 0, s -> s.band(1, 2, 2).band(2, 3, 3))
                .tags("focusAbilityPower", "focusAbilityPowerNova"))
            .affix("mod_added_ability_level_nova_mythic", VaultMod.id("added_ability_level"), a -> a
                .value(v -> v.addProperty("abilityKey", "Nova"))
                .steps("levelChange", 2, 0, s -> s.band(25, 2, 2).band(50, 3, 3))
                .tags("focusAbilityPower", "focusAbilityPowerNova"))
            .affix("mod_added_ability_level_colossus_mythic", VaultMod.id("added_ability_level"), a -> a
                .value(v -> v.addProperty("abilityKey", "Colossus"))
                .steps("levelChange", 2, 0, s -> s.band(25, 2, 2).band(50, 3, 3))
                .tags("focusAbilityPower", "focusAbilityPowerColossus"))
            .affix("mod_added_ability_level_veinminer_mythic", VaultMod.id("added_ability_level"), a -> a
                .value(v -> v.addProperty("abilityKey", "Vein_Miner"))
                .steps("levelChange", 2, 0, s -> s.band(25, 2, 2).band(50, 3, 3))
                .tags("focusAbilityPower", "focusAbilityPowerVeinMiner"))
            .affix("mod_added_ability_level_heal_mythic", VaultMod.id("added_ability_level"), a -> a
                .value(v -> v.addProperty("abilityKey", "Heal"))
                .steps("levelChange", 2, 0, s -> s.band(25, 2, 2).band(50, 3, 3))
                .tags("focusAbilityPower", "focusAbilityPowerHeal"))
            .affix("mod_added_ability_level_dash_mythic", VaultMod.id("added_ability_level"), a -> a
                .value(v -> v.addProperty("abilityKey", "Dash"))
                .steps("levelChange", 2, 0, s -> s.band(25, 2, 2).band(50, 3, 3))
                .tags("focusAbilityPower", "focusAbilityPowerDash"))
            .affix("mod_added_ability_level_ghostwalk_mythic", VaultMod.id("added_ability_level"), a -> a
                .value(v -> v.addProperty("abilityKey", "Ghost_Walk"))
                .steps("levelChange", 2, 0, s -> s.band(25, 2, 2).band(50, 3, 3))
                .tags("focusAbilityPower", "focusAbilityPowerGhostWalk"))
            .affix("mod_added_ability_level_megajump_mythic", VaultMod.id("added_ability_level"), a -> a
                .value(v -> v.addProperty("abilityKey", "Mega_Jump"))
                .steps("levelChange", 2, 0, s -> s.band(25, 2, 2).band(50, 3, 3))
                .tags("focusAbilityPower", "focusAbilityPowerMegaJump"))
            .affix("mod_added_ability_level_rampage_mythic", VaultMod.id("added_ability_level"), a -> a
                .value(v -> v.addProperty("abilityKey", "Rampage"))
                .steps("levelChange", 2, 0, s -> s.band(25, 2, 2).band(50, 3, 3))
                .tags("focusAbilityPower", "focusAbilityPowerRampage"))
            .affix("mod_added_ability_level_smite_mythic", VaultMod.id("added_ability_level"), a -> a
                .value(v -> v.addProperty("abilityKey", "Smite"))
                .steps("levelChange", 2, 0, s -> s.band(25, 2, 2).band(50, 3, 3))
                .tags("focusAbilityPower", "focusAbilityPowerSmite"))
            .affix("mod_added_ability_level_empower_mythic", VaultMod.id("added_ability_level"), a -> a
                .value(v -> v.addProperty("abilityKey", "Empower"))
                .steps("levelChange", 2, 0, s -> s.band(25, 2, 2).band(50, 3, 3))
                .tags("focusAbilityPower", "focusAbilityPowerEmpower"))
            .affix("mod_added_ability_level_hunter_mythic", VaultMod.id("added_ability_level"), a -> a
                .value(v -> v.addProperty("abilityKey", "Hunter"))
                .steps("levelChange", 2, 0, s -> s.band(25, 2, 2).band(50, 3, 3))
                .tags("focusAbilityPower", "focusAbilityPowerHunter"))
            .affix("mod_added_ability_level_manashield_mythic", VaultMod.id("added_ability_level"), a -> a
                .value(v -> v.addProperty("abilityKey", "Mana_Shield"))
                .steps("levelChange", 2, 0, s -> s.band(25, 2, 2).band(50, 3, 3))
                .tags("focusAbilityPower", "focusAbilityPowerManaShield"))
            .affix("mod_added_ability_level_taunt_mythic", VaultMod.id("added_ability_level"), a -> a
                .value(v -> v.addProperty("abilityKey", "Taunt"))
                .steps("levelChange", 2, 0, s -> s.band(25, 2, 2).band(50, 3, 3))
                .tags("focusAbilityPower", "focusAbilityPowerTaunt"))
            .affix("mod_added_ability_level_stonefall_mythic", VaultMod.id("added_ability_level"), a -> a
                .value(v -> v.addProperty("abilityKey", "Stonefall"))
                .steps("levelChange", 2, 0, s -> s.band(25, 2, 2).band(50, 3, 3))
                .tags("focusAbilityPower", "focusAbilityPowerStonefall"))
            .affix("mod_added_ability_level_totem_mythic", VaultMod.id("added_ability_level"), a -> a
                .value(v -> v.addProperty("abilityKey", "Totem"))
                .steps("levelChange", 2, 0, s -> s.band(25, 2, 2).band(50, 3, 3))
                .tags("focusAbilityPower", "focusAbilityPowerTotem"))
            .affix("mod_added_ability_level_javelin_mythic", VaultMod.id("added_ability_level"), a -> a
                .value(v -> v.addProperty("abilityKey", "Javelin"))
                .steps("levelChange", 2, 0, s -> s.band(25, 2, 2).band(50, 3, 3))
                .tags("focusAbilityPower", "focusAbilityPowerJavelin"))
            .affix("mod_added_ability_level_shell_mythic", VaultMod.id("added_ability_level"), a -> a
                .value(v -> v.addProperty("abilityKey", "Shell"))
                .steps("levelChange", 2, 0, s -> s.band(25, 2, 2).band(50, 3, 3))
                .tags("focusAbilityPower", "focusAbilityPowerShell"))
            .affix("mod_added_ability_level_fireball_mythic", VaultMod.id("added_ability_level"), a -> a
                .value(v -> v.addProperty("abilityKey", "Fireball"))
                .steps("levelChange", 2, 0, s -> s.band(25, 2, 2).band(50, 3, 3))
                .tags("focusAbilityPower", "focusAbilityPowerFireball"))
            .affix("mod_added_ability_level_battlecry_mythic", VaultMod.id("added_ability_level"), a -> a
                .value(v -> v.addProperty("abilityKey", "Battle_Cry"))
                .steps("levelChange", 2, 0, s -> s.band(25, 2, 2).band(50, 3, 3))
                .tags("focusAbilityPower", "focusAbilityPowerBattleCry"))
            .affix("mod_added_ability_level_implode_life_tap_mythic", VaultMod.id("added_ability_level"), a -> a
                .value(v -> v.addProperty("abilityKey", "Implode"))
                .steps("levelChange", 2, 0, s -> s.band(25, 2, 2).band(50, 3, 3))
                .tags("focusAbilityPower", "focusAbilityImplodeLifeTap"))
            .affix("mod_added_ability_level_earthquake_mythic", VaultMod.id("added_ability_level"), a -> a
                .value(v -> v.addProperty("abilityKey", "Earthquake"))
                .steps("levelChange", 2, 0, s -> s.band(25, 2, 2).band(50, 3, 3))
                .tags("focusAbilityPower", "focusAbilityEarthquake"))
            .affix("mod_added_ability_level_grenade_chaos_mythic", VaultMod.id("added_ability_level"), a -> a
                .value(v -> v.addProperty("abilityKey", "Grenade"))
                .steps("levelChange", 2, 0, s -> s.band(25, 2, 2).band(50, 3, 3))
                .tags("focusAbilityPower", "focusAbilityGrenadeChaos"))
            .affix("mod_added_ability_level_fangs_mythic", VaultMod.id("added_ability_level"), a -> a
                .value(v -> v.addProperty("abilityKey", "Fangs"))
                .steps("levelChange", 2, 0, s -> s.band(25, 2, 2).band(50, 3, 3))
                .tags("focusAbilityPower", "focusAbilityFangs"))
            .affix("mod_added_ability_level_arcane_mythic", VaultMod.id("added_ability_level"), a -> a
                .value(v -> v.addProperty("abilityKey", "Arcane"))
                .steps("levelChange", 2, 0, s -> s.band(25, 2, 2).band(50, 3, 3))
                .tags("focusAbilityPower", "focusAbilityPowerArcane"))
            .affix("mod_added_ability_level_lightning_strike_mythic", VaultMod.id("added_ability_level"), a -> a
                .value(v -> v.addProperty("abilityKey", "Chain_Lightning"))
                .steps("levelChange", 2, 0, s -> s.band(25, 2, 2).band(50, 3, 3))
                .tags("focusAbilityPower", "focusAbilityPowerLightningStrike"))
            .affix("mod_mana_regen_chestplate_mythic", iskallia.vault.init.ModGearAttributes.MANA_REGEN_ADDITIVE_PERCENTILE, a -> a
                .curve(0.3398, 0.8551, 1.65, n -> n.step(0.01).spread(0.325).greater(1.662).legendary(2.325))
                .tags("focusManaRegen", "antiqueAnyMana"))
            .affix("mod_soul_chance_chestplate_mythic", iskallia.vault.init.ModGearAttributes.SOUL_QUANTITY, a -> a
                .curve(0.0528, 0.3705, 0.45, n -> n.step(0.01).greater(1.769).legendary(2.506))
                .tags("focusSoulChance"));
    }

    private void addDaggerMythicAffixes(Builder b) {
        b
            .affix("base_weapon_type_dagger_mythic", ModGearAttributes.WEAPON_TYPE, a -> a
                .value(v -> v.addProperty("value", "Dagger"))
                .tags("weaponType"))
            .affix("base_attack_damage_dagger_mythic", iskallia.vault.init.ModGearAttributes.ATTACK_DAMAGE, a -> a
                .curve(104.4377, 825.4573, 1.85, n -> n.step(1)))
            .affix("base_attack_speed_dagger_mythic", iskallia.vault.init.ModGearAttributes.ATTACK_SPEED, a -> a
                .range(-1.95, -1.85, n -> n.step(0.01)))
            .affix("mod_soul_chance_dagger_mythic", iskallia.vault.init.ModGearAttributes.SOUL_QUANTITY, a -> a
                .curve(0.0539, 0.3783, 0.45, n -> n.step(0.01).greater(1.769).legendary(2.506))
                .tags("focusSoulChance"))
            .affix("mod_champion_damage_mythic", iskallia.vault.init.ModGearAttributes.DAMAGE_CHAMPION, a -> a
                .curve(1.6818, 5.924, 1.5, n -> n.step(0.01).greater(1.437).legendary(1.841))
                .tags("focusDamageChampion"))
            .affix("mod_dungeon_damage_mythic", iskallia.vault.init.ModGearAttributes.DAMAGE_DUNGEON, a -> a
                .curve(1.6818, 5.924, 1.5, n -> n.step(0.01).greater(1.437).legendary(1.841))
                .tags("focusDamageDungeon"))
            .affix("mod_tank_damage_mythic", iskallia.vault.init.ModGearAttributes.DAMAGE_TANK, a -> a
                .curve(1.6818, 5.924, 1.5, n -> n.step(0.01).greater(1.437).legendary(1.841))
                .tags("focusDamageTank"))
            .affix("mod_dweller_damage_mythic", iskallia.vault.init.ModGearAttributes.DAMAGE_DWELLER, a -> a
                .curve(1.6818, 5.924, 1.5, n -> n.step(0.01).greater(1.437).legendary(1.841))
                .tags("focusDamageDweller"))
            .affix("mod_assassin_damage_mythic", iskallia.vault.init.ModGearAttributes.DAMAGE_ASSASSIN, a -> a
                .curve(1.6818, 5.924, 1.5, n -> n.step(0.01).greater(1.437).legendary(1.841))
                .tags("focusDamageAssassin"))
            .affix("mod_horde_damage_mythic", iskallia.vault.init.ModGearAttributes.DAMAGE_HORDE, a -> a
                .curve(1.6818, 5.924, 1.5, n -> n.step(0.01).greater(1.437).legendary(1.841))
                .tags("focusDamageHorde"))
            .affix("mod_lucky_hit_mythic", iskallia.vault.init.ModGearAttributes.LUCKY_HIT_CHANCE, a -> a
                .range(0.0252, 0.1259, n -> n.step(0.01).greater(2.087).legendary(2.824))
                .tags("focusLuckyHitChance"))
            .affix("mod_double_hit_chance_mythic", iskallia.vault.init.ModGearAttributes.DOUBLE_HIT_CHANCE, a -> a
                .curve(0.3947, 1, 0.95, n -> n.step(0.05)))
            .affix("mod_durability_mythic", iskallia.vault.init.ModGearAttributes.DURABILITY, a -> a
                .curve(8998.0439, 29994.4795, 1.1, n -> n.step(1).greater(1.4).legendary(1.8))
                .tags("focusDurability"))
            .affix("mod_attack_damage_dagger_mythic", iskallia.vault.init.ModGearAttributes.ATTACK_DAMAGE, a -> a
                .curve(18.3295, 131.9429, 1.55, n -> n.step(0.5).greater(1.495).legendary(2.491))
                .tags("focusAttackDamage"))
            .affix("mod_echoing_chance_dagger_mythic", ModGearAttributes.ECHOING_CHANCE, a -> a
                .curve(0.0505, 0.1795, 2.1, n -> n.step(0.01).greater(1.125).legendary(1.281))
                .tags("focusEchoingChance"))
            .affix("mod_attack_speed_mythic", iskallia.vault.init.ModGearAttributes.ATTACK_SPEED_PERCENT, a -> a
                .curve(0.0913, 0.28, 1.7, n -> n.step(0.01).greater(1.217).legendary(1.435))
                .tags("focusAttackSpeedPercent"))
            .affix("mod_bleed_cloud_dagger_mythic", iskallia.vault.init.ModGearAttributes.EFFECT_CLOUD, a -> a
                .value(v -> {
                    v.addProperty("tooltipDisplayName", "Bleed IV");
                    v.addProperty("potion", "minecraft:empty");
                    v.add("additionalEffects", JsonParser.parseString("[{\"effect\": \"the_vault:bleed\", \"duration\": 40, \"amplifier\": 3}]"));
                    v.addProperty("duration", 160);
                    v.addProperty("radius", 5.0);
                    v.addProperty("color", 16711680);
                    v.addProperty("affectsOwner", false);
                    v.addProperty("triggerChance", 0.03);
                }))
            .affix("mod_heal_cloud_mythic", iskallia.vault.init.ModGearAttributes.EFFECT_CLOUD, a -> a
                .value(v -> {
                    v.addProperty("tooltipDisplayName", "Healing IV");
                    v.addProperty("potion", "minecraft:empty");
                    v.add("additionalEffects", JsonParser.parseString("[{\"effect\": \"minecraft:instant_health\", \"duration\": 20, \"amplifier\": 0}]"));
                    v.addProperty("duration", 200);
                    v.addProperty("radius", 5.0);
                    v.addProperty("color", 16262179);
                    v.addProperty("affectsOwner", true);
                    v.addProperty("triggerChance", 0.03);
                }))
            .affix("mod_poison_cloud_dagger_mythic", iskallia.vault.init.ModGearAttributes.EFFECT_CLOUD, a -> a
                .value(v -> {
                    v.addProperty("tooltipDisplayName", "Poison IV");
                    v.addProperty("potion", "minecraft:empty");
                    v.add("additionalEffects", JsonParser.parseString("[{\"effect\": \"minecraft:poison\", \"duration\": 60, \"amplifier\": 9}]"));
                    v.addProperty("duration", 240);
                    v.addProperty("radius", 4.0);
                    v.addProperty("color", 5149489);
                    v.addProperty("affectsOwner", false);
                    v.addProperty("triggerChance", 0.075);
                }))
            .affix("mod_slowness_cloud_dagger_mythic", iskallia.vault.init.ModGearAttributes.EFFECT_CLOUD, a -> a
                .value(v -> {
                    v.addProperty("tooltipDisplayName", "Slowness IV");
                    v.addProperty("potion", "minecraft:empty");
                    v.add("additionalEffects", JsonParser.parseString("[{\"effect\": \"minecraft:slowness\", \"duration\": 180, \"amplifier\": 3}]"));
                    v.addProperty("duration", 240);
                    v.addProperty("radius", 4.0);
                    v.addProperty("color", 5926017);
                    v.addProperty("affectsOwner", false);
                    v.addProperty("triggerChance", 0.075);
                }))
            .affix("mod_chill_cloud_mythic", iskallia.vault.init.ModGearAttributes.EFFECT_CLOUD, a -> a
                .value(v -> {
                    v.addProperty("tooltipDisplayName", "Chilling IV");
                    v.addProperty("potion", "minecraft:empty");
                    v.add("additionalEffects", JsonParser.parseString("[{\"effect\": \"the_vault:chilled\", \"duration\": 140, \"amplifier\": 1}]"));
                    v.addProperty("duration", 240);
                    v.addProperty("radius", 4.0);
                    v.addProperty("color", 65526);
                    v.addProperty("affectsOwner", false);
                    v.addProperty("triggerChance", 0.075);
                }));
    }

    private void addDaggerSubMythicAffixes(Builder b) {
        b
            .affix("mod_chaining_mythic", iskallia.vault.init.ModGearAttributes.ON_HIT_CHAIN, a -> a
                .curve(1, 3, 0.65, n -> n.step(1).spread(0).greater(1.333).legendary(1.667)))
            .affix("mod_reaving_mythic", ModGearAttributes.REAVING_DAMAGE, a -> a
                .curve(0.13, 0.265, 0.45, n -> n.step(0.01).greater(1.245).legendary(1.66)));
    }

    private void addFocusMythicAffixes(Builder b) {
        b
            .affix("base_durability_focus_mythic", iskallia.vault.init.ModGearAttributes.DURABILITY, a -> a
                .curve(4640.9176, 12000, 1.4, n -> n.step(1))
                .tags("resilientFocusTarget"))
            .affix("base_mana_additive_focus_mythic", VaultMod.id("mana_additive"), a -> a
                .range(100, 150, n -> n.step(1)))
            .affix("mod_soul_chance_focus_mythic", iskallia.vault.init.ModGearAttributes.SOUL_QUANTITY, a -> a
                .curve(0.0594, 0.4172, 0.45, n -> n.step(0.01).greater(1.769).legendary(2.506))
                .tags("focusSoulChance"))
            .affix("mod_added_ability_level_necro_mythic", VaultMod.id("added_ability_level"), a -> a
                .value(v -> {
                    v.addProperty("abilityKey", "Necromancy");
                    v.addProperty("levelChange", 2);
                })
                .tags("focusAbilityPower", "focusAbilityPowerNecro"))
            .affix("mod_added_ability_level_totem_focus_mythic", VaultMod.id("added_ability_level"), a -> a
                .value(v -> {
                    v.addProperty("abilityKey", "Totem");
                    v.addProperty("levelChange", 2);
                })
                .tags("focusAbilityPower", "focusAbilityPowerTotem"))
            .affix("mod_added_ability_level_manashield_focus_mythic", VaultMod.id("added_ability_level"), a -> a
                .value(v -> {
                    v.addProperty("abilityKey", "Mana_Shield");
                    v.addProperty("levelChange", 2);
                })
                .tags("focusAbilityPower", "focusAbilityPowerManaShield"))
            .affix("mod_added_ability_level_stonefall_focus_mythic", VaultMod.id("added_ability_level"), a -> a
                .value(v -> {
                    v.addProperty("abilityKey", "Stonefall");
                    v.addProperty("levelChange", 2);
                })
                .tags("focusAbilityPower", "focusAbilityPowerStonefall"))
            .affix("mod_added_ability_level_colossus_focus_mythic", VaultMod.id("added_ability_level"), a -> a
                .value(v -> {
                    v.addProperty("abilityKey", "Colossus");
                    v.addProperty("levelChange", 2);
                })
                .tags("focusAbilityPower", "focusAbilityPowerColossus"))
            .affix("mod_added_ability_level_heal_focus_mythic", VaultMod.id("added_ability_level"), a -> a
                .value(v -> {
                    v.addProperty("abilityKey", "Heal");
                    v.addProperty("levelChange", 2);
                })
                .tags("focusAbilityPower", "focusAbilityPowerHeal"))
            .affix("mod_added_ability_level_dash_focus_mythic", VaultMod.id("added_ability_level"), a -> a
                .value(v -> {
                    v.addProperty("abilityKey", "Dash");
                    v.addProperty("levelChange", 2);
                })
                .tags("focusAbilityPower", "focusAbilityPowerDash"))
            .affix("mod_added_ability_level_ghostwalk_focus_mythic", VaultMod.id("added_ability_level"), a -> a
                .value(v -> {
                    v.addProperty("abilityKey", "Ghost_Walk");
                    v.addProperty("levelChange", 2);
                })
                .tags("focusAbilityPower", "focusAbilityPowerGhostWalk"))
            .affix("mod_added_ability_level_megajump_focus_mythic", VaultMod.id("added_ability_level"), a -> a
                .value(v -> {
                    v.addProperty("abilityKey", "Mega_Jump");
                    v.addProperty("levelChange", 2);
                })
                .tags("focusAbilityPower", "focusAbilityPowerMegaJump"))
            .affix("mod_added_ability_level_empower_focus_mythic", VaultMod.id("added_ability_level"), a -> a
                .value(v -> {
                    v.addProperty("abilityKey", "Empower");
                    v.addProperty("levelChange", 2);
                })
                .tags("focusAbilityPower", "focusAbilityPowerEmpower"))
            .affix("mod_added_ability_level_hunter_focus_mythic", VaultMod.id("added_ability_level"), a -> a
                .value(v -> {
                    v.addProperty("abilityKey", "Hunter");
                    v.addProperty("levelChange", 2);
                })
                .tags("focusAbilityPower", "focusAbilityPowerHunter"))
            .affix("mod_added_ability_level_veinminer_focus_mythic", VaultMod.id("added_ability_level"), a -> a
                .value(v -> {
                    v.addProperty("abilityKey", "Vein_Miner");
                    v.addProperty("levelChange", 2);
                })
                .tags("focusAbilityPower", "focusAbilityPowerVeinMiner"))
            .affix("mod_added_ability_level_rampage_focus_mythic", VaultMod.id("added_ability_level"), a -> a
                .value(v -> {
                    v.addProperty("abilityKey", "Rampage");
                    v.addProperty("levelChange", 2);
                })
                .tags("focusAbilityPower", "focusAbilityPowerRampage"))
            .affix("mod_added_ability_level_taunt_focus_mythic", VaultMod.id("added_ability_level"), a -> a
                .value(v -> {
                    v.addProperty("abilityKey", "Taunt");
                    v.addProperty("levelChange", 2);
                })
                .tags("focusAbilityPower", "focusAbilityPowerTaunt"))
            .affix("mod_added_ability_level_javelin_focus_mythic", VaultMod.id("added_ability_level"), a -> a
                .value(v -> {
                    v.addProperty("abilityKey", "Javelin");
                    v.addProperty("levelChange", 2);
                })
                .tags("focusAbilityPower", "focusAbilityPowerJavelin"))
            .affix("mod_added_ability_level_shell_focus_mythic", VaultMod.id("added_ability_level"), a -> a
                .value(v -> {
                    v.addProperty("abilityKey", "Shell");
                    v.addProperty("levelChange", 2);
                })
                .tags("focusAbilityPower", "focusAbilityPowerShell"))
            .affix("mod_added_ability_level_battlecry_focus_mythic", VaultMod.id("added_ability_level"), a -> a
                .value(v -> {
                    v.addProperty("abilityKey", "Battle_Cry");
                    v.addProperty("levelChange", 2);
                })
                .tags("focusAbilityPower", "focusAbilityPowerBattleCry"))
            .affix("mod_added_ability_level_icebolt_focus_mythic", VaultMod.id("added_ability_level"), a -> a
                .value(v -> {
                    v.addProperty("abilityKey", "Ice_Bolt");
                    v.addProperty("levelChange", 2);
                })
                .tags("focusAbilityPower", "focusAbilityPowerIceBolt"))
            .affix("mod_added_ability_level_implode_life_tap_focus_mythic", VaultMod.id("added_ability_level"), a -> a
                .value(v -> {
                    v.addProperty("abilityKey", "Implode");
                    v.addProperty("levelChange", 2);
                })
                .tags("focusAbilityPower", "focusAbilityImplodeLifeTap"))
            .affix("mod_mana_regen_focus_mythic", iskallia.vault.init.ModGearAttributes.MANA_REGEN_ADDITIVE_PERCENTILE, a -> a
                .curve(0.3398, 0.8551, 1.65, n -> n.step(0.01).spread(0.325).greater(1.662).legendary(2.325))
                .tags("focusManaRegen", "antiqueAnyMana"))
            .affix("mod_healing_efficiency_mythic", iskallia.vault.init.ModGearAttributes.HEALING_EFFECTIVENESS, a -> a
                .curve(0.1744, 0.2644, 1.2, n -> n.step(0.01).spread(0.3).greater(2.191).legendary(3))
                .tags("focusHealingEff"))
            .affix("mod_lucky_hit_chance_focus_mythic", iskallia.vault.init.ModGearAttributes.LUCKY_HIT_CHANCE, a -> a
                .range(0.0242, 0.1211, n -> n.step(0.01).greater(2.087).legendary(2.824))
                .tags("focusLuckyHitChance"))
            .affix("mod_trap_disarming_focus_mythic", VaultMod.id("trap_disarming"), a -> a
                .range(0.15, 0.2, n -> n.step(0.01).greater(1.286).legendary(1.571))
                .tags("focusTrapDisarming"));
    }

    private void addHelmetMythicAffixes(Builder b) {
        b
            .affix("base_durability_helmet_mythic", iskallia.vault.init.ModGearAttributes.DURABILITY, a -> a
                .curve(1992.4099, 17500, 2.1, n -> n.step(1))
                .tags("resilientFocusTarget"))
            .affix("base_ap_helmet_mythic", iskallia.vault.init.ModGearAttributes.ABILITY_POWER, a -> a
                .range(50, 80, n -> n.step(0.5)))
            .affix("base_lucky_hit_chance_mythic", iskallia.vault.init.ModGearAttributes.LUCKY_HIT_CHANCE, a -> a
                .range(0.06, 0.08, n -> n.step(0.01)))
            .affix("mod_resistance_helmet_mythic", VaultMod.id("resistance"), a -> a
                .range(0.14, 0.18, n -> n.step(0.01).greater(1.219).legendary(1.344))
                .tags("focusResistance"))
            .affix("mod_ability_increase_helmet_mythic", iskallia.vault.init.ModGearAttributes.ABILITY_POWER_PERCENT, a -> a
                .curve(0.2995, 0.8713, 0.3, n -> n.step(0.01).greater(2.436).legendary(3.2))
                .tags("focusAbilityDamage"))
            .affix("mod_cooldown_reduction_mythic", VaultMod.id("cooldown_speed"), a -> a
                .curve(0.2763, 0.9616, 1, n -> n.step(0.01).greater(1.887).legendary(2.559))
                .tags("focusCooldown"))
            .affix("mod_effect_duration_helmet_mythic", iskallia.vault.init.ModGearAttributes.EFFECT_DURATION, a -> a
                .range(0.0347, 0.2316, n -> n.step(0.01).greater(2.217).legendary(3.087))
                .tags("focusDuration"))
            .affix("mod_item_quantity_helmet_mythic", VaultMod.id("item_quantity"), a -> a
                .range(0.16, 0.2, n -> n.step(0.01).greater(1.278).legendary(1.694))
                .tags("focusItemQuantity", "antiqueAnyLooting"))
            .affix("mod_item_rarity_helmet_mythic", VaultMod.id("item_rarity"), a -> a
                .range(0.31, 0.35, n -> n.step(0.01).greater(1.227).legendary(1.53))
                .tags("focusItemRarity", "antiqueAnyLooting"))
            .affix("mod_mana_regen_helmet_mythic", iskallia.vault.init.ModGearAttributes.MANA_REGEN_ADDITIVE_PERCENTILE, a -> a
                .curve(0.3398, 0.8551, 1.65, n -> n.step(0.01).spread(0.325).greater(1.662).legendary(2.325))
                .tags("focusManaRegen", "antiqueAnyMana"))
            .affix("mod_soul_chance_helmet_mythic", iskallia.vault.init.ModGearAttributes.SOUL_QUANTITY, a -> a
                .curve(0.0528, 0.3705, 0.45, n -> n.step(0.01).greater(1.769).legendary(2.506))
                .tags("focusSoulChance"));
    }

    private void addLeggingsMythicAffixes(Builder b) {
        b
            .affix("base_durability_leggings_mythic", iskallia.vault.init.ModGearAttributes.DURABILITY, a -> a
                .curve(1992.4099, 17500, 2.1, n -> n.step(1))
                .tags("resilientFocusTarget"))
            .affix("base_thorns_damage_flat_leggings_mythic", VaultMod.id("thorns_damage_flat"), a -> a
                .range(30, 50, n -> n.step(0.5)))
            .affix("base_ap_leggings_mythic", iskallia.vault.init.ModGearAttributes.ABILITY_POWER, a -> a
                .range(50, 80, n -> n.step(0.5)))
            .affix("potion_effect_fleetfooted_mythic", iskallia.vault.init.ModGearAttributes.EFFECT, a -> a
                .value(v -> v.addProperty("effectKey", "alexsmobs:fleet_footed"))
                .steps("amplifier", 0, 0, s -> s.band(0, 2, 2).band(1, 3, 3)))
            .affix("mod_resistance_leggings_mythic", VaultMod.id("resistance"), a -> a
                .range(0.14, 0.18, n -> n.step(0.01).greater(1.219).legendary(1.344))
                .tags("focusResistance"))
            .affix("mod_ability_increase_leggings_mythic", iskallia.vault.init.ModGearAttributes.ABILITY_POWER_PERCENT, a -> a
                .curve(0.2995, 0.8713, 0.3, n -> n.step(0.01).greater(2.436).legendary(3.2))
                .tags("focusAbilityDamage"))
            .affix("mod_mana_regen_leggings_mythic", iskallia.vault.init.ModGearAttributes.MANA_REGEN_ADDITIVE_PERCENTILE, a -> a
                .curve(0.3398, 0.8551, 1.65, n -> n.step(0.01).spread(0.325).greater(1.662).legendary(2.325))
                .tags("focusManaRegen", "antiqueAnyMana"))
            .affix("mod_soul_chance_leggings_mythic", iskallia.vault.init.ModGearAttributes.SOUL_QUANTITY, a -> a
                .curve(0.0528, 0.3705, 0.45, n -> n.step(0.01).greater(1.769).legendary(2.506))
                .tags("focusSoulChance"));
    }

    private void addLootSackMythicAffixes(Builder b) {
        b
            .affix("base_durability_loot_sack_mythic", iskallia.vault.init.ModGearAttributes.DURABILITY, a -> a
                .curve(15238.3068, 39401.622, 1.4, n -> n.step(1))
                .tags("resilientFocusTarget"))
            .affix("mod_effect_haste_mythic", iskallia.vault.init.ModGearAttributes.EFFECT, a -> a
                .value(v -> v.addProperty("effectKey", "minecraft:haste"))
                .steps("amplifier", 0, 0, s -> s.band(20, 2, 2).band(50, 3, 3))
                .tags("noLegendary"))
            .affix("mod_mining_speed_mythic", VaultMod.id("mining_speed"), a -> a
                .curve(18.8474, 55, 0.75, n -> n.step(0.1).greater(1.561).legendary(2.184))
                .tags("focusMiningSpeed"))
            .affix("mod_reach_mythic", VaultMod.id("reach"), a -> a
                .curve(0.2952, 1.6, 1.45, n -> n.step(0.01).greater(1.203).legendary(1.572))
                .tags("focusReach"))
            .affix("base_movement_loot_sack_mythic", VaultMod.id("movement_speed"), a -> a
                .curve(0.0695, 0.3363, 2.5, n -> n.step(0.01).greater(1.5).legendary(1.75))
                .tags("focusMovement", "noLegendary"))
            .affix("mod_item_quantity_loot_sack_mythic", VaultMod.id("item_quantity"), a -> a
                .curve(0.0676, 0.325, 2.6, n -> n.step(0.01).greater(1.297).legendary(1.594))
                .tags("focusItemQuantity"))
            .affix("mod_item_rarity_loot_sack_mythic", VaultMod.id("item_rarity"), a -> a
                .curve(0.1085, 0.375, 2.3, n -> n.step(0.01).greater(1.331).legendary(1.785))
                .tags("focusItemRarity"))
            .affix("copiously_mythic", VaultMod.id("copiously"), a -> a
                .curve(0.0352, 0.27, 1.45, n -> n.step(0.001).greater(1.217).legendary(1.543))
                .tags("focusCopiously"))
            .affix("mod_trap_disarming_loot_sack_mythic", VaultMod.id("trap_disarming"), a -> a
                .curve(0.1868, 0.8518, 1.85, n -> n.step(0.01).greater(1.798).legendary(2.373))
                .tags("focusTrapDisarming"));
    }

    private void addMagnetMythicAffixes(Builder b) {
        b
            .affix("base_durability_magnet_mythic", iskallia.vault.init.ModGearAttributes.DURABILITY, a -> a
                .curve(38111.6458, 53000, 1.1, n -> n.step(1))
                .tags("resilientFocusTarget"))
            .affix("base_range_mythic", VaultMod.id("range"), a -> a
                .curve(4.4214, 35.3215, 2.15, n -> n.step(0.1)))
            .affix("base_velocity_mythic", VaultMod.id("velocity"), a -> a
                .range(0.24, 0.3, n -> n.step(0.01)))
            .affix("base_endergized_mythic", VaultMod.id("endergized"), a -> a
                .value(v -> v.addProperty("flag", true)))
            .affix("base_no_endergized_mythic", VaultMod.id("endergized"), a -> a
                .value(v -> v.addProperty("flag", false)))
            .affix("mod_mining_speed_magnet_mythic", VaultMod.id("mining_speed"), a -> a
                .curve(7.5389, 22, 0.75, n -> n.step(0.1).greater(1.561).legendary(2.184))
                .tags("focusMiningSpeed"))
            .affix("mod_range_mythic", VaultMod.id("range"), a -> a
                .range(9, 11, n -> n.step(0.1).greater(1.205).legendary(1.555))
                .tags("focusMagnetRange"))
            .affix("mod_velocity_mythic", VaultMod.id("velocity"), a -> a
                .range(0.18, 0.23, n -> n.step(0.01).greater(1.22).legendary(1.439))
                .tags("focusMagnetVelocity"))
            .affix("mod_item_quantity_magnet_mythic", VaultMod.id("item_quantity"), a -> a
                .curve(0.1267, 0.6095, 2.6, n -> n.step(0.01).greater(1.297).legendary(1.594))
                .tags("focusItemQuantity"))
            .affix("copiously_magnet_mythic", VaultMod.id("copiously"), a -> a
                .curve(0.0333, 0.255, 1.45, n -> n.step(0.001).greater(1.217).legendary(1.543))
                .tags("focusCopiously"))
            .affix("mod_soul_chance_magnet_mythic", iskallia.vault.init.ModGearAttributes.SOUL_QUANTITY, a -> a
                .curve(0.0499, 0.3505, 0.45, n -> n.step(0.01).greater(1.769).legendary(2.506))
                .tags("focusSoulChance"))
            .affix("mod_trap_disarming_magnet_mythic", VaultMod.id("trap_disarming"), a -> a
                .curve(0.1351, 0.6159, 1.85, n -> n.step(0.01).greater(1.798).legendary(2.373))
                .tags("focusTrapDisarming"));
    }

    private void addPlushieMythicAffixes(Builder b) {
        b
            .affix("base_durability_plushie_mythic", iskallia.vault.init.ModGearAttributes.DURABILITY, a -> a
                .curve(12698.589, 32834.685, 1.4, n -> n.step(1))
                .tags("resilientFocusTarget"))
            .affix("potion_effect_plush_nv_mythic", iskallia.vault.init.ModGearAttributes.EFFECT, a -> a
                .value(v -> {
                    v.addProperty("effectKey", "minecraft:night_vision");
                    v.addProperty("amplifier", 1);
                }))
            .affix("potion_effect_plush_sf_mythic", iskallia.vault.init.ModGearAttributes.EFFECT, a -> a
                .value(v -> {
                    v.addProperty("effectKey", "minecraft:slow_falling");
                    v.addProperty("amplifier", 2);
                }))
            .affix("potion_effect_plush_cl_mythic", iskallia.vault.init.ModGearAttributes.EFFECT, a -> a
                .value(v -> {
                    v.addProperty("effectKey", "alexsmobs:clinging");
                    v.addProperty("amplifier", 1);
                }))
            .affix("potion_effect_plush_jb_mythic", iskallia.vault.init.ModGearAttributes.EFFECT, a -> a
                .value(v -> v.addProperty("effectKey", "minecraft:jump_boost"))
                .steps("amplifier", 0, 0, s -> s.band(0, 3, 3).band(65, 4, 4).band(80, 5, 5)))
            .affix("potion_effect_plush_explosion_mythic", iskallia.vault.init.ModGearAttributes.EFFECT, a -> a
                .value(v -> {
                    v.addProperty("effectKey", "cofh_core:explosion_resistance");
                    v.addProperty("amplifier", 10);
                }))
            .affix("potion_effect_plush_breathing_mythic", iskallia.vault.init.ModGearAttributes.EFFECT, a -> a
                .value(v -> {
                    v.addProperty("effectKey", "minecraft:water_breathing");
                    v.addProperty("amplifier", 1);
                }))
            .affix("potion_effect_plush_saturation_mythic", iskallia.vault.init.ModGearAttributes.EFFECT, a -> a
                .value(v -> {
                    v.addProperty("effectKey", "minecraft:saturation");
                    v.addProperty("amplifier", 3);
                }))
            .affix("potion_effect_plush_luck_mythic", iskallia.vault.init.ModGearAttributes.EFFECT, a -> a
                .value(v -> {
                    v.addProperty("effectKey", "minecraft:luck");
                    v.addProperty("amplifier", 1);
                }))
            .affix("base_critical_hit_mitigation_plushie_mythic", VaultMod.id("critical_hit_mitigation"), a -> a
                .curve(0.1127, 0.4, 1.05, n -> n.step(0.01).greater(1.197).legendary(1.324)))
            .affix("base_ap_plushie_mythic", iskallia.vault.init.ModGearAttributes.ABILITY_POWER, a -> a
                .curve(217.5958, 1596.0756, 0.95, n -> n.step(0.5)))
            .affix("mod_damage_increase_plushie_mythic", VaultMod.id("damage_increase"), a -> a
                .curve(0.5446, 1.3695, 0.3, n -> n.step(0.01).greater(2.439).legendary(3.2))
                .tags("focusDamage"))
            .affix("base_movement_plushie_mythic", VaultMod.id("movement_speed"), a -> a
                .curve(0.0427, 0.2065, 2.5, n -> n.step(0.01).greater(1.5).legendary(1.75))
                .tags("focusMovement"))
            .affix("mod_on_hit_chain_plushie_mythic", iskallia.vault.init.ModGearAttributes.ON_HIT_CHAIN, a -> a
                .curve(0.8, 4, 1.35, n -> n.step(1).greater(1.267).legendary(1.667))
                .tags("focusChaining"))
            .affix("mod_damage_champion_plushie_mythic", iskallia.vault.init.ModGearAttributes.DAMAGE_CHAMPION, a -> a
                .curve(0.7568, 2.6658, 1.5, n -> n.step(0.01).greater(1.437).legendary(1.841))
                .tags("focusDamageChampion"))
            .affix("mod_damage_dungeon_plushie_mythic", iskallia.vault.init.ModGearAttributes.DAMAGE_DUNGEON, a -> a
                .curve(0.7568, 2.6658, 1.5, n -> n.step(0.01).greater(1.437).legendary(1.841))
                .tags("focusDamageDungeon"))
            .affix("mod_damage_assassin_plushie_mythic", iskallia.vault.init.ModGearAttributes.DAMAGE_ASSASSIN, a -> a
                .curve(0.7568, 2.6658, 1.5, n -> n.step(0.01).greater(1.437).legendary(1.841))
                .tags("focusDamageAssassin"))
            .affix("mod_damage_horde_plushie_mythic", iskallia.vault.init.ModGearAttributes.DAMAGE_HORDE, a -> a
                .curve(0.7568, 2.6658, 1.5, n -> n.step(0.01).greater(1.437).legendary(1.841))
                .tags("focusDamageHorde"))
            .affix("mod_damage_tank_plushie_mythic", iskallia.vault.init.ModGearAttributes.DAMAGE_TANK, a -> a
                .curve(0.7568, 2.6658, 1.5, n -> n.step(0.01).greater(1.437).legendary(1.841))
                .tags("focusDamageTank"))
            .affix("mod_damage_dweller_plushie_mythic", iskallia.vault.init.ModGearAttributes.DAMAGE_DWELLER, a -> a
                .curve(0.7568, 2.6658, 1.5, n -> n.step(0.01).greater(1.437).legendary(1.841))
                .tags("focusDamageDweller"))
            .affix("mod_resistance_plushie_mythic", VaultMod.id("resistance"), a -> a
                .range(0.14, 0.18, n -> n.step(0.01).greater(1.25).legendary(1.437))
                .tags("focusResistance"))
            .affix("mod_vulnerable_cloud_mythic", VaultMod.id("effect_cloud_when_hit"), a -> a
                .value(v -> {
                    v.addProperty("tooltipDisplayName", "Vulnerability IV");
                    v.addProperty("potion", "minecraft:empty");
                    v.add("additionalEffects", JsonParser.parseString("[{\"effect\": \"the_vault:vulnerable\", \"duration\": 140, \"amplifier\": 3, \"showParticles\": true, \"showIcon\": true}]"));
                    v.addProperty("duration", 200);
                    v.addProperty("radius", 4.0);
                    v.addProperty("color", 12809569);
                    v.addProperty("affectsOwner", false);
                    v.addProperty("triggerChance", 0.02);
                })
                .tags("focusVulnerableCloud"))
            .affix("mod_attack_speed_percent_plushie_mythic", iskallia.vault.init.ModGearAttributes.ATTACK_SPEED_PERCENT, a -> a
                .curve(0.0832, 0.255, 1.7, n -> n.step(0.01).greater(1.217).legendary(1.435))
                .tags("focusAttackSpeedPercent", "noLegendary"))
            .affix("mod_on_hit_stun_mythic", iskallia.vault.init.ModGearAttributes.ON_HIT_STUN, a -> a
                .curve(0.0439, 0.16, 0.85, n -> n.step(0.01).greater(1.927).legendary(2.762))
                .tags("focusStun"))
            .affix("mod_mana_regen_plushie_mythic", iskallia.vault.init.ModGearAttributes.MANA_REGEN_ADDITIVE_PERCENTILE, a -> a
                .curve(0.3398, 0.8551, 1.65, n -> n.step(0.01).spread(0.325).greater(1.662).legendary(2.325))
                .tags("focusManaRegen"))
            .affix("mod_lucky_hit_chance_plushie_mythic", iskallia.vault.init.ModGearAttributes.LUCKY_HIT_CHANCE, a -> a
                .range(0.0232, 0.1158, n -> n.step(0.01).greater(2.087).legendary(2.824))
                .tags("focusLuckyHitChance"));
    }

    private void addRangMythicAffixes(Builder b) {
        b
            .affix("base_durability_rang_mythic", iskallia.vault.init.ModGearAttributes.DURABILITY, a -> a
                .curve(3016.689, 26496.5847, 2.1, n -> n.step(1))
                .tags("resilientFocusTarget"))
            .affix("base_attack_damage_rang_mythic", iskallia.vault.init.ModGearAttributes.ATTACK_DAMAGE, a -> a
                .curve(57.732, 456.3039, 1.85, n -> n.step(1)))
            .affix("base_attack_speed_rang_mythic", iskallia.vault.init.ModGearAttributes.ATTACK_SPEED, a -> a
                .range(-2.4, -2.2, n -> n.step(0.01)))
            .affix("base_range_rang_mythic", VaultMod.id("range"), a -> a
                .curve(5.3221, 42.5166, 2.15, n -> n.step(0.1)))
            .affix("base_velocity_rang_mythic", VaultMod.id("velocity"), a -> a
                .curve(0.0307, 0.115, 0.7, n -> n.step(0.01)))
            .affix("mod_lucky_hit_chance_rang_mythic", iskallia.vault.init.ModGearAttributes.LUCKY_HIT_CHANCE, a -> a
                .range(0.0191, 0.0956, n -> n.step(0.01).greater(2.087).legendary(2.824))
                .tags("focusLuckyHitChance"))
            .affix("mod_piercing_mythic", VaultMod.id("piercing"), a -> a
                .curve(1.3, 6.5, 0.75, n -> n.step(1).greater(1.2).legendary(1.4))
                .tags("focusPiercing"))
            .affix("mod_returning_damage_mythic", VaultMod.id("returning_damage"), a -> a
                .curve(0.2872, 0.695, 0.55, n -> n.step(0.01).greater(1.165).legendary(1.446))
                .tags("focusReturnDamage"))
            .affix("mod_on_hit_ricochet_mythic", VaultMod.id("ricochet"), a -> a
                .curve(2.75, 5.5, 1.05, n -> n.step(1).greater(1.2).legendary(1.6))
                .tags("focusChaining"))
            .affix("mod_damage_illagers_rang_mythic", VaultMod.id("damage_illagers"), a -> a
                .curve(0.1989, 1, 0.95, n -> n.step(0.01).greater(1.426).legendary(1.994))
                .tags("focusDamageIllager"))
            .affix("mod_damage_spiders_rang_mythic", VaultMod.id("damage_spiders"), a -> a
                .curve(0.1989, 1, 0.95, n -> n.step(0.01).greater(1.426).legendary(1.994))
                .tags("focusDamageSpiders", "noLegendary"))
            .affix("mod_damage_undead_rang_mythic", VaultMod.id("damage_undead"), a -> a
                .curve(0.1989, 1, 0.95, n -> n.step(0.01).greater(1.426).legendary(1.994))
                .tags("focusDamageUndead", "noLegendary"))
            .affix("mod_damage_nether_rang_mythic", VaultMod.id("damage_nether"), a -> a
                .curve(0.1989, 1, 0.95, n -> n.step(0.01).greater(1.426).legendary(1.994))
                .tags("focusDamageNether", "noLegendary"))
            .affix("mod_healing_cloud_rang_mythic", iskallia.vault.init.ModGearAttributes.EFFECT_CLOUD, a -> a
                .value(v -> {
                    v.addProperty("tooltipDisplayName", "Healing IV");
                    v.addProperty("potion", "minecraft:empty");
                    v.add("additionalEffects", JsonParser.parseString("[{\"effect\": \"minecraft:instant_health\", \"duration\": 20, \"amplifier\": 0, \"showParticles\": true, \"showIcon\": true}]"));
                    v.addProperty("duration", 200);
                    v.addProperty("radius", 5.0);
                    v.addProperty("color", 16150747);
                    v.addProperty("affectsOwner", true);
                    v.addProperty("triggerChance", 0.02);
                })
                .tags("focusHealingCloud"))
            .affix("mod_poison_cloud_rang_mythic", iskallia.vault.init.ModGearAttributes.EFFECT_CLOUD, a -> a
                .value(v -> {
                    v.addProperty("tooltipDisplayName", "Poison IV");
                    v.addProperty("potion", "minecraft:empty");
                    v.add("additionalEffects", JsonParser.parseString("[{\"effect\": \"minecraft:poison\", \"duration\": 60, \"amplifier\": 9, \"showParticles\": true, \"showIcon\": true}]"));
                    v.addProperty("duration", 240);
                    v.addProperty("radius", 4.0);
                    v.addProperty("color", 4236591);
                    v.addProperty("affectsOwner", false);
                    v.addProperty("triggerChance", 0.05);
                })
                .tags("focusPoisonCloud"))
            .affix("mod_slowness_cloud_rang_mythic", iskallia.vault.init.ModGearAttributes.EFFECT_CLOUD, a -> a
                .value(v -> {
                    v.addProperty("tooltipDisplayName", "Slowness IV");
                    v.addProperty("potion", "minecraft:empty");
                    v.add("additionalEffects", JsonParser.parseString("[{\"effect\": \"minecraft:slowness\", \"duration\": 140, \"amplifier\": 1, \"showParticles\": true, \"showIcon\": true}]"));
                    v.addProperty("duration", 240);
                    v.addProperty("radius", 4.0);
                    v.addProperty("color", 7400423);
                    v.addProperty("affectsOwner", false);
                    v.addProperty("triggerChance", 0.05);
                })
                .tags("focusSlownessCloud"))
            .affix("mod_fear_cloud_rang_mythic", iskallia.vault.init.ModGearAttributes.EFFECT_CLOUD, a -> a
                .value(v -> {
                    v.addProperty("tooltipDisplayName", "Fear IV");
                    v.addProperty("potion", "minecraft:empty");
                    v.add("additionalEffects", JsonParser.parseString("[{\"effect\": \"the_vault:taunt_repel_mob\", \"duration\": 60, \"amplifier\": 0, \"showParticles\": true, \"showIcon\": true}]"));
                    v.addProperty("duration", 260);
                    v.addProperty("radius", 4.0);
                    v.addProperty("color", 2818160);
                    v.addProperty("affectsOwner", false);
                    v.addProperty("triggerChance", 0.05);
                })
                .tags("focusFearCloud"))
            .affix("mod_chilling_cloud_rang_mythic", iskallia.vault.init.ModGearAttributes.EFFECT_CLOUD, a -> a
                .value(v -> {
                    v.addProperty("tooltipDisplayName", "Chilling IV");
                    v.addProperty("potion", "minecraft:empty");
                    v.add("additionalEffects", JsonParser.parseString("[{\"effect\": \"the_vault:chilled\", \"duration\": 140, \"amplifier\": 1, \"showParticles\": true, \"showIcon\": true}]"));
                    v.addProperty("duration", 240);
                    v.addProperty("radius", 4.0);
                    v.addProperty("color", 3138042);
                    v.addProperty("affectsOwner", false);
                    v.addProperty("triggerChance", 0.05);
                })
                .tags("focusChillingCloud"))
            .affix("mod_echoing_chance_rang_mythic", ModGearAttributes.ECHOING_CHANCE, a -> a
                .curve(0.0506, 0.18, 2.1, n -> n.step(0.01).greater(1.125).legendary(1.281))
                .tags("focusEchoingChance"));
    }

    private void addRodMythicAffixes(Builder b) {
        b
            .affix("base_durability_rod_mythic", iskallia.vault.init.ModGearAttributes.DURABILITY, a -> a
                .curve(3016.689, 26496.5847, 2.1, n -> n.step(1)))
            .affix("base_attack_damage_rod_mythic", iskallia.vault.init.ModGearAttributes.ATTACK_DAMAGE, a -> a
                .curve(114.6148, 905.8956, 1.85, n -> n.step(1)))
            .affix("base_attack_speed_rod_mythic", iskallia.vault.init.ModGearAttributes.ATTACK_SPEED, a -> a
                .range(-2.45, -2.35, n -> n.step(0.01)))
            .affix("mod_soul_chance_rod_mythic", iskallia.vault.init.ModGearAttributes.SOUL_QUANTITY, a -> a
                .curve(0.0556, 0.3902, 0.45, n -> n.step(0.01).greater(1.769).legendary(2.506))
                .tags("focusSoulChance"))
            .affix("mod_double_hit_chance_rod_mythic", iskallia.vault.init.ModGearAttributes.DOUBLE_HIT_CHANCE, a -> a
                .curve(0.3857, 0.9771, 0.95, n -> n.step(0.05)))
            .affix("mod_lucky_hit_rod_mythic", iskallia.vault.init.ModGearAttributes.LUCKY_HIT_CHANCE, a -> a
                .range(0.0255, 0.1273, n -> n.step(0.01).greater(2.087).legendary(2.824))
                .tags("focusLuckyHitChance"))
            .affix("mod_on_hit_aoe_rod_mythic", iskallia.vault.init.ModGearAttributes.ON_HIT_AOE, a -> a
                .range(4, 5, n -> n.step(1).greater(1.222).legendary(1.444)))
            .affix("mod_on_hit_chain_rod_mythic", iskallia.vault.init.ModGearAttributes.ON_HIT_CHAIN, a -> a
                .curve(2, 10, 1.35, n -> n.step(1).greater(1.267).legendary(1.667))
                .tags("focusChaining"))
            .affix("mod_champion_damage_rod_mythic", iskallia.vault.init.ModGearAttributes.DAMAGE_CHAMPION, a -> a
                .curve(0.597, 2.103, 1.5, n -> n.step(0.01).greater(1.437).legendary(1.841))
                .tags("focusDamageChampion"))
            .affix("mod_dungeon_damage_rod_mythic", iskallia.vault.init.ModGearAttributes.DAMAGE_DUNGEON, a -> a
                .curve(0.597, 2.103, 1.5, n -> n.step(0.01).greater(1.437).legendary(1.841))
                .tags("focusDamageDungeon"))
            .affix("mod_tank_damage_rod_mythic", iskallia.vault.init.ModGearAttributes.DAMAGE_TANK, a -> a
                .curve(0.597, 2.103, 1.5, n -> n.step(0.01).greater(1.437).legendary(1.841))
                .tags("focusDamageTank"))
            .affix("mod_dweller_damage_rod_mythic", iskallia.vault.init.ModGearAttributes.DAMAGE_DWELLER, a -> a
                .curve(0.597, 2.103, 1.5, n -> n.step(0.01).greater(1.437).legendary(1.841))
                .tags("focusDamageDweller"))
            .affix("mod_assassin_damage_rod_mythic", iskallia.vault.init.ModGearAttributes.DAMAGE_ASSASSIN, a -> a
                .curve(0.597, 2.103, 1.5, n -> n.step(0.01).greater(1.437).legendary(1.841))
                .tags("focusDamageAssassin"))
            .affix("mod_horde_damage_rod_mythic", iskallia.vault.init.ModGearAttributes.DAMAGE_HORDE, a -> a
                .curve(0.597, 2.103, 1.5, n -> n.step(0.01).greater(1.437).legendary(1.841))
                .tags("focusDamageHorde"))
            .affix("mod_attack_damage_rod_mythic", iskallia.vault.init.ModGearAttributes.ATTACK_DAMAGE, a -> a
                .curve(24.4393, 175.9238, 1.55, n -> n.step(0.5).greater(1.495).legendary(2.491))
                .tags("focusAttackDamage"))
            .affix("mod_hit_hearts_mythic", iskallia.vault.init.ModGearAttributes.HIT_HEARTS, a -> a
                .curve(0.0718, 0.2692, 1.45, n -> n.step(0.01).greater(1.333).legendary(1.911))
                .tags("focusHitHearts"))
            .affix("mod_poison_cloud_rod_mythic", iskallia.vault.init.ModGearAttributes.EFFECT_CLOUD, a -> a
                .value(v -> {
                    v.addProperty("tooltipDisplayName", "Poison IV");
                    v.addProperty("potion", "minecraft:empty");
                    v.add("additionalEffects", JsonParser.parseString("[{\"effect\": \"minecraft:poison\", \"duration\": 60, \"amplifier\": 7}]"));
                    v.addProperty("duration", 240);
                    v.addProperty("radius", 4.0);
                    v.addProperty("color", 5149489);
                    v.addProperty("affectsOwner", false);
                    v.addProperty("triggerChance", 0.03);
                }))
            .affix("mod_slowness_cloud_rod_mythic", iskallia.vault.init.ModGearAttributes.EFFECT_CLOUD, a -> a
                .value(v -> {
                    v.addProperty("tooltipDisplayName", "Slowness IV");
                    v.addProperty("potion", "minecraft:empty");
                    v.add("additionalEffects", JsonParser.parseString("[{\"effect\": \"minecraft:slowness\", \"duration\": 180, \"amplifier\": 3}]"));
                    v.addProperty("duration", 200);
                    v.addProperty("radius", 4.0);
                    v.addProperty("color", 5926017);
                    v.addProperty("affectsOwner", false);
                    v.addProperty("triggerChance", 0.03);
                }))
            .affix("mod_chill_cloud_rod_mythic", iskallia.vault.init.ModGearAttributes.EFFECT_CLOUD, a -> a
                .value(v -> {
                    v.addProperty("tooltipDisplayName", "Chilling IV");
                    v.addProperty("potion", "minecraft:empty");
                    v.add("additionalEffects", JsonParser.parseString("[{\"effect\": \"the_vault:chilled\", \"duration\": 140, \"amplifier\": 0}]"));
                    v.addProperty("duration", 240);
                    v.addProperty("radius", 4.0);
                    v.addProperty("color", 65526);
                    v.addProperty("affectsOwner", false);
                    v.addProperty("triggerChance", 0.03);
                }))
            .affix("mod_fear_cloud_rod_mythic", iskallia.vault.init.ModGearAttributes.EFFECT_CLOUD, a -> a
                .value(v -> {
                    v.addProperty("tooltipDisplayName", "Fear IV");
                    v.addProperty("potion", "minecraft:empty");
                    v.add("additionalEffects", JsonParser.parseString("[{\"effect\": \"the_vault:taunt_repel_mob\", \"duration\": 120, \"amplifier\": 0}]"));
                    v.addProperty("duration", 240);
                    v.addProperty("radius", 4.0);
                    v.addProperty("color", -12566464);
                    v.addProperty("affectsOwner", false);
                    v.addProperty("triggerChance", 0.03);
                }));
    }

    private void addScepterMythicAffixes(Builder b) {
        b
            .affix("base_durability_scepter_mythic", iskallia.vault.init.ModGearAttributes.DURABILITY, a -> a
                .curve(2260.5667, 19855.3111, 2.1, n -> n.step(1))
                .tags("resilientFocusTarget"))
            .affix("base_ability_power_mythic", iskallia.vault.init.ModGearAttributes.ABILITY_POWER, a -> a
                .curve(186.4891, 1367.9062, 0.95, n -> n.step(0.5)))
            .affix("base_attack_speed_scepter_mythic", iskallia.vault.init.ModGearAttributes.ATTACK_SPEED, a -> a
                .range(-2.24, -2.19, n -> n.step(0.01)))
            .affix("base_sparkles_type_mythic", ModGearAttributes.SCEPTER_SPARKLES, a -> a
                .value(v -> v.addProperty("flag", true)))
            .affix("base_beam_type_mythic", ModGearAttributes.SCEPTER_BEAM, a -> a
                .value(v -> v.addProperty("flag", true)))
            .affix("base_invoke_type_fireball_mythic", ModGearAttributes.SCEPTER_INVOKE, a -> a
                .value(v -> v.addProperty("abilityId", "Fireball_Base"))
                .range(16, 30, n -> n.step(1).container("level"))
                .range(45, 85, n -> n.step(10).container("chargeTicks")))
            .affix("base_invoke_type_nova_mythic", ModGearAttributes.SCEPTER_INVOKE, a -> a
                .value(v -> v.addProperty("abilityId", "Nova_Base"))
                .range(16, 30, n -> n.step(1).container("level"))
                .range(35, 75, n -> n.step(10).container("chargeTicks")))
            .affix("base_invoke_type_implode_mythic", ModGearAttributes.SCEPTER_INVOKE, a -> a
                .value(v -> v.addProperty("abilityId", "Mana_Shield_Implode"))
                .range(16, 30, n -> n.step(1).container("level"))
                .range(50, 80, n -> n.step(10).container("chargeTicks")))
            .affix("base_invoke_type_arcane_prism_mythic", ModGearAttributes.SCEPTER_INVOKE, a -> a
                .value(v -> v.addProperty("abilityId", "Arcane_Prism"))
                .range(16, 30, n -> n.step(1).container("level"))
                .range(45, 85, n -> n.step(10).container("chargeTicks")))
            .affix("base_invoke_type_lightning_ball_mythic", ModGearAttributes.SCEPTER_INVOKE, a -> a
                .value(v -> v.addProperty("abilityId", "Chain_Lightning_Orbs"))
                .range(16, 30, n -> n.step(1).container("level"))
                .range(50, 80, n -> n.step(10).container("chargeTicks")))
            .affix("base_invoke_type_charged_bolts_mythic", ModGearAttributes.SCEPTER_INVOKE, a -> a
                .value(v -> v.addProperty("abilityId", "Chain_Lightning_Charged_Bolts"))
                .range(16, 30, n -> n.step(1).container("level"))
                .range(30, 65, n -> n.step(10).container("chargeTicks")))
            .affix("base_invoke_type_necromancy_mythic", ModGearAttributes.SCEPTER_INVOKE, a -> a
                .value(v -> v.addProperty("abilityId", "Necromancy_Base"))
                .range(16, 30, n -> n.step(1).container("level"))
                .range(30, 65, n -> n.step(10).container("chargeTicks")))
            .affix("base_magibash_type_mythic", ModGearAttributes.SCEPTER_MAGIBASH, a -> a
                .value(v -> v.addProperty("flag", true)))
            .affix("base_weapon_type_mythic", ModGearAttributes.WEAPON_TYPE, a -> a
                .value(v -> v.addProperty("value", "Wand"))
                .tags("weaponType"))
            .affix("mod_ability_power_mythic", iskallia.vault.init.ModGearAttributes.ABILITY_POWER, a -> a
                .curve(97.0356, 698.5007, 1.55, n -> n.step(0.5).greater(1.495).legendary(2.491))
                .tags("focusAP", "focusAbilityDamage"))
            .affix("mod_ability_power_percent_mythic", iskallia.vault.init.ModGearAttributes.ABILITY_POWER_PERCENT, a -> a
                .curve(0.3761, 1.0942, 0.3, n -> n.step(0.01).greater(2.436).legendary(3.2))
                .tags("focusAbilityDamage"))
            .affix("mod_soul_chance_scepter_mythic", iskallia.vault.init.ModGearAttributes.SOUL_QUANTITY, a -> a
                .curve(0.0594, 0.4172, 0.45, n -> n.step(0.01).greater(1.769).legendary(2.506))
                .tags("focusSoulChance"))
            .affix("mod_effect_radius_mythic", iskallia.vault.init.ModGearAttributes.AREA_OF_EFFECT, a -> a
                .curve(0.1065, 0.175, 1.25, n -> n.step(0.01).spread(0.3).greater(2.043).legendary(2.565))
                .tags("focusEffectRadius"))
            .affix("mod_healing_effect_mythic", iskallia.vault.init.ModGearAttributes.HEALING_EFFECTIVENESS, a -> a
                .curve(0.235, 0.3563, 1.2, n -> n.step(0.01).spread(0.3).greater(2.191).legendary(3))
                .tags("focusHealingEff"))
            .affix("mod_cooldown_reduction_scepter_mythic", VaultMod.id("cooldown_speed"), a -> a
                .curve(0.38, 1.3224, 1, n -> n.step(0.01).greater(1.887).legendary(2.559))
                .tags("focusCooldown"))
            .affix("mod_attack_speed_percent_scepter_mythic", iskallia.vault.init.ModGearAttributes.ATTACK_SPEED_PERCENT, a -> a
                .curve(0.088, 0.27, 1.7, n -> n.step(0.01).greater(1.217).legendary(1.435))
                .tags("focusAttackSpeedPercent", "noLegendary"))
            .affix("mod_mana_regen_scepter_mythic", iskallia.vault.init.ModGearAttributes.MANA_REGEN_ADDITIVE_PERCENTILE, a -> a
                .curve(0.4509, 1.1347, 1.65, n -> n.step(0.01).spread(0.325).greater(1.662).legendary(2.325))
                .tags("focusManaRegen"))
            .affix("mod_stun_chance_mythic", iskallia.vault.init.ModGearAttributes.ON_HIT_STUN, a -> a
                .curve(0.0549, 0.2, 0.85, n -> n.step(0.01).greater(1.927).legendary(2.762))
                .tags("focusStun"))
            .affix("mod_effect_duration_scepter_mythic", iskallia.vault.init.ModGearAttributes.EFFECT_DURATION, a -> a
                .range(0.0453, 0.3019, n -> n.step(0.01).greater(2.217).legendary(3.087))
                .tags("focusDuration", "focusEffectDuration"))
            .affix("mod_ability_cooldown_skip_mythic", iskallia.vault.init.ModGearAttributes.ABILITY_COOLDOWN_SKIP_CHANCE, a -> a
                .range(0.24, 0.3, n -> n.step(0.01).greater(1.296).legendary(1.556))
                .tags("focusAbilitySkip"))
            .affix("mod_hexing_chance_mythic", ModGearAttributes.HEXING_CHANCE, a -> a
                .range(0.24, 0.3, n -> n.step(0.01).greater(1.296).legendary(1.556))
                .tags("focusHexingChance"))
            .affix("mod_fire_element_mythic", ModGearAttributes.FIRE_ELEMENT, a -> a
                .value(v -> v.addProperty("flag", true))
                .tags("focusElement"))
            .affix("mod_ice_element_mythic", ModGearAttributes.ICE_ELEMENT, a -> a
                .value(v -> v.addProperty("flag", true))
                .tags("focusElement"))
            .affix("mod_poison_element_mythic", ModGearAttributes.POISON_ELEMENT, a -> a
                .value(v -> v.addProperty("flag", true))
                .tags("focusElement"))
            .affix("mod_lightning_element_mythic", ModGearAttributes.LIGHTNING_ELEMENT, a -> a
                .value(v -> v.addProperty("flag", true))
                .tags("focusElement"));
    }

    private void addShieldMythicAffixes(Builder b) {
        b
            .affix("base_durability_shield_mythic", iskallia.vault.init.ModGearAttributes.DURABILITY, a -> a
                .curve(5801.147, 15000, 1.4, n -> n.step(1))
                .tags("resilientFocusTarget"))
            .affix("base_block_mythic", VaultMod.id("block"), a -> a
                .curve(0.0844, 0.315, 1.05, n -> n.step(0.01)))
            .affix("base_thorns_damage_flat_shield_mythic", VaultMod.id("thorns_damage_flat"), a -> a
                .curve(44.2918, 262.4927, 1.35, n -> n.step(0.5)))
            .affix("mod_health_shield_mythic", VaultMod.id("health"), a -> a
                .curve(3.75, 9, 0.95, n -> n.step(1).greater(1.167).legendary(1.333))
                .tags("focusHealth"))
            .affix("mod_thorns_damage_mythic", VaultMod.id("thorns_damage_flat"), a -> a
                .curve(24.4595, 225.3416, 1.75, n -> n.step(0.5).greater(1.725).legendary(2.26))
                .tags("focusThornsDamage"))
            .affix("mod_resistance_shield_mythic", VaultMod.id("resistance"), a -> a
                .range(0.15, 0.2, n -> n.step(0.01).greater(1.286).legendary(1.571))
                .tags("focusResistance"))
            .affix("mod_soul_chance_shield_mythic", iskallia.vault.init.ModGearAttributes.SOUL_QUANTITY, a -> a
                .curve(0.0594, 0.4172, 0.45, n -> n.step(0.01).greater(1.769).legendary(2.506))
                .tags("focusSoulChance"))
            .affix("mod_knockback_resistance_shield_mythic", VaultMod.id("knockback_resistance"), a -> a
                .range(0.1145, 0.4582, n -> n.step(0.01).greater(2.213).legendary(3.339).cap(1))
                .tags("focusKnockbackRes"))
            .affix("mod_weakness_cloud_mythic", VaultMod.id("effect_cloud_when_hit"), a -> a
                .value(v -> {
                    v.addProperty("tooltipDisplayName", "Weakness IV");
                    v.addProperty("potion", "minecraft:empty");
                    v.add("additionalEffects", JsonParser.parseString("[{\"effect\": \"minecraft:weakness\", \"duration\": 140, \"amplifier\": 3, \"showParticles\": true, \"showIcon\": true}]"));
                    v.addProperty("duration", 200);
                    v.addProperty("radius", 4.0);
                    v.addProperty("color", 10906908);
                    v.addProperty("affectsOwner", false);
                    v.addProperty("triggerChance", 0.05);
                })
                .tags("focusWeaknessCloud"))
            .affix("mod_effect_avoidance_shield_mythic", VaultMod.id("effect_list_avoidance"), a -> a
                .value(v -> {
                    v.add("effectKeys", JsonParser.parseString("[\"minecraft:poison\", \"minecraft:wither\", \"minecraft:levitation\", \"minecraft:slowness\", \"minecraft:blindness\", \"minecraft:hunger\", \"the_vault:bleed\", \"the_vault:chilled\", \"the_vault:corruption\"]"));
                    v.addProperty("name", "the_vault.gear_attribute.effect_avoidance.avoidance.bad_effects");
                    v.addProperty("minChance", 0.26);
                    v.addProperty("maxChance", 0.33);
                    v.addProperty("step", 0.01);
                })
                .tags("focusEffAvoidance"))
            .affix("mod_lucky_hit_chance_shield_mythic", iskallia.vault.init.ModGearAttributes.LUCKY_HIT_CHANCE, a -> a
                .range(0.0232, 0.1158, n -> n.step(0.01).greater(2.087).legendary(2.824))
                .tags("focusLuckyHitChance"));
    }

    private void addSwordMythicAffixes(Builder b) {
        b
            .affix("base_durability_sword_mythic", iskallia.vault.init.ModGearAttributes.DURABILITY, a -> a
                .curve(5651.4168, 14000, 0.9, n -> n.step(1))
                .tags("resilientFocusTarget"))
            .affix("base_weapon_type_cutlass_mythic", ModGearAttributes.WEAPON_TYPE, a -> a
                .value(v -> v.addProperty("value", "Cutlass"))
                .tags("weaponType"))
            .affix("base_weapon_type_rapier_mythic", ModGearAttributes.WEAPON_TYPE, a -> a
                .value(v -> v.addProperty("value", "Rapier"))
                .tags("weaponType"))
            .affix("base_weapon_type_sword_mythic", ModGearAttributes.WEAPON_TYPE, a -> a
                .value(v -> v.addProperty("value", "Sword"))
                .tags("weaponType"))
            .affix("base_attack_damage_sword_mythic", iskallia.vault.init.ModGearAttributes.ATTACK_DAMAGE, a -> a
                .curve(99.8571, 789.253, 1.85, n -> n.step(1)))
            .affix("base_attack_speed_sword_mythic", iskallia.vault.init.ModGearAttributes.ATTACK_SPEED, a -> a
                .range(-2.24, -2.19, n -> n.step(0.01)))
            .affix("mod_lucky_hit_chance_sword_mythic", iskallia.vault.init.ModGearAttributes.LUCKY_HIT_CHANCE, a -> a
                .range(0.0232, 0.1158, n -> n.step(0.01).greater(2.087).legendary(2.824))
                .tags("focusLuckyHitChance"))
            .affix("mod_soul_chance_sword_mythic", iskallia.vault.init.ModGearAttributes.SOUL_QUANTITY, a -> a
                .curve(0.0594, 0.4172, 0.45, n -> n.step(0.01).greater(1.769).legendary(2.506))
                .tags("focusSoulChance"))
            .affix("mod_echoing_chance_sword_mythic", ModGearAttributes.ECHOING_CHANCE, a -> a
                .curve(0.0505, 0.1794, 2.1, n -> n.step(0.01).greater(1.125).legendary(1.281))
                .tags("focusEchoingChance"))
            .affix("mod_attack_damage_sword_mythic", iskallia.vault.init.ModGearAttributes.ATTACK_DAMAGE, a -> a
                .curve(20.0945, 144.6485, 1.55, n -> n.step(0.5).greater(1.495).legendary(2.491))
                .tags("focusAttackDamage"))
            .affix("mod_healing_cloud_sword_mythic", iskallia.vault.init.ModGearAttributes.EFFECT_CLOUD, a -> a
                .value(v -> {
                    v.addProperty("tooltipDisplayName", "Healing IV");
                    v.addProperty("potion", "minecraft:empty");
                    v.add("additionalEffects", JsonParser.parseString("[{\"effect\": \"minecraft:instant_health\", \"duration\": 20, \"amplifier\": 0, \"showParticles\": true, \"showIcon\": true}]"));
                    v.addProperty("duration", 200);
                    v.addProperty("radius", 5.0);
                    v.addProperty("color", 16150747);
                    v.addProperty("affectsOwner", true);
                    v.addProperty("triggerChance", 0.02);
                })
                .tags("focusHealingCloud"))
            .affix("mod_poison_cloud_sword_mythic", iskallia.vault.init.ModGearAttributes.EFFECT_CLOUD, a -> a
                .value(v -> {
                    v.addProperty("tooltipDisplayName", "Poison IV");
                    v.addProperty("potion", "minecraft:empty");
                    v.add("additionalEffects", JsonParser.parseString("[{\"effect\": \"minecraft:poison\", \"duration\": 60, \"amplifier\": 9, \"showParticles\": true, \"showIcon\": true}]"));
                    v.addProperty("duration", 240);
                    v.addProperty("radius", 4.0);
                    v.addProperty("color", 4236591);
                    v.addProperty("affectsOwner", false);
                    v.addProperty("triggerChance", 0.05);
                })
                .tags("focusPoisonCloud"))
            .affix("mod_slowness_cloud_sword_mythic", iskallia.vault.init.ModGearAttributes.EFFECT_CLOUD, a -> a
                .value(v -> {
                    v.addProperty("tooltipDisplayName", "Slowness IV");
                    v.addProperty("potion", "minecraft:empty");
                    v.add("additionalEffects", JsonParser.parseString("[{\"effect\": \"minecraft:slowness\", \"duration\": 140, \"amplifier\": 1, \"showParticles\": true, \"showIcon\": true}]"));
                    v.addProperty("duration", 240);
                    v.addProperty("radius", 4.0);
                    v.addProperty("color", 7400423);
                    v.addProperty("affectsOwner", false);
                    v.addProperty("triggerChance", 0.05);
                })
                .tags("focusSlownessCloud"))
            .affix("mod_fear_cloud_sword_mythic", iskallia.vault.init.ModGearAttributes.EFFECT_CLOUD, a -> a
                .value(v -> {
                    v.addProperty("tooltipDisplayName", "Fear IV");
                    v.addProperty("potion", "minecraft:empty");
                    v.add("additionalEffects", JsonParser.parseString("[{\"effect\": \"the_vault:taunt_repel_mob\", \"duration\": 60, \"amplifier\": 0, \"showParticles\": true, \"showIcon\": true}]"));
                    v.addProperty("duration", 260);
                    v.addProperty("radius", 4.0);
                    v.addProperty("color", 2818160);
                    v.addProperty("affectsOwner", false);
                    v.addProperty("triggerChance", 0.05);
                })
                .tags("focusFearCloud"))
            .affix("mod_chilling_cloud_sword_mythic", iskallia.vault.init.ModGearAttributes.EFFECT_CLOUD, a -> a
                .value(v -> {
                    v.addProperty("tooltipDisplayName", "Chilling IV");
                    v.addProperty("potion", "minecraft:empty");
                    v.add("additionalEffects", JsonParser.parseString("[{\"effect\": \"the_vault:chilled\", \"duration\": 140, \"amplifier\": 1, \"showParticles\": true, \"showIcon\": true}]"));
                    v.addProperty("duration", 240);
                    v.addProperty("radius", 4.0);
                    v.addProperty("color", 3138042);
                    v.addProperty("affectsOwner", false);
                    v.addProperty("triggerChance", 0.05);
                })
                .tags("focusChillingCloud"))
            .affix("mod_attack_speed_percent_sword_mythic", iskallia.vault.init.ModGearAttributes.ATTACK_SPEED_PERCENT, a -> a
                .curve(0.088, 0.27, 1.7, n -> n.step(0.01).greater(1.217).legendary(1.435))
                .tags("focusAttackSpeedPercent", "noLegendary"))
            .affix("mod_on_hit_shock_sword_mythic", iskallia.vault.init.ModGearAttributes.SHOCKING_HIT_CHANCE, a -> a
                .curve(0.1389, 0.6167, 1.45, n -> n.step(0.01).greater(1.27).legendary(1.631))
                .tags("focusShocking"));
    }

    private void addTridentMythicAffixes(Builder b) {
        b
            .affix("base_durability_trident_mythic", iskallia.vault.init.ModGearAttributes.DURABILITY, a -> a
                .curve(5333.0752, 13211.3866, 0.9, n -> n.step(1)))
            .affix("base_weapon_type_anchor_trident_mythic", ModGearAttributes.WEAPON_TYPE, a -> a
                .value(v -> v.addProperty("value", "Trident"))
                .tags("weaponType"))
            .affix("base_weapon_type_hammer_trident_mythic", ModGearAttributes.WEAPON_TYPE, a -> a
                .value(v -> v.addProperty("value", "Spear"))
                .tags("weaponType"))
            .affix("base_attack_damage_trident_mythic", iskallia.vault.init.ModGearAttributes.ATTACK_DAMAGE, a -> a
                .curve(108.4663, 857.2984, 1.85, n -> n.step(1)))
            .affix("base_attack_speed_trident_mythic", iskallia.vault.init.ModGearAttributes.ATTACK_SPEED, a -> a
                .range(-2.75, -2.7, n -> n.step(0.01)))
            .affix("trident_loyalty_mythic", ModGearAttributes.TRIDENT_LOYALTY, a -> a
                .curve(1.1667, 3.5, 0.9, n -> n.step(1)))
            .affix("trident_riptide_mythic", VaultMod.id("trident_riptide"), a -> a
                .curve(1.3333, 4, 0.9, n -> n.step(1)))
            .affix("mod_lucky_hit_chance_trident_mythic", iskallia.vault.init.ModGearAttributes.LUCKY_HIT_CHANCE, a -> a
                .range(0.0191, 0.0956, n -> n.step(0.01).greater(2.087).legendary(2.824))
                .tags("focusLuckyHitChance"))
            .affix("mod_soul_chance_trident_mythic", iskallia.vault.init.ModGearAttributes.SOUL_QUANTITY, a -> a
                .curve(0.0547, 0.3838, 0.45, n -> n.step(0.01).greater(1.769).legendary(2.506))
                .tags("focusSoulChance"))
            .affix("mod_trident_windup_mythic", VaultMod.id("trident_wind_up_percent"), a -> a
                .curve(0.1896, 0.575, 0.6, n -> n.step(0.01).greater(1.33).legendary(1.879))
                .tags("focusWindUp"))
            .affix("mod_trident_channeling_chance_mythic", VaultMod.id("trident_channeling_chance"), a -> a
                .curve(0.206, 0.625, 0.6, n -> n.step(0.01).greater(1.495).legendary(1.879))
                .tags("focusChannelingChance"))
            .affix("mod_damage_illagers_trident_mythic", VaultMod.id("damage_illagers"), a -> a
                .curve(0.1989, 1, 0.95, n -> n.step(0.01).greater(1.426).legendary(1.994))
                .tags("focusDamageIllager"))
            .affix("mod_damage_spiders_trident_mythic", VaultMod.id("damage_spiders"), a -> a
                .curve(0.1989, 1, 0.95, n -> n.step(0.01).greater(1.426).legendary(1.994))
                .tags("focusDamageSpiders", "noLegendary"))
            .affix("mod_damage_undead_trident_mythic", VaultMod.id("damage_undead"), a -> a
                .curve(0.1989, 1, 0.95, n -> n.step(0.01).greater(1.426).legendary(1.994))
                .tags("focusDamageUndead", "noLegendary"))
            .affix("mod_damage_nether_trident_mythic", VaultMod.id("damage_nether"), a -> a
                .curve(0.1989, 1, 0.95, n -> n.step(0.01).greater(1.426).legendary(1.994))
                .tags("focusDamageNether", "noLegendary"))
            .affix("mod_attack_damage_trident_mythic", iskallia.vault.init.ModGearAttributes.ATTACK_DAMAGE, a -> a
                .curve(54.9885, 395.8286, 1.55, n -> n.step(0.5).greater(1.495).legendary(2.491))
                .tags("focusAttackDamage"))
            .affix("mod_attack_speed_percent_trident_mythic", iskallia.vault.init.ModGearAttributes.ATTACK_SPEED_PERCENT, a -> a
                .curve(0.1043, 0.32, 1.7, n -> n.step(0.01).greater(1.217).legendary(1.435))
                .tags("focusAttackSpeedPercent", "noLegendary"))
            .affix("mod_attack_range_trident_mythic", iskallia.vault.init.ModGearAttributes.ATTACK_RANGE, a -> a
                .curve(0.1896, 0.575, 0.95, n -> n.step(0.01).greater(1.22).legendary(1.549))
                .tags("focusAttackRange"))
            .affix("mod_on_hit_shock_trident_mythic", iskallia.vault.init.ModGearAttributes.SHOCKING_HIT_CHANCE, a -> a
                .curve(0.0654, 0.29, 1.45, n -> n.step(0.01).greater(1.27).legendary(1.631))
                .tags("focusShocking"));
    }

    private void addWandMythicAffixes(Builder b) {
        b
            .affix("base_durability_wand_mythic", iskallia.vault.init.ModGearAttributes.DURABILITY, a -> a
                .curve(5801.147, 15000, 1.4, n -> n.step(1))
                .tags("resilientFocusTarget"))
            .affix("base_ap_wand_mythic", iskallia.vault.init.ModGearAttributes.ABILITY_POWER, a -> a
                .curve(241.1687, 1768.9838, 0.95, n -> n.step(0.5)))
            .affix("mod_soul_chance_wand_mythic", iskallia.vault.init.ModGearAttributes.SOUL_QUANTITY, a -> a
                .curve(0.0547, 0.3838, 0.45, n -> n.step(0.01).greater(1.769).legendary(2.506))
                .tags("focusSoulChance"))
            .affix("mod_ability_increase_wand_mythic", iskallia.vault.init.ModGearAttributes.ABILITY_POWER_PERCENT, a -> a
                .curve(0.2995, 0.8713, 0.3, n -> n.step(0.01).greater(2.436).legendary(3.2))
                .tags("focusAbilityDamage", "antiqueAnyAbilityPower"))
            .affix("mod_added_ability_level_expunge_wand_mythic", VaultMod.id("added_ability_level"), a -> a
                .value(v -> {
                    v.addProperty("abilityKey", "Expunge");
                    v.addProperty("levelChange", 2);
                })
                .tags("focusAbilityPower", "focusAbilityPowerExpunge"))
            .affix("mod_added_ability_level_nova_wand_mythic", VaultMod.id("added_ability_level"), a -> a
                .value(v -> {
                    v.addProperty("abilityKey", "Nova");
                    v.addProperty("levelChange", 2);
                })
                .tags("focusAbilityPower", "focusAbilityPowerNova"))
            .affix("mod_added_ability_level_totemhatred_mythic", VaultMod.id("added_ability_level"), a -> a
                .value(v -> {
                    v.addProperty("abilityKey", "Totem");
                    v.addProperty("levelChange", 2);
                })
                .tags("focusAbilityPower", "focusAbilityPowerTotem"))
            .affix("mod_added_ability_level_smite_wand_mythic", VaultMod.id("added_ability_level"), a -> a
                .value(v -> {
                    v.addProperty("abilityKey", "Smite");
                    v.addProperty("levelChange", 2);
                })
                .tags("focusAbilityPower", "focusAbilityPowerSmite"))
            .affix("mod_added_ability_level_stonefallsnow_mythic", VaultMod.id("added_ability_level"), a -> a
                .value(v -> {
                    v.addProperty("abilityKey", "Stonefall");
                    v.addProperty("levelChange", 2);
                })
                .tags("focusAbilityPower", "focusAbilityPowerStonefall"))
            .affix("mod_added_ability_level_tauntcharm_mythic", VaultMod.id("added_ability_level"), a -> a
                .value(v -> {
                    v.addProperty("abilityKey", "Taunt");
                    v.addProperty("levelChange", 2);
                })
                .tags("focusAbilityPower", "focusAbilityPowerTaunt"))
            .affix("mod_added_ability_level_fireball_wand_mythic", VaultMod.id("added_ability_level"), a -> a
                .value(v -> {
                    v.addProperty("abilityKey", "Fireball");
                    v.addProperty("levelChange", 2);
                })
                .tags("focusAbilityPower", "focusAbilityPowerFireball"))
            .affix("mod_added_ability_level_battlecry_spectral_mythic", VaultMod.id("added_ability_level"), a -> a
                .value(v -> {
                    v.addProperty("abilityKey", "Battle_Cry");
                    v.addProperty("levelChange", 2);
                })
                .tags("focusAbilityPower", "focusAbilityPowerBattleCrySpectral"))
            .affix("mod_added_ability_level_stormarrow_mythic", VaultMod.id("added_ability_level"), a -> a
                .value(v -> {
                    v.addProperty("abilityKey", "Storm_Arrow");
                    v.addProperty("levelChange", 2);
                })
                .tags("focusAbilityPower", "focusAbilityPowerStormArrow"))
            .affix("mod_added_ability_level_arcane_wand_mythic", VaultMod.id("added_ability_level"), a -> a
                .value(v -> {
                    v.addProperty("abilityKey", "Arcane");
                    v.addProperty("levelChange", 2);
                })
                .tags("focusAbilityPower", "focusAbilityPowerArcane"))
            .affix("mod_added_ability_level_lightning_strike_wand_mythic", VaultMod.id("added_ability_level"), a -> a
                .value(v -> {
                    v.addProperty("abilityKey", "Chain_Lightning");
                    v.addProperty("levelChange", 2);
                })
                .tags("focusAbilityPower", "focusAbilityPowerLightningStrike"))
            .affix("mod_added_ability_level_grenade_toxic_mythic", VaultMod.id("added_ability_level"), a -> a
                .value(v -> {
                    v.addProperty("abilityKey", "Grenade");
                    v.addProperty("levelChange", 2);
                })
                .tags("focusAbilityPower", "focusAbilityPowerGrenadeToxic"))
            .affix("mod_area_of_effect_wand_mythic", iskallia.vault.init.ModGearAttributes.AREA_OF_EFFECT, a -> a
                .curve(0.0814, 0.1336, 1.25, n -> n.step(0.01).spread(0.3).greater(2.043).legendary(2.565))
                .tags("focusEffectRadius"))
            .affix("mod_cooldown_reduction_wand_mythic", VaultMod.id("cooldown_speed"), a -> a
                .curve(0.287, 0.9989, 1, n -> n.step(0.01).greater(1.887).legendary(2.559))
                .tags("focusCooldown"))
            .affix("mod_healing_efficiency_wand_mythic", iskallia.vault.init.ModGearAttributes.HEALING_EFFECTIVENESS, a -> a
                .range(0.4, 0.45, n -> n.step(0.01).greater(1.235).legendary(1.588))
                .tags("focusHealingEff"))
            .affix("mod_lucky_hit_chance_wand_mythic", iskallia.vault.init.ModGearAttributes.LUCKY_HIT_CHANCE, a -> a
                .range(0.0232, 0.1158, n -> n.step(0.01).greater(2.087).legendary(2.824))
                .tags("focusLuckyHitChance"))
            .affix("mod_effect_duration_wand_mythic", iskallia.vault.init.ModGearAttributes.EFFECT_DURATION, a -> a
                .range(0.0355, 0.2368, n -> n.step(0.01).greater(2.217).legendary(3.087))
                .tags("focusDuration"));
    }
}
