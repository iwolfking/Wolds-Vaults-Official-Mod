package xyz.iwolfking.woldsvaults.api.util;

import gaia.entity.AbstractGaiaEntity;
import net.minecraft.world.entity.LivingEntity;

public class CurrentHealthDamageHelper {

    /** The share of current health damage a target outside {@link HealthDamageBudget#covers} takes. */
    public static float getDamageReductionForType(LivingEntity target) {
        if(target instanceof AbstractGaiaEntity) {
            return 0.5F;
        }
        else {
            return 1.0F;
        }
    }


    public static float getCurrentHealthDamage(float damagePercentage, LivingEntity target) {
        float raw = damagePercentage * target.getHealth();
        return HealthDamageBudget.covers(target)
                ? HealthDamageBudget.spend(target, raw)
                : raw * getDamageReductionForType(target);
    }
}
