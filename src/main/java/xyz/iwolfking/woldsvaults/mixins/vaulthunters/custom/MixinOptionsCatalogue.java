package xyz.iwolfking.woldsvaults.mixins.vaulthunters.custom;

import com.llamalad7.mixinextras.sugar.Local;
import iskallia.vault.client.gui.screen.options.entry.OptionEntry;
import iskallia.vault.client.gui.screen.options.entry.OptionsCatalogue;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import xyz.iwolfking.woldsvaults.client.init.ModOptionsCatalogue;

import java.util.List;

@Mixin(value = OptionsCatalogue.class, remap = false)
public class MixinOptionsCatalogue {
    @Inject(method = "clientEntries", at = @At(value = "INVOKE", target = "Liskallia/vault/client/gui/screen/options/entry/OptionsCatalogue;addGear(Ljava/util/List;)V"))
    private static void addWoldsEntries(CallbackInfoReturnable<List<OptionEntry>> cir, @Local(name = "entries") List<OptionEntry> entries) {
        ModOptionsCatalogue.init(entries);
    }
}
