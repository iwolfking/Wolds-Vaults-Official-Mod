package xyz.iwolfking.woldsvaults.datagen;

import net.minecraft.data.DataGenerator;
import xyz.iwolfking.woldsvaults.config.VoidLiquidConfig;
import xyz.iwolfking.woldsvaults.datagen.lib.AbstractWoldsTableProvider;

/** What void liquid does to a player standing in it. */
public class ModVoidLiquidProvider extends AbstractWoldsTableProvider {
    public ModVoidLiquidProvider(DataGenerator generator) {
        super(generator, "hazards");
    }

    /** The void liquid table. */
    public static VoidLiquidConfig voidLiquid() {
        VoidLiquidConfig table = new VoidLiquidConfig();
        table.timeAccelerationAmplifier = 3;
        table.timeAccelerationTicks = 2;
        table.blindnessTicks = 100;
        table.blindnessRefreshTicks = 40;
        return table;
    }

    @Override
    public void registerConfigs() {
        this.table("void_liquid", voidLiquid());
    }
}
