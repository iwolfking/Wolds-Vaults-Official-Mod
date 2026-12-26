package xyz.iwolfking.woldsvaults.datagen;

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
            addUnusualAffixes(b);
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
}
