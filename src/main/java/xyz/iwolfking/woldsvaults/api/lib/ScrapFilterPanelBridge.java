package xyz.iwolfking.woldsvaults.api.lib;

import com.mojang.blaze3d.vertex.PoseStack;
import iskallia.vault.client.gui.screen.options.ui.OptionsCanvas;
import iskallia.vault.client.gui.screen.options.ui.OptionsInput;

public interface ScrapFilterPanelBridge {
    void woldsvaults$init(OptionsCanvas canvas, OptionsInput input);
    void woldsvaults$draw(float x, float y, long now);
}