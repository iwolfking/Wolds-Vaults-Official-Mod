package xyz.iwolfking.woldsvaults.mixins;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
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
import xyz.iwolfking.woldsvaults.gods.trees.tenos.TenosDrillmaster;

import java.util.Random;

@Mixin(ApplyBonusCount.class)
public abstract class MixinApplyBonusCountFortuneCap {
    @Shadow
    @Final
    Enchantment enchantment;

    /**
     * @author PoorMansPhysicist
     * @reason block drops read Fortune from the tool, so the Fortune cap of the player breaking the block applies here
     */
    @WrapOperation(method = "run", at = @At(value = "INVOKE",
            target = "Lnet/minecraft/world/level/storage/loot/functions/ApplyBonusCount$Formula;calculateNewCount(Ljava/util/Random;II)I"))
    private int woldsVaults$capFortune(Object formula, Random random, int count, int level,
                                       Operation<Integer> original, @Local(argsOnly = true) LootContext context) {
        if (this.enchantment == Enchantments.BLOCK_FORTUNE) {
            Entity breaker = context.getParamOrNull(LootContextParams.THIS_ENTITY);
            level = Math.min(level, TenosDrillmaster.fortuneCap(breaker));
        }
        return original.call(formula, random, count, level);
    }
}
