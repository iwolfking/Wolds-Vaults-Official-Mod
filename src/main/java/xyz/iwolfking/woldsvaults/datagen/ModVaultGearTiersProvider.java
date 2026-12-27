package xyz.iwolfking.woldsvaults.datagen;

import iskallia.vault.config.gear.VaultGearTierConfig;
import net.minecraft.data.DataGenerator;
import xyz.iwolfking.woldsvaults.api.data.gear.lib.UnusualModifierLib;
import xyz.iwolfking.woldsvaults.datagen.lib.AbstractWoldsVaultGearConfigProvider;
import xyz.iwolfking.woldsvaults.init.ModModifierAffixTagGroups;

public class ModVaultGearTiersProvider extends AbstractWoldsVaultGearConfigProvider {
    public ModVaultGearTiersProvider(DataGenerator generator) {
        super(generator);
    }

    @Override
    public void registerConfigs() {
        addToJewel(ModModifierAffixTagGroups.UNUSUAL_SUFFIX, vaultGearAttributeGroupBuilder -> {
            vaultGearAttributeGroupBuilder.addModifier(UnusualModifierLib.HEALING_EFFECTIVENESS_JEWEL);
            vaultGearAttributeGroupBuilder.addModifier(UnusualModifierLib.MANA_REGEN_JEWEL);
            vaultGearAttributeGroupBuilder.addModifier(UnusualModifierLib.KNOCKBACK_RESISTANCE_JEWEL);
            vaultGearAttributeGroupBuilder.addModifier(UnusualModifierLib.VEIN_MINER_LEVEL_JEWEL);
        });

        addToMaps(ModModifierAffixTagGroups.UNUSUAL_PREFIX, vaultGearAttributeGroupBuilder -> {
            vaultGearAttributeGroupBuilder.addModifier(UnusualModifierLib.CORROSIVE);
            vaultGearAttributeGroupBuilder.addModifier(UnusualModifierLib.EXTRA_REINFORCED);
            vaultGearAttributeGroupBuilder.addModifier(UnusualModifierLib.TIRED);
            vaultGearAttributeGroupBuilder.addModifier(UnusualModifierLib.LEECH);
            vaultGearAttributeGroupBuilder.addModifier(UnusualModifierLib.BLESSED);
            vaultGearAttributeGroupBuilder.addModifier(UnusualModifierLib.FRENZY);
            vaultGearAttributeGroupBuilder.addModifier(UnusualModifierLib.JUMPY);
            vaultGearAttributeGroupBuilder.addModifier(UnusualModifierLib.KILL_NOVA);
        });

        addToMaps(ModModifierAffixTagGroups.UNUSUAL_SUFFIX, vaultGearAttributeGroupBuilder -> {
            vaultGearAttributeGroupBuilder.addModifier(UnusualModifierLib.NON_LETHAL);
            vaultGearAttributeGroupBuilder.addModifier(UnusualModifierLib.DOOR_HUNTER);
            vaultGearAttributeGroupBuilder.addModifier(UnusualModifierLib.SWEET_RETRO);
            vaultGearAttributeGroupBuilder.addModifier(UnusualModifierLib.HUNGER);
            vaultGearAttributeGroupBuilder.addModifier(UnusualModifierLib.HAUNTED_MANSION);
            vaultGearAttributeGroupBuilder.addModifier(UnusualModifierLib.KILL_FROST_NOVA);
            vaultGearAttributeGroupBuilder.addModifier(UnusualModifierLib.BACKWARDS);
        });
    }
}
