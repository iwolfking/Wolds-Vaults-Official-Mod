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
import xyz.iwolfking.woldsvaults.api.util.DeckModifiersHelper;
import xyz.iwolfking.woldsvaults.modifiers.deck.ArcaneLevelDeckModifier;
import xyz.iwolfking.woldsvaults.modifiers.deck.ArcaneSlotDeckModifier;
import xyz.iwolfking.woldsvaults.modifiers.deck.NitwitDeckModifier;
import xyz.iwolfking.woldsvaults.modifiers.deck.TemporalTimeDeckModifier;

import java.util.List;
import java.util.Set;

@Mixin(value = CardEntry.class, remap = false)
public abstract class MixinCardEntry {
    @Shadow
    private Set<String> groups;

    @WrapOperation(
            method = "getSnapshotShare",
            at = @At(
                    value = "INVOKE",
                    target = "Liskallia/vault/core/card/modifier/card/CardModifier;getSnapshotAttributes(I)Ljava/util/List;"
            )
    )
    private List<VaultGearAttributeInstance<?>> handleDeckCardModifiers(
            CardModifier<?> instance,
            int tier,
            Operation<List<VaultGearAttributeInstance<?>>> original,
            @Local(argsOnly = true) CardPos pos,
            @Local(argsOnly = true) CardDeck deck
    ) {
        if (!DeckModifiersHelper.getDeckModifiersOfType(deck, NitwitDeckModifier.class).isEmpty()
                && this.groups.contains("Arcane")) {
            return List.of();
        }

        List<VaultGearAttributeInstance<?>> baseAttributes = original.call(instance, tier);

        if (!deck.getModifiersOfType(ArcaneSlotDeckModifier.class).isEmpty() && this.groups.contains("Arcane")) {
            ArcaneSlotDeckModifier slotModifier = deck.getModifiersOfType(ArcaneSlotDeckModifier.class).get(0);
            if (slotModifier.getAffectedSlots().contains(pos)) {
                int bonusLevels = Math.round(slotModifier.getModifierValue());
                for (VaultGearAttributeInstance<?> attributeInstance : baseAttributes) {
                    if (attributeInstance.getAttribute().equals(ModGearAttributes.ABILITY_LEVEL)
                            && attributeInstance.getValue() instanceof AbilityLevelAttribute abilityAttr) {
                        return List.of(VaultGearAttributeInstance.cast(
                                ModGearAttributes.ABILITY_LEVEL,
                                new AbilityLevelAttribute(abilityAttr.getAbility(), abilityAttr.getLevelChange() + bonusLevels)
                        ));
                    }
                }
            }
        }

        if (DeckModifiersHelper.hasImplicitDeckModifierOfType(deck, TemporalTimeDeckModifier.class)) {
            for (VaultGearAttributeInstance<?> attributeInstance : baseAttributes) {
                if (attributeInstance.getValue() instanceof RandomVaultModifierAttribute modifierAttr) {
                    return List.of(VaultGearAttributeInstance.cast(
                            ModGearAttributes.RANDOM_VAULT_MODIFIER,
                            new RandomVaultModifierAttribute(modifierAttr.getModifier(), modifierAttr.getCount(), modifierAttr.getTime() * 3)
                    ));
                }
            }
        }

        List<ArcaneLevelDeckModifier> arcaneLevelDeckModifiers = DeckModifiersHelper.getDeckModifiersOfType(deck, ArcaneLevelDeckModifier.class);
        if (!arcaneLevelDeckModifiers.isEmpty()) {
            int bonusLevels = Math.round(arcaneLevelDeckModifiers.get(0).getModifierValue());
            for (VaultGearAttributeInstance<?> attributeInstance : baseAttributes) {
                if (attributeInstance.getAttribute().equals(ModGearAttributes.ABILITY_LEVEL)
                        && attributeInstance.getValue() instanceof AbilityLevelAttribute abilityAttr) {
                    return List.of(VaultGearAttributeInstance.cast(
                            ModGearAttributes.ABILITY_LEVEL,
                            new AbilityLevelAttribute(abilityAttr.getAbility(), abilityAttr.getLevelChange() + bonusLevels)
                    ));
                }
            }
            for (VaultGearAttributeInstance<?> attributeInstance : baseAttributes) {
                if (attributeInstance.getValue() instanceof RandomVaultModifierAttribute modifierAttr) {
                    return List.of(VaultGearAttributeInstance.cast(
                            ModGearAttributes.RANDOM_VAULT_MODIFIER,
                            new RandomVaultModifierAttribute(modifierAttr.getModifier(), modifierAttr.getCount(), modifierAttr.getTime() * 3)
                    ));
                }
            }
        }

        return baseAttributes;
    }
}
