package xyz.iwolfking.woldsvaults.mixins.vaulthunters.custom;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.llamalad7.mixinextras.sugar.Local;
import iskallia.vault.core.card.CardDeck;
import iskallia.vault.core.card.CardEntry;
import iskallia.vault.core.card.CardPos;
import iskallia.vault.core.card.modifier.card.CardModifier;
import iskallia.vault.gear.attribute.VaultGearAttributeInstance;
import iskallia.vault.gear.attribute.ability.AbilityLevelAttribute;
import iskallia.vault.gear.attribute.talent.RandomVaultModifierAttribute;
import iskallia.vault.init.ModGearAttributes;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import xyz.iwolfking.woldsvaults.modifiers.deck.*;

import java.util.List;
import java.util.Optional;
import java.util.Set;

@Mixin(value = CardEntry.class, remap = false)
public abstract class MixinCardEntry {
    @Shadow
    private Set<String> groups;
    @Shadow
    private CardModifier<?> modifier;
//FIXME(403): cards
// this commit is also not applied, didn't check if it's applicable to the card changes - https://github.com/iwolfking/Wolds-Vaults-Official-Mod/commit/ff231422c0853cc0d5da644f446edcfe8bfbc97b

//    @WrapOperation(method = "getSnapshotShare", at = @At(value = "INVOKE", target = "Liskallia/vault/core/card/modifier/card/CardModifier;getSnapshotAttributes(I)Ljava/util/List;"))
//    private List<VaultGearAttributeInstance<?>> handleSpecialScalingModifiers(CardModifier<?> instance, int i, Operation<List<VaultGearAttributeInstance<?>>> original, @Local(argsOnly = true) CardDeck deck) {
//        if(DeckModifiersHelper.hasImplicitDeckModifierOfType(deck, TemporalTimeDeckModifier.class)) {
//            try {
//                Optional<VaultGearAttributeInstance<?>> attributeInstance = this.modifier.getSnapshotAttributes(i).stream()
//                        .filter(vaultGearAttributeInstance -> vaultGearAttributeInstance.getValue() instanceof RandomVaultModifierAttribute)
//                        .findFirst();
//
//                if (attributeInstance.isPresent()) {
//                    if (attributeInstance.get().getValue() instanceof RandomVaultModifierAttribute attribute) {
//                        return List.of(VaultGearAttributeInstance.cast(
//                                ModGearAttributes.RANDOM_VAULT_MODIFIER,
//                                new RandomVaultModifierAttribute(attribute.getModifier(), attribute.getCount(), attribute.getTime() * 3)
//                        ));
//                    }
//                }
//            } catch (java.util.NoSuchElementException ignored) {
//
//            }
//        }
//
//        List<ArcaneLevelDeckModifier> arcaneLevelDeckModifiers = DeckModifiersHelper.getDeckModifiersOfType(deck, ArcaneLevelDeckModifier.class);
//        if(!arcaneLevelDeckModifiers.isEmpty()) {
//            List<VaultGearAttributeInstance<?>> base = this.modifier.getSnapshotAttributes(i);
//            for(VaultGearAttributeInstance<?> attributeInstance : base) {
//                if(attributeInstance.getAttribute().equals(ModGearAttributes.ABILITY_LEVEL)) {
//                    VaultGearAttributeInstance<AbilityLevelAttribute> attributeVaultGearAttributeInstance = (VaultGearAttributeInstance<AbilityLevelAttribute>) attributeInstance;
//                    attributeVaultGearAttributeInstance.setValue(new AbilityLevelAttribute(attributeVaultGearAttributeInstance.getValue().getAbility(), attributeVaultGearAttributeInstance.getValue().getLevelChange() + Math.round(arcaneLevelDeckModifiers.get(0).getModifierValue())));
//                    return List.of(attributeVaultGearAttributeInstance);
//                }
//            }
//            try {
//                Optional<VaultGearAttributeInstance<?>> attributeInstance = this.modifier.getSnapshotAttributes(i).stream()
//                        .filter(vaultGearAttributeInstance -> vaultGearAttributeInstance.getValue() instanceof RandomVaultModifierAttribute)
//                        .findFirst();
//
//                if (attributeInstance.isPresent()) {
//                    if (attributeInstance.get().getValue() instanceof RandomVaultModifierAttribute attribute) {
//                        return List.of(VaultGearAttributeInstance.cast(
//                                ModGearAttributes.RANDOM_VAULT_MODIFIER,
//                                new RandomVaultModifierAttribute(attribute.getModifier(), attribute.getCount(), attribute.getTime() * 3)
//                        ));
//                    }
//                }
//            } catch (java.util.NoSuchElementException ignored) {
//
//            }
//        }
//
//        return original.call(instance, i);
//    }
//
//    @Inject(method = "getSnapshotShare", at = @At(value = "INVOKE", target = "Liskallia/vault/core/card/modifier/card/CardModifier;getSnapshotAttributes(I)Ljava/util/List;"), cancellable = true)
//    private void disableArcaneInNitwitDecks(int tier, CardPos pos, CardDeck deck, CallbackInfoReturnable<List<VaultGearAttributeInstance<?>>> cir) {
//        if(!DeckModifiersHelper.getDeckModifiersOfType(deck, NitwitDeckModifier.class).isEmpty()) {
//            if(this.groups.contains("Arcane")) {
//                cir.setReturnValue(List.of());
//            }
//        }
//
//        if(!deck.getModifiersOfType(ArcaneSlotDeckModifier.class).isEmpty()) {
//            if(this.groups.contains("Arcane")) {
//               ArcaneSlotDeckModifier modifier = deck.getModifiersOfType(ArcaneSlotDeckModifier.class).get(0);
//               if(modifier.getAffectedSlots().contains(pos)) {
//                   List<VaultGearAttributeInstance<?>> base = this.modifier.getSnapshotAttributes(tier);
//                   for(VaultGearAttributeInstance<?> attributeInstance : base) {
//                       if(attributeInstance.getAttribute().equals(ModGearAttributes.ABILITY_LEVEL)) {
//                            VaultGearAttributeInstance<AbilityLevelAttribute> attributeVaultGearAttributeInstance = (VaultGearAttributeInstance<AbilityLevelAttribute>) attributeInstance;
//                            attributeVaultGearAttributeInstance.setValue(new AbilityLevelAttribute(attributeVaultGearAttributeInstance.getValue().getAbility(), attributeVaultGearAttributeInstance.getValue().getLevelChange() + Math.round(modifier.getModifierValue())));
//                            cir.setReturnValue(List.of(attributeVaultGearAttributeInstance));
//                       }
//                   }
//               }
//            }
//        }
//    }
}
