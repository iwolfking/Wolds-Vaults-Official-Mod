package xyz.iwolfking.woldsvaults.fluids;

import iskallia.vault.core.vault.Vault;
import iskallia.vault.core.vault.objective.HeraldObjective;
import iskallia.vault.fluid.block.VoidFluidBlock;
import iskallia.vault.init.ModEffects;
import iskallia.vault.world.data.DownedPlayerManager;
import iskallia.vault.world.data.ServerVaults;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.AABB;
import net.minecraftforge.event.TickEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import xyz.iwolfking.woldsvaults.WoldsVaults;
import xyz.iwolfking.woldsvaults.config.VoidLiquidConfig;

import java.util.Optional;

/**
 * Void liquid drains vault time only while a player stands in it. Each server tick a player inside void liquid gets
 * a Time Acceleration that lasts just past the next tick, so it ends as soon as they step out.
 */
@Mod.EventBusSubscriber(modid = WoldsVaults.MOD_ID)
public final class VoidLiquidDrain {
    private VoidLiquidDrain() {
    }

    @SubscribeEvent
    public static void onPlayerTick(TickEvent.PlayerTickEvent event) {
        if (event.phase != TickEvent.Phase.END || !(event.player instanceof ServerPlayer player) || player.isSpectator()) {
            return;
        }
        if (ServerVaults.get(player.level).isPresent() && isInVoidLiquid(player)) {
            VoidFluidBlock.affectPlayer(player);
        }
    }

    /** Applies the table's Time Acceleration and blindness to a player standing in void liquid. */
    public static void affect(ServerPlayer player, VoidLiquidConfig config) {
        Optional<Vault> vault = ServerVaults.get(player.level);
        if (vault.isEmpty() || !vault.get().get(Vault.OBJECTIVES).getAll(HeraldObjective.class).isEmpty()) {
            return;
        }
        if (!DownedPlayerManager.isPlayerDowned(player)) {
            MobEffectInstance current = player.getEffect(ModEffects.TIMER_ACCELERATION);
            if (current == null || current.getAmplifier() < config.timeAccelerationAmplifier
                    || current.getDuration() < config.timeAccelerationTicks) {
                player.addEffect(new MobEffectInstance(ModEffects.TIMER_ACCELERATION, config.timeAccelerationTicks,
                        config.timeAccelerationAmplifier));
            }
        }
        MobEffectInstance blindness = player.getEffect(MobEffects.BLINDNESS);
        if (blindness == null || blindness.getDuration() < config.blindnessRefreshTicks) {
            player.addEffect(new MobEffectInstance(MobEffects.BLINDNESS, config.blindnessTicks));
        }
    }

    private static boolean isInVoidLiquid(ServerPlayer player) {
        Level level = player.level;
        AABB box = player.getBoundingBox().deflate(1.0E-7);
        for (BlockPos pos : BlockPos.betweenClosed(new BlockPos(box.minX, box.minY, box.minZ),
                new BlockPos(box.maxX, box.maxY, box.maxZ))) {
            if (level.getBlockState(pos).getBlock() instanceof VoidFluidBlock) {
                return true;
            }
        }
        return false;
    }
}
