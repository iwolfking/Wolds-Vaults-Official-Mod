package xyz.iwolfking.woldsvaults.mixins.vaulthunters.custom;

import iskallia.vault.config.spawner.SurvivalSpawnerConfig;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.SpawnEggItem;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(value = SurvivalSpawnerConfig.class, remap = false)
public class MixinSurvivalSpawnerConfig {
    @Inject(method = "isWhitelisted", at = @At("HEAD"), cancellable = true)
    private void allowAllEggs(ItemStack stack, CallbackInfoReturnable<Boolean> cir){
        if (stack.getItem() instanceof SpawnEggItem) {
            cir.setReturnValue(true);
        }
    }
}
