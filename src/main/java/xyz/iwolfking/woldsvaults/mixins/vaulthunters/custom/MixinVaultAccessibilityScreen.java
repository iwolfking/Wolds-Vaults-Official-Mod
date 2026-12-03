package xyz.iwolfking.woldsvaults.mixins.vaulthunters.custom;

import iskallia.vault.client.gui.screen.accessibility.VaultAccessibilityScreen;
import iskallia.vault.client.gui.screen.custom.TabbedScreen;
import iskallia.vault.client.gui.screen.custom.component.UIToggle;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.TranslatableComponent;
import net.minecraftforge.fml.ModList;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import xyz.iwolfking.woldsvaults.api.data.WoldConstants;
import xyz.iwolfking.woldsvaults.init.ModOptions;

@Mixin(value = VaultAccessibilityScreen.class, remap = false)
public abstract class MixinVaultAccessibilityScreen extends TabbedScreen {
    private static final String SHADERED_EFFECTS_KEY = "options.woldsvaults.shadered_effects";

    protected MixinVaultAccessibilityScreen(Component title, Screen lastScreen, int panelWidth, int panelHeight) {
        super(title, lastScreen, panelWidth, panelHeight);
    }

    /** Adds the Shadered effects toggle to the end of the Visual tab's Rendering section when Shadered is installed. */
    @Inject(method = "buildGenericTab", at = @At("TAIL"))
    private void woldsvaults$addShaderedToggle(CallbackInfo ci) {
        if (!ModList.get().isLoaded(WoldConstants.SHADERED_MOD)) {
            return;
        }
        this.addComponent(UIToggle.builder(new TranslatableComponent(SHADERED_EFFECTS_KEY).getString())
                .value(ModOptions.SHADERED_EFFECTS::getValue, ModOptions.SHADERED_EFFECTS::setValue)
                .tooltip(new TranslatableComponent(SHADERED_EFFECTS_KEY + ".tooltip"))
                .build());
    }
}
