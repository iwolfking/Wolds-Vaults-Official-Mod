package xyz.iwolfking.woldsvaults.mixins.vaulthunters.accessors;

import iskallia.vault.container.ToolStationContainer;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Invoker;

@Mixin(targets = "iskallia.vault.client.gui.screen.block.toolstation.ToolStationScreen", remap = false)
public interface ToolStationScreenAccessor {

    @Invoker("station")
    ToolStationContainer woldsvaults$invokeStation();
}