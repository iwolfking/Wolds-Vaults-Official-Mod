package xyz.iwolfking.woldsvaults.api.util;

import iskallia.vault.gear.VaultGearRarity;
import xyz.iwolfking.woldsvaults.init.ModVaultGearRarities;

public class VaultGearClassificationHelper {
    public static int getMapModifierCount(VaultGearRarity rarity) {
        if(rarity == ModVaultGearRarities.MYTHIC) {
            return 14;
        }
        return switch (rarity) {
            case OMEGA -> 10;
            case EPIC -> 8;
            case RARE -> 6;
            case COMMON -> 4;
            case SCRAPPY -> 2;
            default -> 0;
        };
    }
}
