package xyz.iwolfking.woldsvaults.mixins.vaulthunters.custom;

import com.llamalad7.mixinextras.sugar.Local;
import iskallia.vault.VaultMod;
import iskallia.vault.gear.attribute.type.VaultGearAttributeTypeMerger;
import iskallia.vault.gear.data.GearDataCache;
import iskallia.vault.gear.item.CuriosGearItem;
import iskallia.vault.gear.item.VaultGearItem;
import iskallia.vault.item.MagnetItem;
import java.util.List;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.tags.ItemTags;
import net.minecraft.tags.TagKey;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.ExperienceOrb;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import top.theillusivec4.curios.api.type.capability.ICurioItem;
import xyz.iwolfking.woldsvaults.api.util.MagnetPickupUtils;
import xyz.iwolfking.woldsvaults.init.ModGearAttributes;

@Mixin(value = MagnetItem.class, remap = false)
public abstract class MixinMagnetItem extends Item implements VaultGearItem, CuriosGearItem, ICurioItem {

    public MixinMagnetItem(Properties pProperties) {
        super(pProperties);
    }

    @Shadow
    public static void teleportToPlayer(Player player, List<? extends Entity> entities) {
    }


    @Inject(
            method = "lambda$onPlayerTick$4",
            at = @At(
                    value = "INVOKE",
                    target = "Liskallia/vault/item/MagnetItem;moveToPlayer(Lnet/minecraft/world/entity/player/Player;Ljava/util/List;F)V",
                    ordinal = 0
            )
    )
    private static void teleportIfEndergized(
            CallbackInfo ci,
            @Local(argsOnly = true) ServerPlayer player,
            @Local(argsOnly = true) ItemStack stack,
            @Local(name = "items") List<ItemEntity> items,
            @Local(name = "orbs") List<ExperienceOrb> orbs
    ) {
        if (GearDataCache.read(stack).get(ModGearAttributes.MAGNET_ENDERGIZED, VaultGearAttributeTypeMerger.anyTrue())) {
            teleportToPlayer(player, items);
            teleportToPlayer(player, orbs);
        }
    }

    @Unique
    private static final TagKey<Item> woldsvaults$DECOR_ITEMS = ItemTags.create(VaultMod.id("decor"));

    @SuppressWarnings("deprecation")
    @Inject(
            method = "onPlayerPickup",
            at = @At(
                    value = "INVOKE",
                    target = "Liskallia/vault/item/MagnetItem;getMagnet(Lnet/minecraft/world/entity/LivingEntity;)Ljava/util/Optional;"
            ),
            cancellable = true
    )
    private static void removeDecorDmgIfJunkManagement(Player player, ItemEntity item, CallbackInfo ci) {
        if (player instanceof ServerPlayer
                && (item.getItem().getItem().builtInRegistryHolder().is(woldsvaults$DECOR_ITEMS)
                || MagnetPickupUtils.getPreviousStack(item).getItem().builtInRegistryHolder().is(woldsvaults$DECOR_ITEMS))) {
            ci.cancel();
        }
    }
}