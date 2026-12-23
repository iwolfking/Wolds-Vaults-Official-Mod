package xyz.iwolfking.woldsvaults.datagen;

import iskallia.vault.config.gear.VaultGearTagConfig;
import net.minecraft.data.DataGenerator;
import xyz.iwolfking.vhapi.api.datagen.AbstractVaultGearTagProvider;
import xyz.iwolfking.woldsvaults.WoldsVaults;

import java.util.List;

public class ModVaultGearTagProvider extends AbstractVaultGearTagProvider {
    protected ModVaultGearTagProvider(DataGenerator generator) {

        super(generator, WoldsVaults.MOD_ID);
    }

    @Override
    public void registerConfigs() {
        add("wold_tags", builder -> {
            builder.add("BaseWeaponType", new VaultGearTagConfig.ModTagGroup(
                "Weapon Type",
                    0xFFFFFF,
                    List.of()
            ).addTag("weaponType"));
        });
    }
}
