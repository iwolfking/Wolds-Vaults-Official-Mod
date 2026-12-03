package xyz.iwolfking.woldsvaults.datagen;

import net.minecraft.data.DataGenerator;
import xyz.iwolfking.woldsvaults.config.HealthDamageBudgetConfig;
import xyz.iwolfking.woldsvaults.datagen.lib.AbstractWoldsTableProvider;

/** Generates the health damage budgets for bosses and elites. */
public class ModHealthDamageBudgetProvider extends AbstractWoldsTableProvider {

    public ModHealthDamageBudgetProvider(DataGenerator generator) {
        super(generator, "health_damage_budget");
    }

    @Override
    public void registerConfigs() {
        table("health_damage_budget", healthDamageBudget());
    }

    /** The health damage budget table. */
    public static HealthDamageBudgetConfig healthDamageBudget() {
        HealthDamageBudgetConfig table = new HealthDamageBudgetConfig();
        table.bossBudget = 1.0F / 3.0F;
        table.eliteBudget = 0.5F;
        return table;
    }
}
