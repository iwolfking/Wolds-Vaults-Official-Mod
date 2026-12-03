package xyz.iwolfking.woldsvaults.config;

import com.google.gson.annotations.Expose;
import iskallia.vault.config.Config;

import javax.annotation.Nullable;

/**
 * Health damage budgets, generated as {@code vault_configs/health_damage_budget/health_damage_budget.json}. Each
 * budget is the largest share of a target's maximum health, from 0 to 1, that damage scaled by its maximum or current
 * health may remove from a boss ({@code bossBudget}) or an elite ({@code eliteBudget}).
 */
public class HealthDamageBudgetConfig extends Config implements WoldsTable {
    @Expose public float bossBudget;
    @Expose public float eliteBudget;

    @Override
    public String getName() {
        return "health_damage_budget";
    }

    @Override
    protected void reset() {
    }

    @Nullable
    @Override
    public String validate() {
        if (!(this.bossBudget > 0.0F && this.bossBudget < 1.0F)) {
            return "the boss budget is outside (0, 1)";
        }
        if (!(this.eliteBudget > 0.0F && this.eliteBudget < 1.0F)) {
            return "the elite budget is outside (0, 1)";
        }
        return null;
    }
}
