package xyz.iwolfking.woldsvaults.mixins.vaulthunters.custom.crystal_workbench;

import com.llamalad7.mixinextras.injector.ModifyReturnValue;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import iskallia.vault.block.entity.CrystalWorkbenchWorkspace;
import iskallia.vault.container.CrystalWorkbenchContainer;
import iskallia.vault.init.ModSlotIcons;
import iskallia.vault.item.CompanionItem;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.ItemStack;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

import java.util.Map;

@Mixin(value = CrystalWorkbenchContainer.class, remap = false)
public class MixinCrystalWorkbenchContainer {

    @Shadow
    @Final
    private CrystalWorkbenchWorkspace workspace;

    @ModifyReturnValue(method = "socketPositions", at = @At("RETURN"))
    private static Map<CrystalWorkbenchWorkspace.Socket, int[]> woldsVaults$addMiscSocketPosition(
            Map<CrystalWorkbenchWorkspace.Socket, int[]> positions
    ) {
        positions.putIfAbsent(CrystalWorkbenchWorkspace.Socket.valueOf("MISC"), new int[]{8, 33});
        return positions;
    }

    @Inject(method = "socketIcon", at = @At("HEAD"), cancellable = true)
    private static void woldsVaults$miscSocketIcon(
            CrystalWorkbenchWorkspace.Socket socket,
            CallbackInfoReturnable<ResourceLocation> cir
    ) {
        if ("MISC".equals(socket.name())) {
            cir.setReturnValue(ModSlotIcons.CARD_UPGRADE_NO_ITEM);
        }
    }



    @WrapOperation(
            method = "useWhatWentOn",
            at = @At(
                    value = "INVOKE",
                    target = "Liskallia/vault/block/entity/CrystalWorkbenchWorkspace;removeItem(II)Lnet/minecraft/world/item/ItemStack;"
            ),
            remap = true
    )
    private ItemStack preserveCompanionInMiscSocket(CrystalWorkbenchWorkspace instance, int i, int j, Operation<ItemStack> original) {
        CrystalWorkbenchWorkspace.Socket miscSocket = CrystalWorkbenchWorkspace.Socket.valueOf("MISC");

        if (i == miscSocket.slot()) {
            ItemStack stackInSocket = workspace.getItem(i);
            if (!stackInSocket.isEmpty() && stackInSocket.getItem() instanceof CompanionItem) {
                CompanionItem.startCompanionCooldown(stackInSocket);
                return ItemStack.EMPTY;
            }
        }

        return original.call(instance, i, j);
    }
}