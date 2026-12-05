package xyz.iwolfking.woldsvaults.mixins.vaulthunters.custom;

import com.mojang.authlib.GameProfile;
import iskallia.vault.block.entity.UnboxingStationTileEntity;
import iskallia.vault.item.BoosterPackItem;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraftforge.common.UsernameCache;
import net.minecraftforge.common.util.FakePlayer;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

import java.util.List;
import java.util.UUID;

@Mixin(value = UnboxingStationTileEntity.class, remap = false)
public abstract class MixinUnboxingStationTileEntity {

    @Shadow
    private UUID ownerId;

    @Redirect(
            method = "generateOutcomesForBoosterPack(Lnet/minecraft/world/item/ItemStack;)V",
            at = @At(
                    value = "INVOKE",
                    target = "Liskallia/vault/item/BoosterPackItem;rollOutcomes(Lnet/minecraft/world/item/ItemStack;Lnet/minecraft/world/level/Level;Lnet/minecraft/world/entity/Entity;)Ljava/util/List;"
            )
    )
    private List<ItemStack> woldsvaults$passPlayerToRollOutcomes(ItemStack stack, Level level, Entity entity) {
        if (this.ownerId != null && level instanceof ServerLevel serverLevel) {
            String lastKnownName = UsernameCache.getLastKnownUsername(this.ownerId);
            String profileName = lastKnownName != null ? lastKnownName : this.ownerId.toString();
            FakePlayer fakePlayer = new FakePlayer(serverLevel, new GameProfile(this.ownerId, profileName));
            return BoosterPackItem.rollOutcomes(stack, level, fakePlayer);
        }

        return BoosterPackItem.rollOutcomes(stack, level, entity);
    }
}