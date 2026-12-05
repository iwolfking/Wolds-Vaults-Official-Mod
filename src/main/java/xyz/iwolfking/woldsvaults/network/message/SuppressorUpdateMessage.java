package xyz.iwolfking.woldsvaults.network.message;

import net.minecraft.core.BlockPos;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraftforge.network.NetworkEvent;
import xyz.iwolfking.woldsvaults.blocks.containers.SuppressorContainer;
import xyz.iwolfking.woldsvaults.blocks.tiles.SuppressorTileEntity;

import java.util.function.Supplier;

public class SuppressorUpdateMessage {
    private final BlockPos pos;
    private final SuppressorTileEntity.SuppressorType type;
    private final boolean enabled;
    private final int range;
    private final SuppressorTileEntity.RedstoneMode redstoneMode;

    public SuppressorUpdateMessage(
            BlockPos pos,
            SuppressorTileEntity.SuppressorType type,
            boolean enabled,
            int range,
            SuppressorTileEntity.RedstoneMode redstoneMode
    ) {
        this.pos = pos;
        this.type = type;
        this.enabled = enabled;
        this.range = range;
        this.redstoneMode = redstoneMode == null ? SuppressorTileEntity.RedstoneMode.IGNORE : redstoneMode;
    }

    public SuppressorUpdateMessage(FriendlyByteBuf buffer) {
        this.pos = buffer.readBlockPos();
        this.type = buffer.readEnum(SuppressorTileEntity.SuppressorType.class);
        this.enabled = buffer.readBoolean();
        this.range = buffer.readInt();
        this.redstoneMode = buffer.readEnum(SuppressorTileEntity.RedstoneMode.class);
    }

    public void encode(FriendlyByteBuf buffer) {
        buffer.writeBlockPos(pos);
        buffer.writeEnum(type);
        buffer.writeBoolean(enabled);
        buffer.writeInt(range);
        buffer.writeEnum(redstoneMode);
    }

    public static SuppressorUpdateMessage decode(FriendlyByteBuf buffer) {
        BlockPos pos = buffer.readBlockPos();
        SuppressorTileEntity.SuppressorType type = buffer.readEnum(SuppressorTileEntity.SuppressorType.class);
        boolean enabled = buffer.readBoolean();
        int range = buffer.readInt();
        SuppressorTileEntity.RedstoneMode redstoneMode = buffer.readEnum(SuppressorTileEntity.RedstoneMode.class);
        return new SuppressorUpdateMessage(pos, type, enabled, range, redstoneMode);
    }

    public boolean handle(Supplier<NetworkEvent.Context> supplier) {
        NetworkEvent.Context context = supplier.get();
        context.enqueueWork(() -> {
            ServerPlayer player = context.getSender();
            if (player != null && player.level != null) {
                BlockEntity blockEntity = player.level.getBlockEntity(pos);
                if (blockEntity instanceof SuppressorTileEntity suppressor) {
                    boolean changed = false;
                    SuppressorTileEntity.Config config = suppressor.getConfig(type);
                    if (config != null) {
                        config.setEnabled(enabled);
                        config.setRange(range);
                        changed = true;
                    }
                    if (suppressor.getRedstoneMode() != redstoneMode) {
                        suppressor.setRedstoneMode(redstoneMode);
                        changed = true;
                    }
                    if (changed) {
                        suppressor.setChanged();
                        player.level.sendBlockUpdated(pos, suppressor.getBlockState(), suppressor.getBlockState(), 3);
                        if (player.containerMenu instanceof SuppressorContainer menu) {
                            menu.broadcastChanges();
                        }
                    }
                }
            }
        });
        context.setPacketHandled(true);
        return true;
    }
}