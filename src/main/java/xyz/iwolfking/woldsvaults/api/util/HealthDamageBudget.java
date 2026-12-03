package xyz.iwolfking.woldsvaults.api.util;

import atomicstryker.infernalmobs.common.InfernalMobsCore;
import iskallia.vault.entity.boss.VaultBossBaseEntity;
import iskallia.vault.entity.champion.ChampionLogic;
import iskallia.vault.event.ActiveFlags;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.world.entity.LivingEntity;
import xyz.iwolfking.woldsvaults.api.core.WoldLogger;
import xyz.iwolfking.woldsvaults.config.HealthDamageBudgetConfig;
import xyz.iwolfking.woldsvaults.init.ModConfigs;

/**
 * Bounds damage scaled by a target's maximum or current health on bosses and elites. Each such target keeps the
 * running total {@code R} of raw health-scaled damage it has been dealt, as a share of its maximum health, and the
 * share actually removed is {@code B * R / (B + R)}, where {@code B} is the tier's budget. The removed share stays
 * below {@code B}, so these sources can shorten a kill by at most a factor of {@code 1 / (1 - B)}. The total is
 * shared by every attacker and every source.
 */
public final class HealthDamageBudget {
    private static final String RAW_SHARE_KEY = "woldsvaults_health_damage_raw";

    private HealthDamageBudget() {
    }

    /** Vault bosses, hyperbosses, the Vessel and artifact bosses. */
    public static boolean isBoss(LivingEntity entity) {
        return DerivedHit.isBoss(entity) || entity instanceof VaultBossBaseEntity;
    }

    /** Champions, elite-modifier mobs and infernal mobs. */
    public static boolean isElite(LivingEntity entity) {
        return ChampionLogic.isChampion(entity) || VaultMobUtils.isEliteMob(entity) || InfernalMobsCore.getMobModifiers(entity) != null;
    }

    /** Whether health-scaled damage to {@code target} is drawn from a budget. */
    public static boolean covers(LivingEntity target) {
        return isBoss(target) || isElite(target);
    }

    /**
     * Adds {@code raw} health-scaled damage to the target's running total and returns the damage it removes. Only
     * for targets {@link #covers} accepts.
     */
    public static float spend(LivingEntity target, float raw) {
        float maxHealth = target.getMaxHealth();
        if (!(raw > 0.0F) || !Float.isFinite(raw) || !(maxHealth > 0.0F) || !Float.isFinite(maxHealth)) {
            return 0.0F;
        }
        HealthDamageBudgetConfig table = ModConfigs.HEALTH_DAMAGE_BUDGET;
        if (table == null) {
            WoldLogger.errorOnce("health_damage_budget_missing",
                    "The health damage budget table is not loaded; health-scaled damage deals nothing to bosses and elites");
            return 0.0F;
        }
        double budget = isBoss(target) ? table.bossBudget : table.eliteBudget;
        CompoundTag data = target.getPersistentData();
        double before = data.getDouble(RAW_SHARE_KEY);
        double after = before + raw / maxHealth;
        data.putDouble(RAW_SHARE_KEY, after);
        double removed = budget * (after / (budget + after) - before / (budget + before));
        return (float) (removed * maxHealth);
    }

    /** Spends {@code raw} from the target's budget and deals the result as true damage, without on-hit procs. */
    public static void deal(LivingEntity attacker, LivingEntity target, float raw) {
        float amount = spend(target, raw);
        ActiveFlags.IS_AOE_ATTACKING.push();
        try {
            VaultTrueDamage.deal(attacker, target, amount);
        } finally {
            ActiveFlags.IS_AOE_ATTACKING.pop();
        }
    }
}
