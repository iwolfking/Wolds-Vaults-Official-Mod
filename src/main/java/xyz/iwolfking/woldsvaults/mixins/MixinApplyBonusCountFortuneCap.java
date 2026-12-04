package xyz.iwolfking.woldsvaults.mixins;

import com.llamalad7.mixinextras.sugar.Local;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.item.enchantment.Enchantment;
import net.minecraft.world.item.enchantment.Enchantments;
import net.minecraft.world.level.storage.loot.LootContext;
import net.minecraft.world.level.storage.loot.functions.ApplyBonusCount;
import net.minecraft.world.level.storage.loot.parameters.LootContextParams;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyArg;
import xyz.iwolfking.woldsvaults.gods.trees.tenos.TenosDrillmaster;

@Mixin(ApplyBonusCount.class)
public abstract class MixinApplyBonusCountFortuneCap {
    @Shadow
    @Final
    Enchantment enchantment;

    /**
     * @author PoorMansPhysicist
     * @reason block drops read Fortune from the tool, so the Fortune cap of the player breaking the block applies here
     */
    @ModifyArg(method = "run", at = @At(value = "INVOKE",
            target = "Lnet/minecraft/world/level/storage/loot/functions/ApplyBonusCount$Formula;calculateNewCount(Ljava/util/Random;II)I"),
            index = 2)
    private int woldsVaults$capFortune(int level, @Local(argsOnly = true) LootContext context) {
        if (this.enchantment != Enchantments.BLOCK_FORTUNE) {
            return level;
        }
        Entity breaker = context.getParamOrNull(LootContextParams.THIS_ENTITY);
        return Math.min(level, TenosDrillmaster.fortuneCap(breaker));
    }
}
