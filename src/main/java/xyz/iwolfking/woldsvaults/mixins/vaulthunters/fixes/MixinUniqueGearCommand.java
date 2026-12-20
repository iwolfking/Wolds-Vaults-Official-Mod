package xyz.iwolfking.woldsvaults.mixins.vaulthunters.fixes;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.llamalad7.mixinextras.sugar.Local;
import com.llamalad7.mixinextras.sugar.ref.LocalRef;
import iskallia.vault.command.Command;
import iskallia.vault.command.give.GiveCommand;
import iskallia.vault.config.UniqueGearConfig;
import iskallia.vault.init.ModConfigs;
import net.minecraft.resources.ResourceLocation;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import xyz.iwolfking.vhapi.api.util.ResourceLocUtils;

import java.util.Optional;

@Mixin(value = GiveCommand.class, remap = false)
public abstract class MixinUniqueGearCommand extends Command {
    @WrapOperation(method = "giveUniqueItemByName", at = @At(value = "INVOKE", target = "Liskallia/vault/config/UniqueGearConfig;getEntry(Lnet/minecraft/resources/ResourceLocation;)Ljava/util/Optional;"))
    private Optional<UniqueGearConfig.Entry> testForWoldsUnique(UniqueGearConfig instance, ResourceLocation id, Operation<Optional<UniqueGearConfig.Entry>> original, @Local(name = "uniqueId") LocalRef<ResourceLocation> uniqueId) {
        Optional<UniqueGearConfig.Entry> vhEntry = original.call(instance, id);
        if(vhEntry.isEmpty()) {
            ResourceLocation woldsId = ResourceLocUtils.swapNamespace(id, "woldsvaults");
            Optional<UniqueGearConfig.Entry> woldsEntry = ModConfigs.UNIQUE_GEAR.getEntry(woldsId);
            if(woldsEntry.isPresent()) {
                uniqueId.set(woldsId);
                return woldsEntry;
            }
        }

        return vhEntry;
    }
}
