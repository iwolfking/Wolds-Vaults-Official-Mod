package xyz.iwolfking.woldsvaults.extraction.parts;

import iskallia.vault.VaultMod;
import iskallia.vault.config.VaultRecyclerConfig;
import iskallia.vault.config.entry.ChanceItemStackEntry;
import iskallia.vault.config.entry.ConditionalChanceItemStackEntry;
import iskallia.vault.gear.VaultGearRarity;
import iskallia.vault.init.ModConfigs;
import xyz.iwolfking.woldsvaults.api.core.WoldLogger;

import java.util.Map;

public final class ExtractorRecycling {
    private ExtractorRecycling() {
    }

    /**
     * The vault recycler's gear output resolved for a non-crafted, non-legendary item of the given rarity: the rarity's
     * bonus chance and any rarity-conditional extra output are applied here, so every recycler that reads it treats
     * blueprints and parts like vault gear of that rarity.
     */
    public static VaultRecyclerConfig.RecyclerOutput gearOutput(VaultGearRarity rarity) {
        VaultRecyclerConfig.RecyclerOutput gear = ModConfigs.VAULT_RECYCLER.getRecyclingOutput(VaultMod.id("gear")).orElse(null);
        if (gear == null) {
            WoldLogger.errorOnce("extractor_recycling.gear", "Vault recycler config has no 'the_vault:gear' output; extractor parts recycle with the default output.");
            gear = ModConfigs.VAULT_RECYCLER.getDefaultRecyclingOutput();
        }
        float bonus = ModConfigs.VAULT_RECYCLER.getAdditionalOutputRarityChance(rarity);
        return new VaultRecyclerConfig.RecyclerOutput(
                gear.getMainOutput().adjustChance(bonus),
                resolve(gear.getExtraOutput1(), rarity, bonus),
                resolve(gear.getExtraOutput2(), rarity, bonus));
    }

    /**
     * The extra output gear of this rarity would roll, as an unconditional entry. A recycler rolls an unconditional
     * extra output's chance twice, so the entry stores the square root of the gear chance.
     */
    private static ConditionalChanceItemStackEntry resolve(ConditionalChanceItemStackEntry entry, VaultGearRarity rarity, float bonus) {
        ChanceItemStackEntry picked = entry.adjustChance(bonus);
        for (Map.Entry<ConditionalChanceItemStackEntry.Condition, ChanceItemStackEntry> conditional : entry.getConditionalOutputs().entrySet()) {
            if (conditional.getKey().matches(rarity, false, false)) {
                picked = conditional.getValue();
                break;
            }
        }
        float chance = (float) Math.sqrt(Math.max(0.0F, picked.getChance()));
        return new ConditionalChanceItemStackEntry(picked.getMatchingStack(), picked.getMinCount(), picked.getMaxCount(), chance);
    }
}
