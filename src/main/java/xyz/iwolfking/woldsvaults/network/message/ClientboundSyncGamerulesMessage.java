package xyz.iwolfking.woldsvaults.network.message;

import net.minecraft.client.Minecraft;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.world.level.GameRules;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;
import net.minecraftforge.network.NetworkEvent;
import xyz.iwolfking.woldsvaults.api.util.GameruleHelper;
import xyz.iwolfking.woldsvaults.init.ModGameRules;

import java.util.Map;
import java.util.function.Supplier;

public class ClientboundSyncGamerulesMessage {
    private final Map<String, Boolean> gamerules;

    public ClientboundSyncGamerulesMessage(Map<String, Boolean> gamerules) {
        this.gamerules = gamerules;
    }

    public static void encode(ClientboundSyncGamerulesMessage message, FriendlyByteBuf buffer) {
        buffer.writeMap(message.gamerules, FriendlyByteBuf::writeUtf, FriendlyByteBuf::writeBoolean);
    }

    public static ClientboundSyncGamerulesMessage decode(FriendlyByteBuf buffer) {
        return new ClientboundSyncGamerulesMessage(buffer.readMap(FriendlyByteBuf::readUtf, FriendlyByteBuf::readBoolean));
    }

    public static void handle(ClientboundSyncGamerulesMessage message, Supplier<NetworkEvent.Context> contextSupplier) {
        NetworkEvent.Context context = contextSupplier.get();
        context.enqueueWork(() -> handle(message));
        context.setPacketHandled(true);
    }

    @OnlyIn(Dist.CLIENT)
    private static void handle(ClientboundSyncGamerulesMessage message) {
        Minecraft minecraft = Minecraft.getInstance();
        LocalPlayer player = minecraft.player;
        if (player != null) {
            GameRules gameRules = player.getLevel().getGameRules();
            for (Map.Entry<String, Boolean> entry : message.gamerules.entrySet()) {
                GameRules.Key<GameRules.BooleanValue> key = GameruleHelper.getBooleanRule(entry.getKey());
                if (key != null && entry.getValue() != null) {
                    gameRules.getRule(key).set(entry.getValue(), null);
                }
            }
        }
    }
}
