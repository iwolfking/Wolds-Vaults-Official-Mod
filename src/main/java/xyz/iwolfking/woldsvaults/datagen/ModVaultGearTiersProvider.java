package xyz.iwolfking.woldsvaults.datagen;

import iskallia.vault.VaultMod;
import iskallia.vault.config.gear.VaultGearTierConfig;
import iskallia.vault.init.ModEffects;
import net.minecraft.data.DataGenerator;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.effect.MobEffects;
import xyz.iwolfking.woldsvaults.api.data.gear.lib.UnusualModifierLib;
import xyz.iwolfking.woldsvaults.datagen.lib.AbstractWoldsVaultGearConfigProvider;

import java.util.List;

public class ModVaultGearTiersProvider extends AbstractWoldsVaultGearConfigProvider {
    public ModVaultGearTiersProvider(DataGenerator generator) {
        super(generator);
    }

    @Override
    public void registerConfigs() {
        addToAllNonAxeMainHands(VaultGearTierConfig.ModifierAffixTagGroup.valueOf("UNUSUAL_PREFIX"), vaultGearAttributeGroupBuilder -> {
            vaultGearAttributeGroupBuilder.addModifier(UnusualModifierLib.AXE_BLEED_CLOUD);
        });

        addToJewel(VaultGearTierConfig.ModifierAffixTagGroup.valueOf("UNUSUAL_SUFFIX"), vaultGearAttributeGroupBuilder -> {
            vaultGearAttributeGroupBuilder.addModifier(UnusualModifierLib.HEALING_EFFECTIVENESS_JEWEL);
            vaultGearAttributeGroupBuilder.addModifier(UnusualModifierLib.MANA_REGEN_JEWEL);
            vaultGearAttributeGroupBuilder.addModifier(UnusualModifierLib.KNOCKBACK_RESISTANCE_JEWEL);
            vaultGearAttributeGroupBuilder.addModifier(UnusualModifierLib.VEIN_MINER_LEVEL_JEWEL);
        });

        addToMaps(VaultGearTierConfig.ModifierAffixTagGroup.valueOf("UNUSUAL_PREFIX"), vaultGearAttributeGroupBuilder -> {
            vaultGearAttributeGroupBuilder.addModifier(UnusualModifierLib.CORROSIVE);
            vaultGearAttributeGroupBuilder.addModifier(UnusualModifierLib.EXTRA_REINFORCED);
            vaultGearAttributeGroupBuilder.addModifier(UnusualModifierLib.TIRED);
            vaultGearAttributeGroupBuilder.addModifier(UnusualModifierLib.LEECH);
            vaultGearAttributeGroupBuilder.addModifier(UnusualModifierLib.BLESSED);
            vaultGearAttributeGroupBuilder.addModifier(UnusualModifierLib.FRENZY);
            vaultGearAttributeGroupBuilder.addModifier(UnusualModifierLib.JUMPY);
            vaultGearAttributeGroupBuilder.addModifier(UnusualModifierLib.KILL_NOVA);
        });

        addToMaps(VaultGearTierConfig.ModifierAffixTagGroup.valueOf("UNUSUAL_SUFFIX"), vaultGearAttributeGroupBuilder -> {
            vaultGearAttributeGroupBuilder.addModifier(UnusualModifierLib.NON_LETHAL);
            vaultGearAttributeGroupBuilder.addModifier(UnusualModifierLib.DOOR_HUNTER);
            vaultGearAttributeGroupBuilder.addModifier(UnusualModifierLib.SWEET_RETRO);
            vaultGearAttributeGroupBuilder.addModifier(UnusualModifierLib.HUNGER);
            vaultGearAttributeGroupBuilder.addModifier(UnusualModifierLib.HAUNTED_MANSION);
            vaultGearAttributeGroupBuilder.addModifier(UnusualModifierLib.KILL_FROST_NOVA);
            vaultGearAttributeGroupBuilder.addModifier(UnusualModifierLib.BACKWARDS);
        });

        addToAllArmor(VaultGearTierConfig.ModifierAffixTagGroup.valueOf("UNUSUAL_PREFIX"), vaultGearAttributeGroupBuilder -> {
            vaultGearAttributeGroupBuilder.addModifier(UnusualModifierLib.POISON_CLOUD_ON_HIT);
            vaultGearAttributeGroupBuilder.addModifier(UnusualModifierLib.VULNERABLE_CLOUD_ON_HIT);
        });

        addToAllArmor(VaultGearTierConfig.ModifierAffixTagGroup.valueOf("UNUSUAL_SUFFIX"), vaultGearAttributeGroupBuilder -> {
            vaultGearAttributeGroupBuilder.addModifier(UnusualModifierLib.HEALING_CLOUD_ON_HIT);
            vaultGearAttributeGroupBuilder.addModifier(UnusualModifierLib.WEAKNESS_CLOUD_ON_HIT);
            vaultGearAttributeGroupBuilder.addModifier(UnusualModifierLib.SLOWNESS_CLOUD_ON_HIT);
        });


        add("unique", builder -> {
            builder.key(VaultMod.id("unique")).add(VaultGearTierConfig.ModifierAffixTagGroup.IMPLICIT, vaultGearAttributeGroupBuilder -> {
            }).build();
            builder.key(VaultMod.id("unique")).add(VaultGearTierConfig.ModifierAffixTagGroup.PREFIX, vaultGearAttributeGroupBuilder -> {
                //Chroma Brew
                vaultGearAttributeGroupBuilder
                    .addModifier(iskallia.vault.init.ModGearAttributes.EFFECT_CLOUD, "ModEffectCloud1", "mod_regen_cloud_brew", List.of(), vaultGearModifierTiersBuilder -> {
                        vaultGearModifierTiersBuilder.add(0, -1, 10, "Regeneration I", ResourceLocation.withDefaultNamespace("empty"), 120, 4.0f, MobEffects.REGENERATION.getColor(), true, 0.05F, MobEffects.REGENERATION.getRegistryName(), 120, 0);
                        vaultGearModifierTiersBuilder.add(0, -1, 10, "Regeneration II", ResourceLocation.withDefaultNamespace("empty"), 160, 4.0f, MobEffects.REGENERATION.getColor(), true, 0.05F, MobEffects.REGENERATION.getRegistryName(), 140, 0);
                        vaultGearModifierTiersBuilder.add(25, -1, 10, "Regeneration III", ResourceLocation.withDefaultNamespace("empty"), 200, 4.0f, MobEffects.REGENERATION.getColor(), true, 0.05F, MobEffects.REGENERATION.getRegistryName(), 160, 0);
                        vaultGearModifierTiersBuilder.add(50, -1, 10, "Regeneration IV", ResourceLocation.withDefaultNamespace("empty"), 240, 4.0f, MobEffects.REGENERATION.getColor(), true, 0.05F, MobEffects.REGENERATION.getRegistryName(), 180, 0);
                        vaultGearModifierTiersBuilder.add(75, -1, 10, "Regeneration V", ResourceLocation.withDefaultNamespace("empty"), 300, 4.0f, MobEffects.REGENERATION.getColor(), true, 0.05F, MobEffects.REGENERATION.getRegistryName(), 200, 0);
                    });
                vaultGearAttributeGroupBuilder
                    .addModifier(iskallia.vault.init.ModGearAttributes.EFFECT_CLOUD, "ModEffectCloud1", "mod_healing_cloud_brew", List.of(), vaultGearModifierTiersBuilder -> {
                        vaultGearModifierTiersBuilder.add(0, -1, 10, "Healing I", ResourceLocation.withDefaultNamespace("empty"), 80, 4.0f, MobEffects.HEAL.getColor(), true, 0.05F, MobEffects.HEAL.getRegistryName(), 20, 0);
                        vaultGearModifierTiersBuilder.add(0, -1, 10, "Healing II", ResourceLocation.withDefaultNamespace("empty"), 120, 4.0f, MobEffects.HEAL.getColor(), true, 0.05F, MobEffects.HEAL.getRegistryName(), 20, 0);
                        vaultGearModifierTiersBuilder.add(25, -1, 10, "Healing III", ResourceLocation.withDefaultNamespace("empty"), 160, 4.0f, MobEffects.HEAL.getColor(), true, 0.05F, MobEffects.HEAL.getRegistryName(), 20, 0);
                        vaultGearModifierTiersBuilder.add(50, -1, 10, "Healing IV", ResourceLocation.withDefaultNamespace("empty"), 200, 4.0f, MobEffects.HEAL.getColor(), true, 0.05F, MobEffects.HEAL.getRegistryName(), 20, 1);
                        vaultGearModifierTiersBuilder.add(75, -1, 10, "Healing V", ResourceLocation.withDefaultNamespace("empty"), 240, 4.0f, MobEffects.HEAL.getColor(), true, 0.05F, MobEffects.HEAL.getRegistryName(), 20, 2);
                    });
                vaultGearAttributeGroupBuilder
                    .addModifier(iskallia.vault.init.ModGearAttributes.EFFECT_CLOUD, "ModEffectCloud1", "mod_resistance_cloud_brew", List.of(), vaultGearModifierTiersBuilder -> {
                        vaultGearModifierTiersBuilder.add(0, -1, 10, "Resistance I", ResourceLocation.withDefaultNamespace("empty"), 80, 4.0f, MobEffects.DAMAGE_RESISTANCE.getColor(), true, 0.05F, MobEffects.DAMAGE_RESISTANCE.getRegistryName(), 120, 0);
                        vaultGearModifierTiersBuilder.add(0, -1, 10, "Resistance II", ResourceLocation.withDefaultNamespace("empty"), 120, 4.0f, MobEffects.DAMAGE_RESISTANCE.getColor(), true, 0.05F, MobEffects.DAMAGE_RESISTANCE.getRegistryName(), 160, 1);
                        vaultGearModifierTiersBuilder.add(25, -1, 10, "Resistance III", ResourceLocation.withDefaultNamespace("empty"), 160, 4.0f, MobEffects.DAMAGE_RESISTANCE.getColor(), true, 0.05F, MobEffects.DAMAGE_RESISTANCE.getRegistryName(), 200, 2);
                        vaultGearModifierTiersBuilder.add(50, -1, 10, "Resistance IV", ResourceLocation.withDefaultNamespace("empty"), 200, 4.0f, MobEffects.DAMAGE_RESISTANCE.getColor(), true, 0.05F, MobEffects.DAMAGE_RESISTANCE.getRegistryName(), 240, 3);
                        vaultGearModifierTiersBuilder.add(75, -1, 10, "Resistance V", ResourceLocation.withDefaultNamespace("empty"), 240, 4.0f, MobEffects.DAMAGE_RESISTANCE.getColor(), true, 0.05F, MobEffects.DAMAGE_RESISTANCE.getRegistryName(), 300, 4);
                    });
                vaultGearAttributeGroupBuilder
                    .addModifier(iskallia.vault.init.ModGearAttributes.EFFECT_CLOUD, "ModEffectCloud2", "mod_wither_cloud_brew", List.of(), vaultGearModifierTiersBuilder -> {
                        vaultGearModifierTiersBuilder.add(0, -1, 10, "Wither I", ResourceLocation.withDefaultNamespace("empty"), 120, 4.0f, MobEffects.WITHER.getColor(), false, 0.05F, MobEffects.WITHER.getRegistryName(), 120, 0);
                        vaultGearModifierTiersBuilder.add(0, -1, 10, "Wither II", ResourceLocation.withDefaultNamespace("empty"), 160, 4.0f, MobEffects.WITHER.getColor(), false, 0.05F, MobEffects.WITHER.getRegistryName(), 140, 1);
                        vaultGearModifierTiersBuilder.add(25, -1, 10, "Wither III", ResourceLocation.withDefaultNamespace("empty"), 200, 4.0f, MobEffects.WITHER.getColor(), false, 0.05F, MobEffects.WITHER.getRegistryName(), 160, 2);
                        vaultGearModifierTiersBuilder.add(50, -1, 10, "Wither IV", ResourceLocation.withDefaultNamespace("empty"), 240, 4.0f, MobEffects.WITHER.getColor(), false, 0.05F, MobEffects.WITHER.getRegistryName(), 180, 3);
                        vaultGearModifierTiersBuilder.add(75, -1, 10, "Wither V", ResourceLocation.withDefaultNamespace("empty"), 300, 4.0f, MobEffects.WITHER.getColor(), false, 0.05F, MobEffects.WITHER.getRegistryName(), 200, 4);
                    });
                vaultGearAttributeGroupBuilder
                    .addModifier(iskallia.vault.init.ModGearAttributes.EFFECT_CLOUD, "ModEffectCloud2", "mod_bleed_cloud_brew", List.of(), vaultGearModifierTiersBuilder -> {
                        vaultGearModifierTiersBuilder.add(0, -1, 10, "Bleed I", ResourceLocation.withDefaultNamespace("empty"), 120, 4.0f, ModEffects.BLEED.getColor(), false, 0.05F, ModEffects.BLEED.getRegistryName(), 120, 0);
                        vaultGearModifierTiersBuilder.add(0, -1, 10, "Bleed II", ResourceLocation.withDefaultNamespace("empty"), 160, 4.0f, ModEffects.BLEED.getColor(), false, 0.05F, ModEffects.BLEED.getRegistryName(), 140, 1);
                        vaultGearModifierTiersBuilder.add(25, -1, 10, "Bleed III", ResourceLocation.withDefaultNamespace("empty"), 200, 4.0f, ModEffects.BLEED.getColor(), false, 0.05F, ModEffects.BLEED.getRegistryName(), 160, 2);
                        vaultGearModifierTiersBuilder.add(50, -1, 10, "Bleed IV", ResourceLocation.withDefaultNamespace("empty"), 240, 4.0f, ModEffects.BLEED.getColor(), false, 0.05F, ModEffects.BLEED.getRegistryName(), 180, 3);
                        vaultGearModifierTiersBuilder.add(75, -1, 10, "Bleed V", ResourceLocation.withDefaultNamespace("empty"), 300, 4.0f, ModEffects.BLEED.getColor(), false, 0.05F, ModEffects.BLEED.getRegistryName(), 200, 4);
                    });
                vaultGearAttributeGroupBuilder
                    .addModifier(iskallia.vault.init.ModGearAttributes.EFFECT_CLOUD, "ModEffectCloud2", "mod_poison_cloud_brew", List.of(), vaultGearModifierTiersBuilder -> {
                        vaultGearModifierTiersBuilder.add(0, -1, 10, "Poison I", ResourceLocation.withDefaultNamespace("empty"), 120, 4.0f, MobEffects.POISON.getColor(), false, 0.05F, MobEffects.POISON.getRegistryName(), 120, 0);
                        vaultGearModifierTiersBuilder.add(0, -1, 10, "Poison II", ResourceLocation.withDefaultNamespace("empty"), 160, 4.0f, MobEffects.POISON.getColor(), false, 0.05F, MobEffects.POISON.getRegistryName(), 140, 1);
                        vaultGearModifierTiersBuilder.add(25, -1, 10, "Poison III", ResourceLocation.withDefaultNamespace("empty"), 200, 4.0f, MobEffects.POISON.getColor(), false, 0.05F, MobEffects.POISON.getRegistryName(), 160, 2);
                        vaultGearModifierTiersBuilder.add(50, -1, 10, "Poison IV", ResourceLocation.withDefaultNamespace("empty"), 240, 4.0f, MobEffects.POISON.getColor(), false, 0.05F, MobEffects.POISON.getRegistryName(), 180, 3);
                        vaultGearModifierTiersBuilder.add(75, -1, 10, "Poison V", ResourceLocation.withDefaultNamespace("empty"), 300, 4.0f, MobEffects.POISON.getColor(), false, 0.05F, MobEffects.POISON.getRegistryName(), 200, 4);
                    });
                vaultGearAttributeGroupBuilder
                    .addModifier(iskallia.vault.init.ModGearAttributes.EFFECT_CLOUD, "ModEffectCloud3", "mod_slowness_cloud_brew", List.of(), vaultGearModifierTiersBuilder -> {
                        vaultGearModifierTiersBuilder.add(0, -1, 10, "Slowness I", ResourceLocation.withDefaultNamespace("empty"), 120, 4.0f, MobEffects.MOVEMENT_SLOWDOWN.getColor(), false, 0.05F, MobEffects.MOVEMENT_SLOWDOWN.getRegistryName(), 120, 0);
                        vaultGearModifierTiersBuilder.add(0, -1, 10, "Slowness II", ResourceLocation.withDefaultNamespace("empty"), 160, 4.0f, MobEffects.MOVEMENT_SLOWDOWN.getColor(), false, 0.05F, MobEffects.MOVEMENT_SLOWDOWN.getRegistryName(), 140, 1);
                        vaultGearModifierTiersBuilder.add(25, -1, 10, "Slowness III", ResourceLocation.withDefaultNamespace("empty"), 200, 4.0f, MobEffects.MOVEMENT_SLOWDOWN.getColor(), false, 0.05F, MobEffects.MOVEMENT_SLOWDOWN.getRegistryName(), 160, 2);
                        vaultGearModifierTiersBuilder.add(50, -1, 10, "Slowness IV", ResourceLocation.withDefaultNamespace("empty"), 240, 4.0f, MobEffects.MOVEMENT_SLOWDOWN.getColor(), false, 0.05F, MobEffects.MOVEMENT_SLOWDOWN.getRegistryName(), 180, 3);
                        vaultGearModifierTiersBuilder.add(75, -1, 10, "Slowness V", ResourceLocation.withDefaultNamespace("empty"), 300, 4.0f, MobEffects.MOVEMENT_SLOWDOWN.getColor(), false, 0.05F, MobEffects.MOVEMENT_SLOWDOWN.getRegistryName(), 200, 4);
                    });
                vaultGearAttributeGroupBuilder
                    .addModifier(iskallia.vault.init.ModGearAttributes.EFFECT_CLOUD, "ModEffectCloud3", "mod_unluck_cloud_brew", List.of(), vaultGearModifierTiersBuilder -> {
                        vaultGearModifierTiersBuilder.add(0, -1, 10, "Unluck I", ResourceLocation.withDefaultNamespace("empty"), 120, 4.0f, MobEffects.UNLUCK.getColor(), false, 0.05F, MobEffects.UNLUCK.getRegistryName(), 120, 0);
                        vaultGearModifierTiersBuilder.add(0, -1, 10, "Unluck II", ResourceLocation.withDefaultNamespace("empty"), 160, 4.0f, MobEffects.UNLUCK.getColor(), false, 0.05F, MobEffects.UNLUCK.getRegistryName(), 160, 0);
                        vaultGearModifierTiersBuilder.add(25, -1, 10, "Unluck III", ResourceLocation.withDefaultNamespace("empty"), 200, 4.0f, MobEffects.UNLUCK.getColor(), false, 0.05F, MobEffects.UNLUCK.getRegistryName(), 200, 0);
                        vaultGearModifierTiersBuilder.add(50, -1, 10, "Unluck IV", ResourceLocation.withDefaultNamespace("empty"), 240, 4.0f, MobEffects.UNLUCK.getColor(), false, 0.05F, MobEffects.UNLUCK.getRegistryName(), 240, 0);
                        vaultGearModifierTiersBuilder.add(75, -1, 10, "Unluck V", ResourceLocation.withDefaultNamespace("empty"), 300, 4.0f, MobEffects.UNLUCK.getColor(), false, 0.05F, MobEffects.UNLUCK.getRegistryName(), 300, 0);
                    });
                vaultGearAttributeGroupBuilder
                    .addModifier(iskallia.vault.init.ModGearAttributes.EFFECT_CLOUD, "ModEffectCloud3", "mod_chilling_cloud_brew", List.of(), vaultGearModifierTiersBuilder -> {
                        vaultGearModifierTiersBuilder.add(0, -1, 10, "Chilling I", ResourceLocation.withDefaultNamespace("empty"), 120, 4.0f, ModEffects.CHILLED.getColor(), false, 0.05F, ModEffects.CHILLED.getRegistryName(), 120, 0);
                        vaultGearModifierTiersBuilder.add(0, -1, 10, "Chilling II", ResourceLocation.withDefaultNamespace("empty"), 160, 4.0f, ModEffects.CHILLED.getColor(), false, 0.05F, ModEffects.CHILLED.getRegistryName(), 140, 1);
                        vaultGearModifierTiersBuilder.add(25, -1, 10, "Chilling III", ResourceLocation.withDefaultNamespace("empty"), 200, 4.0f, ModEffects.CHILLED.getColor(), false, 0.05F, ModEffects.CHILLED.getRegistryName(), 160, 2);
                        vaultGearModifierTiersBuilder.add(50, -1, 10, "Chilling IV", ResourceLocation.withDefaultNamespace("empty"), 240, 4.0f, ModEffects.CHILLED.getColor(), false, 0.05F, ModEffects.CHILLED.getRegistryName(), 180, 3);
                        vaultGearModifierTiersBuilder.add(75, -1, 10, "Chilling V", ResourceLocation.withDefaultNamespace("empty"), 300, 4.0f, ModEffects.CHILLED.getColor(), false, 0.05F, ModEffects.CHILLED.getRegistryName(), 200, 4);
                    });
                vaultGearAttributeGroupBuilder
                    .addModifier(iskallia.vault.init.ModGearAttributes.EFFECT_CLOUD, "ModEffectCloud3", "mod_weakness_cloud_brew", List.of(), vaultGearModifierTiersBuilder -> {
                        vaultGearModifierTiersBuilder.add(0, -1, 10, "Weakness I", ResourceLocation.withDefaultNamespace("empty"), 120, 4.0f, MobEffects.WEAKNESS.getColor(), false, 0.05F, MobEffects.WEAKNESS.getRegistryName(), 120, 0);
                        vaultGearModifierTiersBuilder.add(0, -1, 10, "Weakness II", ResourceLocation.withDefaultNamespace("empty"), 160, 4.0f, MobEffects.WEAKNESS.getColor(), false, 0.05F, MobEffects.WEAKNESS.getRegistryName(), 160, 0);
                        vaultGearModifierTiersBuilder.add(25, -1, 10, "Weakness III", ResourceLocation.withDefaultNamespace("empty"), 200, 4.0f, MobEffects.WEAKNESS.getColor(), false, 0.05F, MobEffects.WEAKNESS.getRegistryName(), 200, 0);
                        vaultGearModifierTiersBuilder.add(50, -1, 10, "Weakness IV", ResourceLocation.withDefaultNamespace("empty"), 240, 4.0f, MobEffects.WEAKNESS.getColor(), false, 0.05F, MobEffects.WEAKNESS.getRegistryName(), 240, 0);
                        vaultGearModifierTiersBuilder.add(75, -1, 10, "Weakness V", ResourceLocation.withDefaultNamespace("empty"), 300, 4.0f, MobEffects.WEAKNESS.getColor(), false, 0.05F, MobEffects.WEAKNESS.getRegistryName(), 300, 0);
                    });
            }).build();
            builder.key(VaultMod.id("unique")).add(VaultGearTierConfig.ModifierAffixTagGroup.SUFFIX, vaultGearAttributeGroupBuilder -> {
                vaultGearAttributeGroupBuilder
                    .addModifier(iskallia.vault.init.ModGearAttributes.EFFECT_CLOUD, "ModEffectCloud", "slowness_cloud_zeus", List.of(), vaultGearModifierTiersBuilder -> {
                        vaultGearModifierTiersBuilder.add(0, -1, 10, "Slowness I", ResourceLocation.withDefaultNamespace("empty"), 120, 4.0f, MobEffects.MOVEMENT_SLOWDOWN.getColor(), false, 0.05F, MobEffects.MOVEMENT_SLOWDOWN.getRegistryName(), 140, 0);
                        vaultGearModifierTiersBuilder.add(0, -1, 10, "Slowness II", ResourceLocation.withDefaultNamespace("empty"), 160, 4.0f, MobEffects.MOVEMENT_SLOWDOWN.getColor(), false, 0.05F, MobEffects.MOVEMENT_SLOWDOWN.getRegistryName(), 140, 1);
                        vaultGearModifierTiersBuilder.add(0, -1, 10, "Slowness III", ResourceLocation.withDefaultNamespace("empty"), 200, 4.0f, MobEffects.MOVEMENT_SLOWDOWN.getColor(), false, 0.05F, MobEffects.MOVEMENT_SLOWDOWN.getRegistryName(), 140, 2);
                    });
                vaultGearAttributeGroupBuilder
                    .addModifier(iskallia.vault.init.ModGearAttributes.EFFECT_CLOUD, "ModEffectCloud", "mod_healing_cloud_fork", List.of(), vaultGearModifierTiersBuilder -> {
                        vaultGearModifierTiersBuilder.add(0, -1, 10, "Healing I", ResourceLocation.withDefaultNamespace("empty"), 80, 4.0f, MobEffects.HEAL.getColor(), true, 0.05F, MobEffects.HEAL.getRegistryName(), 20, 0);
                        vaultGearModifierTiersBuilder.add(0, -1, 10, "Healing II", ResourceLocation.withDefaultNamespace("empty"), 120, 4.0f, MobEffects.HEAL.getColor(), true, 0.05F, MobEffects.HEAL.getRegistryName(), 20, 0);
                        vaultGearModifierTiersBuilder.add(0, -1, 10, "Healing III", ResourceLocation.withDefaultNamespace("empty"), 160, 4.0f, MobEffects.HEAL.getColor(), true, 0.05F, MobEffects.HEAL.getRegistryName(), 20, 0);
                    });
            }).build();
        });

        add("rod", builder -> {
            builder.key(VaultMod.id("rod")).add(VaultGearTierConfig.ModifierAffixTagGroup.SUFFIX,          vaultGearAttributeGroupBuilder -> {
                vaultGearAttributeGroupBuilder
                    .addModifier(iskallia.vault.init.ModGearAttributes.EFFECT_CLOUD,         "ModPoisonCloud",    "mod_poison_cloud",   List.of(), vaultGearModifierTiersBuilder -> {
                        vaultGearModifierTiersBuilder.add(0,  -1, 10, "Poison I",   ResourceLocation.withDefaultNamespace("empty"), 120, 4.0f, MobEffects.POISON.getColor(), false, 0.03F, MobEffects.POISON.getRegistryName(), 60, 1);
                        vaultGearModifierTiersBuilder.add(32, -1, 10, "Poison II",  ResourceLocation.withDefaultNamespace("empty"), 160, 4.0f, MobEffects.POISON.getColor(), false, 0.03F, MobEffects.POISON.getRegistryName(), 60, 3);
                        vaultGearModifierTiersBuilder.add(64, -1, 10, "Poison III", ResourceLocation.withDefaultNamespace("empty"), 200, 4.0f, MobEffects.POISON.getColor(), false, 0.03F, MobEffects.POISON.getRegistryName(), 60, 5);
                        vaultGearModifierTiersBuilder.add(101,-1, 10, "Poison IV",  ResourceLocation.withDefaultNamespace("empty"), 240, 4.0f, MobEffects.POISON.getColor(), false, 0.03F, MobEffects.POISON.getRegistryName(), 60, 7);
                        vaultGearModifierTiersBuilder.add(102,-1, 10, "Poison V",   ResourceLocation.withDefaultNamespace("empty"), 300, 4.0f, MobEffects.POISON.getColor(), false, 0.03F, MobEffects.POISON.getRegistryName(), 60, 9);
                    });
                vaultGearAttributeGroupBuilder
                    .addModifier(iskallia.vault.init.ModGearAttributes.EFFECT_CLOUD,         "ModSlownessCloud",  "mod_slowness_cloud", List.of(), vaultGearModifierTiersBuilder -> {
                        vaultGearModifierTiersBuilder.add(0,  -1, 10, "Slowness I",   ResourceLocation.withDefaultNamespace("empty"), 120, 4.0f, MobEffects.MOVEMENT_SLOWDOWN.getColor(), false, 0.03F, MobEffects.MOVEMENT_SLOWDOWN.getRegistryName(), 120, 0);
                        vaultGearModifierTiersBuilder.add(32, -1, 10, "Slowness II",  ResourceLocation.withDefaultNamespace("empty"), 160, 4.0f, MobEffects.MOVEMENT_SLOWDOWN.getColor(), false, 0.03F, MobEffects.MOVEMENT_SLOWDOWN.getRegistryName(), 140, 1);
                        vaultGearModifierTiersBuilder.add(64, -1, 10, "Slowness III", ResourceLocation.withDefaultNamespace("empty"), 200, 4.0f, MobEffects.MOVEMENT_SLOWDOWN.getColor(), false, 0.03F, MobEffects.MOVEMENT_SLOWDOWN.getRegistryName(), 160, 2);
                        vaultGearModifierTiersBuilder.add(101,-1, 10, "Slowness IV",  ResourceLocation.withDefaultNamespace("empty"), 240, 4.0f, MobEffects.MOVEMENT_SLOWDOWN.getColor(), false, 0.03F, MobEffects.MOVEMENT_SLOWDOWN.getRegistryName(), 180, 3);
                        vaultGearModifierTiersBuilder.add(102,-1, 10, "Slowness V",   ResourceLocation.withDefaultNamespace("empty"), 300, 4.0f, MobEffects.MOVEMENT_SLOWDOWN.getColor(), false, 0.03F, MobEffects.MOVEMENT_SLOWDOWN.getRegistryName(), 200, 4);
                    });
                vaultGearAttributeGroupBuilder
                    .addModifier(iskallia.vault.init.ModGearAttributes.EFFECT_CLOUD,         "ModChillCloud",     "mod_chill_cloud",    List.of(), vaultGearModifierTiersBuilder -> {
                        vaultGearModifierTiersBuilder.add(0,  -1, 10, "Chilling I",   ResourceLocation.withDefaultNamespace("empty"), 120, 4.0f, ModEffects.CHILLED.getColor(), false, 0.03F, ModEffects.CHILLED.getRegistryName(), 140, 0);
                        vaultGearModifierTiersBuilder.add(32, -1, 10, "Chilling II",  ResourceLocation.withDefaultNamespace("empty"), 160, 4.0f, ModEffects.CHILLED.getColor(), false, 0.03F, ModEffects.CHILLED.getRegistryName(), 140, 0);
                        vaultGearModifierTiersBuilder.add(64, -1, 10, "Chilling III", ResourceLocation.withDefaultNamespace("empty"), 200, 4.0f, ModEffects.CHILLED.getColor(), false, 0.03F, ModEffects.CHILLED.getRegistryName(), 140, 0);
                        vaultGearModifierTiersBuilder.add(101,-1, 10, "Chilling IV",  ResourceLocation.withDefaultNamespace("empty"), 240, 4.0f, ModEffects.CHILLED.getColor(), false, 0.03F, ModEffects.CHILLED.getRegistryName(), 140, 0);
                        vaultGearModifierTiersBuilder.add(102,-1, 10, "Chilling V",   ResourceLocation.withDefaultNamespace("empty"), 300, 4.0f, ModEffects.CHILLED.getColor(), false, 0.03F, ModEffects.CHILLED.getRegistryName(), 140, 0);
                    });
                vaultGearAttributeGroupBuilder
                    .addModifier(iskallia.vault.init.ModGearAttributes.EFFECT_CLOUD,         "ModFearCloud",      "mod_fear_cloud",     List.of(), vaultGearModifierTiersBuilder -> {
                        vaultGearModifierTiersBuilder.add(0,  -1, 10, "Fear I",   ResourceLocation.withDefaultNamespace("empty"), 120, 4.0f, ModEffects.TAUNT_REPEL_MOB.getColor(), false, 0.03F, ModEffects.TAUNT_REPEL_MOB.getRegistryName(), 60,  0);
                        vaultGearModifierTiersBuilder.add(32, -1, 10, "Fear II",  ResourceLocation.withDefaultNamespace("empty"), 160, 4.0f, ModEffects.TAUNT_REPEL_MOB.getColor(), false, 0.03F, ModEffects.TAUNT_REPEL_MOB.getRegistryName(), 60,  0);
                        vaultGearModifierTiersBuilder.add(64, -1, 10, "Fear III", ResourceLocation.withDefaultNamespace("empty"), 200, 4.0f, ModEffects.TAUNT_REPEL_MOB.getColor(), false, 0.03F, ModEffects.TAUNT_REPEL_MOB.getRegistryName(), 60,  0);
                        vaultGearModifierTiersBuilder.add(101,-1, 10, "Fear IV",  ResourceLocation.withDefaultNamespace("empty"), 240, 4.0f, ModEffects.TAUNT_REPEL_MOB.getColor(), false, 0.03F, ModEffects.TAUNT_REPEL_MOB.getRegistryName(), 120, 0);
                        vaultGearModifierTiersBuilder.add(102,-1, 10, "Fear V",   ResourceLocation.withDefaultNamespace("empty"), 300, 4.0f, ModEffects.TAUNT_REPEL_MOB.getColor(), false, 0.03F, ModEffects.TAUNT_REPEL_MOB.getRegistryName(), 120, 0);
                    });
            });
        });


        add("dagger", builder -> {
            builder.key(VaultMod.id("dagger")).add(VaultGearTierConfig.ModifierAffixTagGroup.SUFFIX,          vaultGearAttributeGroupBuilder -> {
                vaultGearAttributeGroupBuilder
                    .addModifier(iskallia.vault.init.ModGearAttributes.EFFECT_CLOUD,         "ModHealBleedCloud", "mod_bleed_cloud",    List.of(), vaultGearModifierTiersBuilder -> {
                        vaultGearModifierTiersBuilder.add(0,  -1, 4, "Bleed I",   ResourceLocation.withDefaultNamespace("empty"), 80,  4.0f, ModEffects.BLEED.getColor(), false, 0.03F, ModEffects.BLEED.getRegistryName(), 40, 0);
                        vaultGearModifierTiersBuilder.add(32, -1, 4, "Bleed II",  ResourceLocation.withDefaultNamespace("empty"), 120, 4.0f, ModEffects.BLEED.getColor(), false, 0.03F, ModEffects.BLEED.getRegistryName(), 40, 1);
                        vaultGearModifierTiersBuilder.add(64, -1, 4, "Bleed III", ResourceLocation.withDefaultNamespace("empty"), 160, 5.0f, ModEffects.BLEED.getColor(), false, 0.03F, ModEffects.BLEED.getRegistryName(), 40, 2);
                        vaultGearModifierTiersBuilder.add(101,-1, 4, "Bleed IV",  ResourceLocation.withDefaultNamespace("empty"), 200, 5.0f, ModEffects.BLEED.getColor(), false, 0.03F, ModEffects.BLEED.getRegistryName(), 40, 3);
                        vaultGearModifierTiersBuilder.add(102,-1, 4, "Bleed V",   ResourceLocation.withDefaultNamespace("empty"), 240, 5.0f, ModEffects.BLEED.getColor(), false, 0.03F, ModEffects.BLEED.getRegistryName(), 40, 4);
                    });
                vaultGearAttributeGroupBuilder
                    .addModifier(iskallia.vault.init.ModGearAttributes.EFFECT_CLOUD,         "ModHealBleedCloud", "mod_heal_cloud",     List.of(), vaultGearModifierTiersBuilder -> {
                        vaultGearModifierTiersBuilder.add(0,  -1, 4, "Healing I",   ResourceLocation.withDefaultNamespace("empty"), 80,  4.0f, MobEffects.HEAL.getColor(), true, 0.03F, MobEffects.HEAL.getRegistryName(), 20, 0);
                        vaultGearModifierTiersBuilder.add(32, -1, 4, "Healing II",  ResourceLocation.withDefaultNamespace("empty"), 120, 4.0f, MobEffects.HEAL.getColor(), true, 0.03F, MobEffects.HEAL.getRegistryName(), 20, 0);
                        vaultGearModifierTiersBuilder.add(64, -1, 4, "Healing III", ResourceLocation.withDefaultNamespace("empty"), 160, 5.0f, MobEffects.HEAL.getColor(), true, 0.03F, MobEffects.HEAL.getRegistryName(), 20, 0);
                        vaultGearModifierTiersBuilder.add(101,-1, 4, "Healing IV",  ResourceLocation.withDefaultNamespace("empty"), 200, 5.0f, MobEffects.HEAL.getColor(), true, 0.03F, MobEffects.HEAL.getRegistryName(), 20, 1);
                        vaultGearModifierTiersBuilder.add(102,-1, 4, "Healing V",   ResourceLocation.withDefaultNamespace("empty"), 240, 5.0f, MobEffects.HEAL.getColor(), true, 0.03F, MobEffects.HEAL.getRegistryName(), 20, 2);
                    });
                vaultGearAttributeGroupBuilder
                    .addModifier(iskallia.vault.init.ModGearAttributes.EFFECT_CLOUD,         "ModPoisonCloud",    "mod_poison_cloud",   List.of(), vaultGearModifierTiersBuilder -> {
                        vaultGearModifierTiersBuilder.add(0,  -1, 10, "Poison I",   ResourceLocation.withDefaultNamespace("empty"), 120, 4.0f, MobEffects.POISON.getColor(), false, 0.075F, MobEffects.POISON.getRegistryName(), 60, 3);
                        vaultGearModifierTiersBuilder.add(32, -1, 10, "Poison II",  ResourceLocation.withDefaultNamespace("empty"), 160, 4.0f, MobEffects.POISON.getColor(), false, 0.075F, MobEffects.POISON.getRegistryName(), 60, 5);
                        vaultGearModifierTiersBuilder.add(64, -1, 10, "Poison III", ResourceLocation.withDefaultNamespace("empty"), 200, 4.0f, MobEffects.POISON.getColor(), false, 0.075F, MobEffects.POISON.getRegistryName(), 60, 7);
                        vaultGearModifierTiersBuilder.add(101,-1, 10, "Poison IV",  ResourceLocation.withDefaultNamespace("empty"), 240, 4.0f, MobEffects.POISON.getColor(), false, 0.075F, MobEffects.POISON.getRegistryName(), 60, 9);
                        vaultGearModifierTiersBuilder.add(102,-1, 10, "Poison V",   ResourceLocation.withDefaultNamespace("empty"), 300, 4.0f, MobEffects.POISON.getColor(), false, 0.075F, MobEffects.POISON.getRegistryName(), 60, 12);
                    });
                vaultGearAttributeGroupBuilder
                    .addModifier(iskallia.vault.init.ModGearAttributes.EFFECT_CLOUD,         "ModSlownessCloud",  "mod_slowness_cloud", List.of(), vaultGearModifierTiersBuilder -> {
                        vaultGearModifierTiersBuilder.add(0,  -1, 10, "Slowness I",   ResourceLocation.withDefaultNamespace("empty"), 120, 4.0f, MobEffects.MOVEMENT_SLOWDOWN.getColor(), false, 0.075F, MobEffects.MOVEMENT_SLOWDOWN.getRegistryName(), 120, 0);
                        vaultGearModifierTiersBuilder.add(32, -1, 10, "Slowness II",  ResourceLocation.withDefaultNamespace("empty"), 160, 4.0f, MobEffects.MOVEMENT_SLOWDOWN.getColor(), false, 0.075F, MobEffects.MOVEMENT_SLOWDOWN.getRegistryName(), 140, 1);
                        vaultGearModifierTiersBuilder.add(64, -1, 10, "Slowness III", ResourceLocation.withDefaultNamespace("empty"), 200, 4.0f, MobEffects.MOVEMENT_SLOWDOWN.getColor(), false, 0.075F, MobEffects.MOVEMENT_SLOWDOWN.getRegistryName(), 160, 2);
                        vaultGearModifierTiersBuilder.add(101,-1, 10, "Slowness IV",  ResourceLocation.withDefaultNamespace("empty"), 240, 4.0f, MobEffects.MOVEMENT_SLOWDOWN.getColor(), false, 0.075F, MobEffects.MOVEMENT_SLOWDOWN.getRegistryName(), 180, 3);
                        vaultGearModifierTiersBuilder.add(102,-1, 10, "Slowness V",   ResourceLocation.withDefaultNamespace("empty"), 300, 4.0f, MobEffects.MOVEMENT_SLOWDOWN.getColor(), false, 0.075F, MobEffects.MOVEMENT_SLOWDOWN.getRegistryName(), 200, 4);
                    });
                vaultGearAttributeGroupBuilder
                    .addModifier(iskallia.vault.init.ModGearAttributes.EFFECT_CLOUD,         "ModChillCloud",     "mod_chill_cloud",    List.of(), vaultGearModifierTiersBuilder -> {
                        vaultGearModifierTiersBuilder.add(0,  -1, 10, "Chilling I",   ResourceLocation.withDefaultNamespace("empty"), 120, 4.0f, ModEffects.CHILLED.getColor(), false, 0.075F, ModEffects.CHILLED.getRegistryName(), 140, 0);
                        vaultGearModifierTiersBuilder.add(32, -1, 10, "Chilling II",  ResourceLocation.withDefaultNamespace("empty"), 160, 4.0f, ModEffects.CHILLED.getColor(), false, 0.075F, ModEffects.CHILLED.getRegistryName(), 140, 0);
                        vaultGearModifierTiersBuilder.add(64, -1, 10, "Chilling III", ResourceLocation.withDefaultNamespace("empty"), 200, 4.0f, ModEffects.CHILLED.getColor(), false, 0.075F, ModEffects.CHILLED.getRegistryName(), 140, 0);
                        vaultGearModifierTiersBuilder.add(101,-1, 10, "Chilling IV",  ResourceLocation.withDefaultNamespace("empty"), 240, 4.0f, ModEffects.CHILLED.getColor(), false, 0.075F, ModEffects.CHILLED.getRegistryName(), 140, 0);
                        vaultGearModifierTiersBuilder.add(102,-1, 10, "Chilling V",   ResourceLocation.withDefaultNamespace("empty"), 300, 4.0f, ModEffects.CHILLED.getColor(), false, 0.075F, ModEffects.CHILLED.getRegistryName(), 140, 0);
                    });
                vaultGearAttributeGroupBuilder
                    .addModifier(iskallia.vault.init.ModGearAttributes.EFFECT_CLOUD,         "ModFearCloud",      "mod_fear_cloud",     List.of(), vaultGearModifierTiersBuilder -> {
                        vaultGearModifierTiersBuilder.add(0,  -1, 10, "Fear I",   ResourceLocation.withDefaultNamespace("empty"), 120, 4.0f, ModEffects.TAUNT_REPEL_MOB.getColor(), false, 0.075F, ModEffects.TAUNT_REPEL_MOB.getRegistryName(), 60,  0);
                        vaultGearModifierTiersBuilder.add(32, -1, 10, "Fear II",  ResourceLocation.withDefaultNamespace("empty"), 160, 4.0f, ModEffects.TAUNT_REPEL_MOB.getColor(), false, 0.075F, ModEffects.TAUNT_REPEL_MOB.getRegistryName(), 60,  0);
                        vaultGearModifierTiersBuilder.add(64, -1, 10, "Fear III", ResourceLocation.withDefaultNamespace("empty"), 200, 4.0f, ModEffects.TAUNT_REPEL_MOB.getColor(), false, 0.075F, ModEffects.TAUNT_REPEL_MOB.getRegistryName(), 60,  0);
                        vaultGearModifierTiersBuilder.add(101,-1, 10, "Fear IV",  ResourceLocation.withDefaultNamespace("empty"), 240, 4.0f, ModEffects.TAUNT_REPEL_MOB.getColor(), false, 0.075F, ModEffects.TAUNT_REPEL_MOB.getRegistryName(), 120, 0);
                        vaultGearModifierTiersBuilder.add(102,-1, 10, "Fear V",   ResourceLocation.withDefaultNamespace("empty"), 300, 4.0f, ModEffects.TAUNT_REPEL_MOB.getColor(), false, 0.075F, ModEffects.TAUNT_REPEL_MOB.getRegistryName(), 120, 0);
                    });
            });
        });

        add("dagger_mythic", builder -> {
            builder.key(VaultMod.id("dagger_mythic")).add(VaultGearTierConfig.ModifierAffixTagGroup.SUFFIX, vaultGearAttributeGroupBuilder -> {
                vaultGearAttributeGroupBuilder
                    .addModifier(iskallia.vault.init.ModGearAttributes.EFFECT_CLOUD,         "ModFearCloud",      "mod_fear_cloud",     List.of(), vaultGearModifierTiersBuilder -> {
                        vaultGearModifierTiersBuilder.add(101,-1, 10, "Fear IV",  ResourceLocation.withDefaultNamespace("empty"), 240, 4.0f, ModEffects.TAUNT_REPEL_MOB.getColor(), false, 0.075F, ModEffects.TAUNT_REPEL_MOB.getRegistryName(), 120, 0);
                        vaultGearModifierTiersBuilder.add(102,-1, 10, "Fear V",   ResourceLocation.withDefaultNamespace("empty"), 300, 4.0f, ModEffects.TAUNT_REPEL_MOB.getColor(), false, 0.075F, ModEffects.TAUNT_REPEL_MOB.getRegistryName(), 120, 0);
                        vaultGearModifierTiersBuilder.add(102,-1, 10, "Fear VI",  ResourceLocation.withDefaultNamespace("empty"), 360, 4.0f, ModEffects.TAUNT_REPEL_MOB.getColor(), false, 0.075F, ModEffects.TAUNT_REPEL_MOB.getRegistryName(), 120, 0);
                    });
            });
        });
    }
}
