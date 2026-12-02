package xyz.iwolfking.woldsvaults.mixins.vaulthunters.custom;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.llamalad7.mixinextras.sugar.Local;
import iskallia.vault.client.gui.screen.card.DeckStatRows;
import iskallia.vault.core.card.CardDeck;
import iskallia.vault.core.card.modifier.deck.DeckModifier;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import xyz.iwolfking.woldsvaults.modifiers.deck.ImplicitDeckModifier;

import java.util.List;

@Mixin(value = DeckStatRows.class, remap = false)
public class MixinDeckStatsRows {
   @WrapOperation(method = "coreRows", at = @At(value = "INVOKE", target = "Ljava/util/List;size()I", ordinal = 1))
    private static int preventImplicitFromTakingSocketSpace(List<?> instance, Operation<Integer> original) {
       return instance.stream().filter(deckModifier -> !(deckModifier instanceof ImplicitDeckModifier)).toList().size();
   }
}