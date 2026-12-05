package xyz.iwolfking.woldsvaults.init;

import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.level.Level;
import net.minecraftforge.network.NetworkRegistry;
import net.minecraftforge.network.PacketDistributor;
import net.minecraftforge.network.simple.SimpleChannel;
import xyz.iwolfking.woldsvaults.WoldsVaults;
import xyz.iwolfking.woldsvaults.network.message.*;
import xyz.iwolfking.woldsvaults.network.packets.*;

public class ModNetwork {
    private static int id = 0;
    private static final String PROTOCOL_VERSION = "1.0.0";

    public static final SimpleChannel CHANNEL = NetworkRegistry.ChannelBuilder
            .named(WoldsVaults.id("woldsvaults"))
            .clientAcceptedVersions(PROTOCOL_VERSION::equals)
            .serverAcceptedVersions(PROTOCOL_VERSION::equals)
            .networkProtocolVersion(() -> PROTOCOL_VERSION)
            .simpleChannel();

    public static void init() {
        CHANNEL.registerMessage(id++, StopFlightMessage.class, StopFlightMessage::encode, StopFlightMessage::decode, StopFlightMessage::handle);
        CHANNEL.registerMessage(id++, OpenFloatingTextScreenPacket.class, OpenFloatingTextScreenPacket::encode, OpenFloatingTextScreenPacket::decode, OpenFloatingTextScreenPacket::handle);
        CHANNEL.registerMessage(id++, UpdateFloatingTextPacket.class, UpdateFloatingTextPacket::encode, UpdateFloatingTextPacket::decode, UpdateFloatingTextPacket::handle);
        CHANNEL.registerMessage(id++, TimeTrialLeaderboardS2CPacket.class, TimeTrialLeaderboardS2CPacket::encode, TimeTrialLeaderboardS2CPacket::decode, TimeTrialLeaderboardS2CPacket::handle);
        CHANNEL.registerMessage(id++, BrewingAltarParticleMessage.class, BrewingAltarParticleMessage::encode, BrewingAltarParticleMessage::decode, BrewingAltarParticleMessage::handle);
        CHANNEL.registerMessage(id++, ClientboundSyncGamerulesMessage.class, ClientboundSyncGamerulesMessage::encode, ClientboundSyncGamerulesMessage::decode, ClientboundSyncGamerulesMessage::handle);
        CHANNEL.registerMessage(id++, ElixirParticleMessage.class, ElixirParticleMessage::encode, ElixirParticleMessage::decode, ElixirParticleMessage::handle);
        CHANNEL.registerMessage(id++, MagicMissileWarningMessage.class, MagicMissileWarningMessage::encode, MagicMissileWarningMessage::decode, MagicMissileWarningMessage::handle);
        CHANNEL.registerMessage(id++, LuckyHitCooldownParticleMessage.class, LuckyHitCooldownParticleMessage::encode, LuckyHitCooldownParticleMessage::decode, LuckyHitCooldownParticleMessage::handle);
        CHANNEL.registerMessage(id++, ServerboundSetTrinketSpeedCapPacket.class, ServerboundSetTrinketSpeedCapPacket::encode, ServerboundSetTrinketSpeedCapPacket::decode, ServerboundSetTrinketSpeedCapPacket::handle);
        CHANNEL.registerMessage(id++, ServerboundOpenTrinketPouchPacket.class, ServerboundOpenTrinketPouchPacket::encode, ServerboundOpenTrinketPouchPacket::decode, ServerboundOpenTrinketPouchPacket::handle);
        CHANNEL.registerMessage(id++, ClientboundTrinketPouchStatePacket.class, ClientboundTrinketPouchStatePacket::encode, ClientboundTrinketPouchStatePacket::decode, ClientboundTrinketPouchStatePacket::handle);
        CHANNEL.registerMessage(id++, ServerboundRenameTrinketPouchPresetPacket.class, ServerboundRenameTrinketPouchPresetPacket::encode, ServerboundRenameTrinketPouchPresetPacket::decode, ServerboundRenameTrinketPouchPresetPacket::handle);
        CHANNEL.registerMessage(id++, SuppressorUpdateMessage.class, SuppressorUpdateMessage::encode, SuppressorUpdateMessage::decode, SuppressorUpdateMessage::handle);
        CHANNEL.registerMessage(id++, ServerboundSwitchWorkstationPacket.class, ServerboundSwitchWorkstationPacket::encode, ServerboundSwitchWorkstationPacket::decode, ServerboundSwitchWorkstationPacket::handle);
        CHANNEL.registerMessage(id++, DepositBackpackPacket.class, DepositBackpackPacket::encode, DepositBackpackPacket::decode, DepositBackpackPacket::handle);
        CHANNEL.registerMessage(id++, VaultRodAttackMessage.class, VaultRodAttackMessage::encode, VaultRodAttackMessage::decode, VaultRodAttackMessage::handle);
        CHANNEL.registerMessage(id++, ClientboundAlchemyParticleMessage.class, ClientboundAlchemyParticleMessage::encode, ClientboundAlchemyParticleMessage::decode, ClientboundAlchemyParticleMessage::handle);
        CHANNEL.registerMessage(id++, ClientboundAlchemySecondParticleMessage.class, ClientboundAlchemySecondParticleMessage::encode, ClientboundAlchemySecondParticleMessage::decode, ClientboundAlchemySecondParticleMessage::handle);
        CHANNEL.registerMessage(id++, ServerboundSetBooleanGamerulePacket.class, ServerboundSetBooleanGamerulePacket::encode, ServerboundSetBooleanGamerulePacket::decode, ServerboundSetBooleanGamerulePacket::handle);
    }

    public static <T> void sendToServer(T message) {
        CHANNEL.sendToServer(message);
    }

    public static <T> void sendToClient(T message, ServerPlayer player) {
        CHANNEL.send(PacketDistributor.PLAYER.with(() -> player), message);
    }

    public static <T> void sendToAllClients(T message) {
        CHANNEL.send(PacketDistributor.ALL.noArg(), message);
    }

    public static <T> void sendToLevel(T message, Level level) {
        CHANNEL.send(PacketDistributor.DIMENSION.with(level::dimension), message);
    }
}
