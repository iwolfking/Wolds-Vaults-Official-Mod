package xyz.iwolfking.woldsvaults.network.packets;

import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.level.GameRules;
import net.minecraftforge.network.NetworkEvent;
import xyz.iwolfking.woldsvaults.api.util.GameruleHelper;

import java.util.function.Supplier;

public record ServerboundSetBooleanGamerulePacket(String ruleKey, boolean value) {

    public static void encode(ServerboundSetBooleanGamerulePacket msg, FriendlyByteBuf buf) {
        buf.writeUtf(msg.ruleKey);
        buf.writeBoolean(msg.value);
    }

    public static ServerboundSetBooleanGamerulePacket decode(FriendlyByteBuf buf) {
        return new ServerboundSetBooleanGamerulePacket(buf.readUtf(), buf.readBoolean());
    }

    public static void handle(ServerboundSetBooleanGamerulePacket msg, Supplier<NetworkEvent.Context> ctxSupplier) {
        NetworkEvent.Context ctx = ctxSupplier.get();
        ctx.enqueueWork(() -> {
            ServerPlayer sender = ctx.getSender();
            if (sender == null || !sender.hasPermissions(2)) {
                return;
            }
            MinecraftServer server = sender.getServer();
            if (server == null) {
                return;
            }
            GameRules.Key<GameRules.BooleanValue> key = GameruleHelper.getBooleanRule(msg.ruleKey);
            if (key != null) {
                server.getGameRules().getRule(key).set(msg.value, server);
                GameruleHelper.syncGameRules(server.overworld(), server.getPlayerList().getPlayers());
            }
        });
        ctx.setPacketHandled(true);
    }
}