package xyz.iwolfking.woldsvaults.datagen;

import net.minecraft.data.DataGenerator;
import xyz.iwolfking.woldsvaults.config.RegenerationConfig;
import xyz.iwolfking.woldsvaults.datagen.lib.AbstractWoldsTableProvider;

/** Generates the extra healing Regeneration gives past the level where vanilla heals every tick. */
public class ModRegenerationProvider extends AbstractWoldsTableProvider {

    public ModRegenerationProvider(DataGenerator generator) {
        super(generator, "regeneration");
    }

    @Override
    public void registerConfigs() {
        table("regeneration", regeneration());
    }

    /** The Regeneration table. */
    public static RegenerationConfig regeneration() {
        RegenerationConfig table = new RegenerationConfig();
        table.healPerExtraLevel = 0.25F;
        return table;
    }
}
