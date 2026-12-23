package xyz.iwolfking.woldsvaults.mixins.accessors;

import iskallia.vault.config.gear.VaultGearTierConfig;
import iskallia.vault.gear.attribute.VaultGearModifier;
import iskallia.vault.gear.data.VaultGearData;
import iskallia.vault.gear.modification.operation.SealGearModification;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.Tuple;
import net.minecraft.world.item.ItemStack;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Invoker;

import javax.annotation.Nullable;
import java.util.Optional;
import java.util.Random;

@Mixin(value = SealGearModification.class, remap = false)
public interface SealGearModificationAccessor {
    @Invoker
    static Optional<Tuple<VaultGearModifier.AffixType, VaultGearModifier<?>>> callPickRandomExplicit(ItemStack stack, VaultGearData data, Random random) {
        throw new UnsupportedOperationException();
    }

    @Invoker
    static Optional<Tuple<VaultGearModifier.AffixType, VaultGearModifier<?>>> callRollSealOutcome(ItemStack stack, VaultGearData data, VaultGearTierConfig cfg, @Nullable VaultGearModifier.AffixType requiredType, @Nullable ResourceLocation excludedOutcome, Random random) {
        throw new UnsupportedOperationException();
    }
}
