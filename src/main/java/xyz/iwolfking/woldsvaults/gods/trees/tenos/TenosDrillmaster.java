package xyz.iwolfking.woldsvaults.gods.trees.tenos;

import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import xyz.iwolfking.woldsvaults.api.data.WoldConstants;

/** Drillmaster: raises the Fortune cap for the holder. Server-side reads only. */
public final class TenosDrillmaster {
    private TenosDrillmaster() {
    }

    public static boolean hasRaisedFortuneCap(LivingEntity entity) {
        return entity instanceof ServerPlayer player && TenosNodes.isActive(player, TenosNodes.DRILLMASTER);
    }

    public static int raisedFortuneCap() {
        return TenosNodeHandlers.params(TenosNodes.DRILLMASTER,
                TenosNodeHandlers.DrillmasterParams.class).raised_fortune_cap();
    }

    /** The highest Fortune level that counts for {@code entity}: the raised cap with Drillmaster, else the base cap. */
    public static int fortuneCap(Entity entity) {
        return entity instanceof LivingEntity living && hasRaisedFortuneCap(living) ? raisedFortuneCap()
                : WoldConstants.BASE_FORTUNE_CAP;
    }
}
