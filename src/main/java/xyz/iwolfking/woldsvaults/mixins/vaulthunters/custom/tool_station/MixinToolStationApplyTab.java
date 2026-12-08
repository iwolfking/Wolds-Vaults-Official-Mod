package xyz.iwolfking.woldsvaults.mixins.vaulthunters.custom.tool_station;

import iskallia.vault.item.tool.JewelApplication;
import iskallia.vault.item.tool.ToolItem;
import iskallia.vault.item.tool.ToolType;
import net.minecraft.world.item.ItemStack;
import net.minecraftforge.registries.ForgeRegistries;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyVariable;
import org.spongepowered.asm.mixin.injection.Redirect;
import xyz.iwolfking.woldsvaults.api.lib.ExtendedToolType;
import xyz.iwolfking.woldsvaults.mixins.vaulthunters.accessors.ToolStationApplyTabAccessor;
import xyz.iwolfking.woldsvaults.mixins.vaulthunters.accessors.ToolStationScreenAccessor;

import javax.annotation.Nullable;

@Mixin(targets = "iskallia.vault.client.gui.screen.block.toolstation.ToolStationApplyTab", remap = false)
public abstract class MixinToolStationApplyTab {

    @Redirect(
        method = "drawResult",
        at = @At(
            value = "INVOKE",
            target = "Liskallia/vault/item/tool/ToolType;getId()Ljava/lang/String;"
        )
    )
    private String woldsvaults$safeToolTypeId(@Nullable ToolType type) {
        return type != null ? type.getId() : "none";
    }

    @ModifyVariable(
            method = "drawResult",
            at = @At("STORE"),
            name = "shape")
    private String woldsvaults$safeShape(String shape, JewelApplication.Plan plan, boolean hasTool) {
        if (shape != null) {
            return shape;
        }
        ItemStack shown = plan.toolAfter().isEmpty()
                ? ((ToolStationScreenAccessor) ((ToolStationApplyTabAccessor) this).woldsvaults$getScreen())
                  .woldsvaults$invokeStation()
                  .getTool()
                : plan.toolAfter();
        if (shown.isEmpty()) {
            return null;
        }
        ExtendedToolType ext = ExtendedToolType.of(shown);
        String extId = ext != null ? ext.getId() : ForgeRegistries.ITEMS.getKey(shown.getItem()).toString();
        return extId + ":" + ToolItem.getMaterial(shown);
    }
}