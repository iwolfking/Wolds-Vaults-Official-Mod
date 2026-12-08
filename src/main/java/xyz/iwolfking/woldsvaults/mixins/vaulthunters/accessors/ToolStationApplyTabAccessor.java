package xyz.iwolfking.woldsvaults.mixins.vaulthunters.accessors;

import iskallia.vault.client.gui.screen.block.toolstation.ToolStationScreen;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin(targets = "iskallia.vault.client.gui.screen.block.toolstation.ToolStationApplyTab", remap = false)
public interface ToolStationApplyTabAccessor {

    @Accessor("screen")
    ToolStationScreen woldsvaults$getScreen();
}