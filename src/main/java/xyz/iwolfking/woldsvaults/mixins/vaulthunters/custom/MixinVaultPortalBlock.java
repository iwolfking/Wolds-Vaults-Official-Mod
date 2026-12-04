package xyz.iwolfking.woldsvaults.mixins.vaulthunters.custom;

import iskallia.vault.block.VaultPortalBlock;
import iskallia.vault.block.entity.VaultPortalTileEntity;
import iskallia.vault.core.vault.Modifiers;
import iskallia.vault.core.vault.Vault;
import iskallia.vault.core.vault.player.Listeners;
import iskallia.vault.core.vault.player.Runner;
import iskallia.vault.world.data.ServerVaults;
import net.minecraft.ChatFormatting;
import net.minecraft.core.BlockPos;
import net.minecraft.network.chat.TextComponent;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import xyz.iwolfking.woldsvaults.modifiers.vault.MaxPlayersModifier;

import java.util.Optional;
import java.util.UUID;

@Mixin(value = VaultPortalBlock.class, remap = false)
public abstract class MixinVaultPortalBlock {

    @Inject(
        method = "entityInside",
        at = @At(
            value = "INVOKE",
            target = "Ljava/util/Optional;ifPresent(Ljava/util/function/Consumer;)V"
        ),
        remap = true,
        cancellable = true
    )
    private void checkMaxPlayersOnPortalEnter(BlockState state, Level level, BlockPos pos, Entity entity, CallbackInfo ci) {
        if (entity instanceof ServerPlayer player) {
            BlockEntity te = level.getBlockEntity(pos);
            if (te instanceof VaultPortalTileEntity portal) {
                portal.getData().ifPresent(crystalData -> {
                    UUID vaultId = crystalData.getProperties().getVaultId();
                    if (vaultId != null) {
                        ServerVaults.get(vaultId).ifPresent(vault -> {
                            int maxAllowed = vault.get(Vault.MODIFIERS).getEntries().stream()
                                .map(Modifiers.Entry::getModifier)
                                .filter(Optional::isPresent)
                                .map(Optional::get)
                                .filter(MaxPlayersModifier.class::isInstance)
                                .map(mod -> ((MaxPlayersModifier) mod).getMaxPlayers())
                                .reduce(Integer::min)
                                .orElse(Integer.MAX_VALUE);

                            int currentRunners = (int) vault.get(Vault.LISTENERS).getAll().stream()
                                .filter(Runner.class::isInstance)
                                .count();

                            boolean isAlreadyInVault = vault.get(Vault.LISTENERS).get(player.getUUID()) != null;
                            if (!isAlreadyInVault && currentRunners >= maxAllowed) {
                                player.displayClientMessage(
                                    new TextComponent("This Vault is full! (Max " + maxAllowed + " player" + (maxAllowed == 1 ? "" : "s") + ")")
                                        .withStyle(ChatFormatting.RED),
                                    true
                                );
                                player.setPortalCooldown();
                                ci.cancel();
                            }
                        });
                    }
                });
            }
        }
    }
}