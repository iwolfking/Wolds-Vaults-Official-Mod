package xyz.iwolfking.woldsvaults.api.util;

import iskallia.vault.VaultMod;
import iskallia.vault.config.gear.VaultEtchingConfig;
import iskallia.vault.config.gear.VaultGearTierConfig;
import iskallia.vault.gear.VaultGearModifierHelper;
import iskallia.vault.gear.VaultGearRarity;
import iskallia.vault.gear.VaultGearType;
import iskallia.vault.core.util.WeightedList;
import iskallia.vault.gear.attribute.VaultGearAttribute;
import iskallia.vault.gear.attribute.VaultGearAttributeInstance;
import iskallia.vault.gear.attribute.VaultGearModifier;
import iskallia.vault.gear.comparator.VaultGearAttributeComparator;
import iskallia.vault.gear.data.VaultGearData;
import iskallia.vault.gear.item.VaultGearItem;
import iskallia.vault.gear.modification.GearModification;
import net.minecraft.util.Tuple;
import iskallia.vault.init.ModConfigs;
import iskallia.vault.init.ModGearAttributes;
import iskallia.vault.item.gear.EtchingItem;
import iskallia.vault.util.MiscUtils;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.TextComponent;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.ItemStack;
import xyz.iwolfking.woldsvaults.api.data.WoldConstants;
import xyz.iwolfking.woldsvaults.init.ModAffixCategories;
import xyz.iwolfking.woldsvaults.items.gear.VaultMapItem;
import xyz.iwolfking.woldsvaults.mixins.accessors.SealGearModificationAccessor;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class WoldGearModifierHelper {
    public static GearModification.Result addUnusualModifier(ItemStack stack, long worldGameTime, Random random) {
        VaultGearData data = VaultGearData.read(stack);
        VaultGearTierConfig cfg = VaultGearTierConfig.getConfig(stack).orElse(null);
        if (cfg == null) {
            VaultMod.LOGGER.error("Unknown VaultGear: " + stack);
            return GearModification.Result.errorUnmodifiable();
        } else if (!data.isModifiable()) {
            return GearModification.Result.errorUnmodifiable();
        } else {
            int itemLevel = data.getItemLevel();
            int prefixes = data.getFirstValue(ModGearAttributes.PREFIXES).orElse(0);
            int suffixes = data.getFirstValue(ModGearAttributes.SUFFIXES).orElse(0);
            prefixes -= data.getModifiers(VaultGearModifier.AffixType.PREFIX).size();
            suffixes -= data.getModifiers(VaultGearModifier.AffixType.SUFFIX).size();
            boolean hasUnusual = false;
            for (VaultGearModifier<?> modifier : data.getModifiers(VaultGearModifier.AffixType.PREFIX)) {
                hasUnusual = modifier.getCategories().contains(ModAffixCategories.UNUSUAL);
                if (hasUnusual) {
                    break;
                }
            }

            if (hasUnusual) {
                return GearModification.Result.makeActionError("full");
            }

            for (VaultGearModifier<?> modifier : data.getModifiers(VaultGearModifier.AffixType.SUFFIX)) {
                hasUnusual = modifier.getCategories().contains(ModAffixCategories.UNUSUAL);
                if (hasUnusual) {
                    break;
                }
            }

            if (hasUnusual) {
                return GearModification.Result.makeActionError("full");
            }

            if (prefixes <= 0 && suffixes <= 0) {
                return GearModification.Result.makeActionError("full");
            } else {
                List<VaultGearModifier.AffixType> types = new ArrayList<>();
                if (prefixes > 0) {
                    types.add(VaultGearModifier.AffixType.PREFIX);
                }

                if (suffixes > 0) {
                    types.add(VaultGearModifier.AffixType.SUFFIX);
                }


                VaultGearModifier.AffixType type = MiscUtils.getRandomEntry(types, random);
                if (type == null) {
                    return GearModification.Result.errorInternal();
                }

                VaultGearTierConfig.ModifierAffixTagGroup modifierAffixTagGroup = VaultGearTierConfig.ModifierAffixTagGroup.valueOf("UNUSUAL_PREFIX");


                if (type.equals(VaultGearModifier.AffixType.PREFIX)) {
                    return cfg.getRandomModifier(modifierAffixTagGroup, itemLevel, random, data.getExistingModifierGroups(VaultGearData.Type.EXPLICIT_MODIFIERS)).map(modifier -> {
                        data.getAllModifierAffixes().forEach(VaultGearModifier::resetGameTimeAdded);
                        modifier.setGameTimeAdded(worldGameTime);
                        modifier.addCategory(ModAffixCategories.UNUSUAL);
                        data.addModifier(type, modifier);
                        data.write(stack);
                        return GearModification.Result.makeSuccess();
                    }).orElse(GearModification.Result.makeActionError("no_modifiers"));
                } else if (type.equals(VaultGearModifier.AffixType.SUFFIX)) {
                    return cfg.getRandomModifier(VaultGearTierConfig.ModifierAffixTagGroup.valueOf("UNUSUAL_SUFFIX"), itemLevel, random, data.getExistingModifierGroups(VaultGearData.Type.EXPLICIT_MODIFIERS)).map(modifier -> {
                        data.getAllModifierAffixes().forEach(VaultGearModifier::resetGameTimeAdded);
                        modifier.setGameTimeAdded(worldGameTime);
                        modifier.addCategory(ModAffixCategories.UNUSUAL);
                        data.addModifier(type, modifier);
                        data.write(stack);
                        return GearModification.Result.makeSuccess();
                    }).orElse(GearModification.Result.makeActionError("no_modifiers"));
                }

                return GearModification.Result.errorInternal();

            }
        }
    }

    public static GearModification.Result removeRandomModifierAlways(ItemStack stack, Random random) {
        VaultGearData data = VaultGearData.read(stack);
        List<VaultGearModifier<?>> affixes = new ArrayList<>();
        affixes.addAll(data.getModifiers(VaultGearModifier.AffixType.PREFIX));
        affixes.addAll(data.getModifiers(VaultGearModifier.AffixType.SUFFIX));
        affixes.removeIf(modifier -> !modifier.hasNoCategoryMatching(VaultGearModifier.AffixCategory::cannotBeModifiedByArtisanFoci));
        if (affixes.isEmpty()) {
            return GearModification.Result.makeActionError("no_modifiers");
        } else {
            VaultGearModifier<?> randomMod = MiscUtils.getRandomEntry(affixes, random);
            data.removeModifier(randomMod);
            data.write(stack);
            return GearModification.Result.makeSuccess();
        }
    }

    public static GearModification.Result unfreezeAll(ItemStack stack) {
        VaultGearData data = VaultGearData.read(stack);
        List<VaultGearModifier<?>> affixes = new ArrayList<>();
        affixes.addAll(data.getModifiers(VaultGearModifier.AffixType.PREFIX));
        affixes.addAll(data.getModifiers(VaultGearModifier.AffixType.SUFFIX));
        affixes.removeIf(modifier -> !modifier.hasCategory(VaultGearModifier.AffixCategory.FROZEN));
        if (affixes.isEmpty()) {
            return GearModification.Result.makeActionError("no_modifiers");
        } else {
            for (VaultGearModifier<?> mod : affixes) {
                mod.removeCategory(VaultGearModifier.AffixCategory.FROZEN);
            }
            data.write(stack);
            return GearModification.Result.makeSuccess();
        }
    }

    public static GearModification.Result freezeAll(ItemStack stack) {
        VaultGearData data = VaultGearData.read(stack);
        List<VaultGearModifier<?>> affixes = new ArrayList<>();
        affixes.addAll(data.getModifiers(VaultGearModifier.AffixType.PREFIX));
        affixes.addAll(data.getModifiers(VaultGearModifier.AffixType.SUFFIX));
        affixes.removeIf(modifier -> modifier.hasCategory(VaultGearModifier.AffixCategory.FROZEN));
        if (affixes.isEmpty()) {
            return GearModification.Result.makeActionError("no_modifiers");
        } else {
            for (VaultGearModifier<?> mod : affixes) {
                mod.addCategory(VaultGearModifier.AffixCategory.FROZEN);
            }
            data.write(stack);
            return GearModification.Result.makeSuccess();
        }
    }

    public static GearModification.Result freezeGoodModifier(ItemStack stack) {
        VaultGearData data = VaultGearData.read(stack);
        List<VaultGearModifier<?>> affixes = new ArrayList<>();
        affixes.addAll(data.getModifiers(VaultGearModifier.AffixType.PREFIX));
        affixes.addAll(data.getModifiers(VaultGearModifier.AffixType.SUFFIX));
        if (affixes.stream().anyMatch((modifier) -> modifier.hasCategory(VaultGearModifier.AffixCategory.FROZEN))) {
            return GearModification.Result.makeActionError("frozen", new Component[0]);
        }
        affixes.removeIf(modifier -> modifier.hasCategory(VaultGearModifier.AffixCategory.FROZEN) || (!modifier.hasCategory(VaultGearModifier.AffixCategory.CORRUPTED) && !modifier.hasCategory(VaultGearModifier.AffixCategory.LEGENDARY) && !modifier.hasCategory(VaultGearModifier.AffixCategory.GREATER) && !modifier.hasCategory(ModAffixCategories.UNUSUAL)));
        if (affixes.isEmpty()) {
            return GearModification.Result.makeActionError("no_modifiers");
        } else {
            for (VaultGearModifier<?> mod : affixes) {
                mod.addCategory(VaultGearModifier.AffixCategory.FROZEN);
                break;
            }
            data.write(stack);
            return GearModification.Result.makeSuccess();
        }
    }

    public static GearModification.Result addEtching(ItemStack gearStack, ItemStack etchingStack) {
        if (!gearStack.isEmpty() && !etchingStack.isEmpty()) {
            if (gearStack.getItem() instanceof VaultGearItem gear && etchingStack.getItem() instanceof EtchingItem) {
                VaultGearData gearData = VaultGearData.read(gearStack);
                if (gearData.hasAttribute(ModGearAttributes.ETCHING)) {
                    return GearModification.Result.errorInternal();
                } else if (gearData.isModifiable() && !gearData.getRarity().equals(VaultGearRarity.UNIQUE)) {
                    VaultGearData etchingData = VaultGearData.read(etchingStack);
                    ResourceLocation etchingId = etchingData.getFirstValue(ModGearAttributes.ETCHING).orElse(null);
                    if (etchingId == null) {
                        return GearModification.Result.errorInternal();
                    } else {
                        VaultEtchingConfig.EtchingEntry etchingConfig = ModConfigs.ETCHINGS.getEtchingConfig(etchingId);
                        if (etchingConfig == null) {
                            return GearModification.Result.errorInternal();
                        } else {
                            List<String> groups = etchingConfig.getTypeGroups();
                            if (!groups.isEmpty()) {
                                VaultGearType type = gear.getGearType(gearStack);
                                boolean allowed = groups.stream().anyMatch(g -> ModConfigs.ETCHINGS.getGroup(g).contains(type));
                                if (!allowed) {
                                    return GearModification.Result.errorInternal();
                                }
                            }

                            Random random = new Random();

                            VaultGearData outData = VaultGearData.read(gearStack);

                            int modifierFillAttempts = 0;

                            while(VaultGearModifierHelper.hasAnyOpenAffix(gearStack)) {
                                VaultGearModifierHelper.addNewModifier(gearStack, random.nextLong(), random);
                                modifierFillAttempts++;
                                if(modifierFillAttempts > 10) {
                                    break;
                                }
                            }

                            outData.setRarity(VaultGearRarity.UNIQUE);
                            outData.createOrReplaceAttributeValue(ModGearAttributes.ETCHING, etchingId);
                            etchingData.getModifiers(VaultGearModifier.AffixType.IMPLICIT)
                                    .forEach(modifier -> outData.addModifier(VaultGearModifier.AffixType.IMPLICIT, (VaultGearModifier<?>) modifier));
                            outData.write(gearStack);
                            String etchingName = etchingConfig.getName();
                            String gearName = gearStack.getHoverName().getString();
                            gearStack.setHoverName(new TextComponent(etchingName + " " + gearName));
                            return GearModification.Result.makeSuccess();
                        }
                    }
                } else {
                    return GearModification.Result.errorInternal();
                }
            } else {
                return GearModification.Result.errorInternal();
            }
        } else {
            return GearModification.Result.errorInternal();
        }
    }

    public static GearModification.Result reforgeModifiersForNewLevelForced(ItemStack stack, int newLevel, Random random, boolean takeRepairSlot) {
        VaultGearData data = VaultGearData.read(stack);
        if (data.getUsedRepairSlots() >= data.getRepairSlots() && takeRepairSlot) {
            return GearModification.Result.makeActionError("no_repair_slots");
        } else {
            newLevel = Math.min(100, newLevel);
            if (newLevel <= data.getItemLevel()) {
                return GearModification.Result.errorUnmodifiable();
            } else {
                VaultGearTierConfig cfg = VaultGearTierConfig.getConfig(stack).orElse(null);
                if (cfg == null) {
                    return GearModification.Result.errorUnmodifiable();
                } else {
                    data.setItemLevel(newLevel);
                    if (takeRepairSlot) {
                        data.setUsedRepairSlots(data.getUsedRepairSlots() + 1);
                    }

                    if(data.isImbued()) {
                        return GearModification.Result.errorUnmodifiable();
                    }

                    reforgeBaseAttributesForNewLevel(data, cfg, newLevel, random);
                    reforgeModifiersOfTypeForNewLevel(data, cfg, VaultGearModifier.AffixType.IMPLICIT, newLevel, random);
                    reforgeModifiersOfTypeForNewLevel(data, cfg, VaultGearModifier.AffixType.PREFIX, newLevel, random);
                    reforgeModifiersOfTypeForNewLevel(data, cfg, VaultGearModifier.AffixType.SUFFIX, newLevel, random);
                    data.write(stack);
                    return GearModification.Result.makeSuccess();
                }
            }
        }
    }

    public static GearModification.Result reforgeAllModifiers(ItemStack stack, Random random, int level, boolean takeRepairSlot) {
        VaultGearData data = VaultGearData.read(stack);
        if (data.getUsedRepairSlots() >= data.getRepairSlots() && takeRepairSlot) {
            return GearModification.Result.makeActionError("no_repair_slots");
        } else {
            VaultGearTierConfig cfg = VaultGearTierConfig.getConfig(stack).orElse(null);
            if (cfg == null) {
                return GearModification.Result.errorUnmodifiable();
            } else {
                if (takeRepairSlot) {
                    data.setUsedRepairSlots(data.getUsedRepairSlots() + 1);
                }

                if(data.isImbued()) {
                    return GearModification.Result.errorUnmodifiable();
                }

                reforgeBaseAttributesForNewLevel(data, cfg, level, random);
                reforgeModifiersOfTypeForNewLevel(data, cfg, VaultGearModifier.AffixType.IMPLICIT, level, random);
                reforgeModifiersOfTypeForNewLevel(data, cfg, VaultGearModifier.AffixType.PREFIX, level, random);
                reforgeModifiersOfTypeForNewLevel(data, cfg, VaultGearModifier.AffixType.SUFFIX, level, random);
                data.write(stack);
                return GearModification.Result.makeSuccess();
            }
        }
    }

    private static void reforgeBaseAttributesForNewLevel(VaultGearData data, VaultGearTierConfig cfg, int newLevel, Random random) {
        List<VaultGearAttributeInstance<?>> attributeInstances = new ArrayList<>();
        VaultGearData.Type.ATTRIBUTES.getAttributeSource(data).forEach(attributeInstances::add);

        for (VaultGearAttributeInstance<?> instance : attributeInstances) {
            VaultGearAttribute<?> attribute = instance.getAttribute();
            if (attribute != ModGearAttributes.CRAFTING_POTENTIAL
                    && attribute != ModGearAttributes.MAX_CRAFTING_POTENTIAL
                    && instance instanceof VaultGearModifier<?> modifier
                    && !modifier.hasCategory(VaultGearModifier.AffixCategory.FROZEN)
                    && !modifier.hasCategory(VaultGearModifier.AffixCategory.CRAFTED)) {
                VaultGearTierConfig.ModifierTierGroup tierGroup = cfg.getTierGroup(modifier.getModifierIdentifier());
                if (tierGroup != null) {
                    WeightedList<VaultGearTierConfig.ModifierOutcome<?>> outcomes = new WeightedList<>();
                    tierGroup.getModifiersForLevel(newLevel)
                            .forEach(tier -> outcomes.add(new VaultGearTierConfig.ModifierOutcome<>((VaultGearTierConfig.ModifierTier<?>) tier, tierGroup), tier.getWeight()));
                    if (!outcomes.isEmpty()) {
                        VaultGearTierConfig.ModifierOutcome<?> outcome = outcomes.getRandom(random).orElse(null);
                        if (outcome != null) {
                            VaultGearModifier<?> newModifier = outcome.makeModifier(random);
                            VaultGearAttributeComparator comparator = attribute.getAttributeComparator();
                            if (comparator != null && comparator.compare(modifier.getValue(), newModifier.getValue()) <= 0) {
                                for (VaultGearModifier.AffixCategory category : modifier.getCategories()) {
                                    newModifier.addCategory(category);
                                }

                                data.removeAttribute(modifier.getAttribute());
                                data.addAttribute(newModifier);
                            }
                        }
                    }
                }
            }
        }
    }

    private static void reforgeModifiersOfTypeForNewLevel(VaultGearData data, VaultGearTierConfig cfg, VaultGearModifier.AffixType type, int newLevel, Random random) {
        for (VaultGearModifier<?> modifier : new ArrayList<>(data.getModifiers(type))) {
            if (!modifier.hasCategory(VaultGearModifier.AffixCategory.FROZEN) && !modifier.hasCategory(VaultGearModifier.AffixCategory.CRAFTED)) {
                if (modifier.hasCategory(VaultGearModifier.AffixCategory.LEGENDARY)) {
                    reforgeLegendaryModifierForNewLevel(data, cfg, modifier, type, newLevel, random);
                } else {
                    reforgeModifierForNewLevel(data, cfg, modifier, type, newLevel, random);
                }
            }
        }
    }

    private static void reforgeModifierForNewLevel(VaultGearData data, VaultGearTierConfig cfg, VaultGearModifier<?> modifier, VaultGearModifier.AffixType type, int newLevel, Random random) {
        VaultGearTierConfig.ModifierTierGroup tierGroup = cfg.getTierGroup(modifier.getModifierIdentifier());
        if (tierGroup != null) {
            WeightedList<VaultGearTierConfig.ModifierOutcome<?>> outcomes = new WeightedList<>();
            tierGroup.getModifiersForLevel(newLevel)
                    .forEach(tier -> outcomes.add(new VaultGearTierConfig.ModifierOutcome<>((VaultGearTierConfig.ModifierTier<?>) tier, tierGroup), tier.getWeight()));
            if (!outcomes.isEmpty()) {
                VaultGearTierConfig.ModifierOutcome<?> outcome = outcomes.getRandom(random).orElse(null);
                if (outcome != null) {
                    VaultGearModifier<?> newModifier = outcome.makeModifier(random);
                    VaultGearAttributeComparator comparator = modifier.getAttribute().getAttributeComparator();
                    if (comparator != null && comparator.compare(modifier.getValue(), newModifier.getValue()) <= 0) {
                        for (VaultGearModifier.AffixCategory category : modifier.getCategories()) {
                            newModifier.addCategory(category);
                        }

                        newModifier.setModifierGroup(modifier.getModifierGroup());
                        newModifier.setModifierIdentifier(modifier.getModifierIdentifier());
                        data.removeModifier(modifier);
                        data.addModifier(type, newModifier);
                    }
                }
            }
        }
    }

    private static void reforgeLegendaryModifierForNewLevel(VaultGearData data, VaultGearTierConfig cfg, VaultGearModifier<?> legendary, VaultGearModifier.AffixType type, int newLevel, Random random) {
        VaultGearTierConfig.ModifierTierGroup tierGroup = cfg.getTierGroup(legendary.getModifierIdentifier());
        if (tierGroup != null) {
            VaultGearTierConfig.ModifierTier<?> maxTier = tierGroup.getHighestForLevel(newLevel);
            if (maxTier != null) {
                int targetTier = Math.min(maxTier.getModifierTier() + 2, tierGroup.size() - 1);
                VaultGearTierConfig.ModifierTier<?> targetTierModifier = tierGroup.getModifierForTier(targetTier);
                if (targetTierModifier == null) {
                    targetTierModifier = maxTier;
                }

                VaultGearModifier<?> newModifier = targetTierModifier.makeModifier(tierGroup, random);
                VaultGearAttributeComparator comparator = legendary.getAttribute().getAttributeComparator();
                if (comparator != null && comparator.compare(legendary.getValue(), newModifier.getValue()) <= 0) {
                    for (VaultGearModifier.AffixCategory category : legendary.getCategories()) {
                        newModifier.addCategory(category);
                    }

                    newModifier.setModifierGroup(legendary.getModifierGroup());
                    newModifier.setModifierIdentifier(legendary.getModifierIdentifier());
                    data.removeModifier(legendary);
                    data.addModifier(type, newModifier);
                }
            }
        }
    }

    public static GearModification.Result increaseMapTier(ItemStack stack) {
        if(!(stack.getItem() instanceof VaultMapItem)) {
            return GearModification.Result.makeActionError("no_modifiers");
        }

        VaultGearData data = VaultGearData.read(stack);

        if(!data.hasAttribute(xyz.iwolfking.woldsvaults.init.ModGearAttributes.MAP_TIER)) {
            return GearModification.Result.makeActionError("no_modifiers");
        }

        int mapTier = data.getFirstValue(xyz.iwolfking.woldsvaults.init.ModGearAttributes.MAP_TIER).orElse(0);

        if(mapTier == WoldConstants.MAX_MAP_TIER) {
            return GearModification.Result.makeActionError("max_map_tier");
        }

        Random random = new Random();

        data.createOrReplaceAttributeValue(xyz.iwolfking.woldsvaults.init.ModGearAttributes.MAP_TIER, mapTier + 1);
        data.write(stack);
        reforgeAllModifiers(stack, random, 100,false);
        return GearModification.Result.makeSuccess();
    }

    public static GearModification.Result addSealedModifier(ItemStack stack, Random random, float addChance) {
        VaultGearData data = VaultGearData.read(stack);
        if (!data.isModifiable()) {
            return GearModification.Result.errorUnmodifiable();
        }

        VaultGearTierConfig cfg = VaultGearTierConfig.getConfig(stack).orElse(null);
        if (cfg == null || cfg.getSealOutcomes().isEmpty()) {
            return GearModification.Result.errorUnmodifiable();
        }

        Tuple<VaultGearModifier.AffixType, VaultGearModifier<?>> toReplace = random.nextFloat() < addChance
            ? null
            : SealGearModificationAccessor.callPickRandomExplicit(stack, data, random).orElse(null);

        var affixType = toReplace == null ? null : toReplace.getA();
        return SealGearModificationAccessor.callRollSealOutcome(stack, data, cfg, affixType, null, random).map(rolled -> {
            VaultGearModifier<?> modifier = rolled.getB();
            modifier.addCategory(VaultGearModifier.AffixCategory.CORRUPTED);
            if (toReplace == null) {
                data.addModifier(rolled.getA(), modifier);
            } else if (!data.replaceModifierInPlace(toReplace.getB(), modifier)) {
                return GearModification.Result.makeActionError("no_modifiers");
            }
            data.write(stack);
            return GearModification.Result.makeSuccess();
        }).orElse(GearModification.Result.makeActionError("no_modifiers"));
    }

}
