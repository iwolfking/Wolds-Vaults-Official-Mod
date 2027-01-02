package xyz.iwolfking.woldsvaults.mixins.vaulthunters.fixes;

import iskallia.vault.client.gui.component.OpenSupportersButton;
import iskallia.vault.event.ClientEvents;
import net.minecraft.client.gui.components.events.GuiEventListener;
import net.minecraftforge.client.event.ScreenEvent;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

@Mixin(value = ClientEvents.class, remap = false)
public class MixinClientEvents {
    @Redirect(method = "onGuiInit", at = @At(value = "INVOKE", target = "Lnet/minecraftforge/client/event/ScreenEvent$InitScreenEvent;addListener(Lnet/minecraft/client/gui/components/events/GuiEventListener;)V"))
    private static void removeRewardButton(ScreenEvent.InitScreenEvent instance, GuiEventListener button){
        if (button instanceof OpenSupportersButton) {
            return;
        }
        instance.addListener(button);
    }
}
