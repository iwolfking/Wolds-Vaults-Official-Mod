package xyz.iwolfking.woldsvaults.datagen;

import iskallia.vault.VaultMod;
import net.minecraft.data.DataGenerator;
import xyz.iwolfking.vhapi.api.datagen.AbstractUniqueEffectsProvider;
import xyz.iwolfking.woldsvaults.WoldsVaults;

public class ModUniqueEffectsProvider extends AbstractUniqueEffectsProvider {
    public ModUniqueEffectsProvider(DataGenerator generator) {
        super(generator, WoldsVaults.MOD_ID);
    }

    @Override
    public void registerConfigs() {
        add("wolds", b -> b
            .effect(VaultMod.id("u_lucky_lucky_tm"), "Lucky Lucky", "Fortune smiles on you, granting <#6DF5A3>Luck<reset>")
            .effect(VaultMod.id("mod_imploding_javelin"), "Singularity", "<white>Javelin<reset> hits also cast <white>Implode<reset> on the mob they hit")
            .effect(VaultMod.id("mod_dripping_lava"), "Dripping Lava", "Melee hits sometimes spill <#FF7A1F>Lava<reset> next to the mob")
            .effect(VaultMod.id("mod_poison_trail"), "Toxic Footsteps", "Walking leaves a trail that <#8BD94A>Poisons<reset> mobs for %tduration seconds"));
    }
}
