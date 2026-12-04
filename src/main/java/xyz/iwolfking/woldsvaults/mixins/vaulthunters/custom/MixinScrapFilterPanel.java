package xyz.iwolfking.woldsvaults.mixins.vaulthunters.custom;

import iskallia.vault.client.gui.screen.options.ui.OptionsCanvas;
import iskallia.vault.client.gui.screen.options.ui.OptionsInput;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Mutable;
import org.spongepowered.asm.mixin.Shadow;
import xyz.iwolfking.woldsvaults.api.lib.ScrapFilterPanelBridge;

@Mixin(targets = "iskallia.vault.client.gui.screen.block.recycler.ScrapFilterPanel", remap = false)
public abstract class MixinScrapFilterPanel implements ScrapFilterPanelBridge {

    @Shadow
    @Final
    @Mutable
    private OptionsCanvas canvas;

    @Shadow
    @Final
    @Mutable
    private OptionsInput input;

    @Shadow
    abstract void draw(float x, float y, long now);

    @Override
    public void woldsvaults$init(OptionsCanvas canvas, OptionsInput input) {
        this.canvas = canvas;
        this.input = input;
    }

    @Override
    public void woldsvaults$draw(float x, float y, long now) {
        this.draw(x, y, now);
    }
}