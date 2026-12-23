package xyz.iwolfking.woldsvaults.mixins.vaulthunters.custom.tool_station;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import iskallia.vault.gear.attribute.VaultGearModifier;
import iskallia.vault.gear.crafting.recipe.JewelCraftingRecipe;
import iskallia.vault.util.StringUtils;
import net.minecraft.resources.ResourceLocation;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(targets = "iskallia.vault.client.gui.screen.block.toolstation.ToolStationCraftJewelsTab$JewelRow", remap = false)
public abstract class MixinToolStationCraftJewelsTabJewelRow {

    @Shadow @Final
    private JewelCraftingRecipe recipe;

    @Shadow @Final
    private VaultGearModifier<?> affix;

    @WrapOperation(
            method = "<init>",
            at = @At(
                    value = "INVOKE",
                    target = "Lnet/minecraft/resources/ResourceLocation;getPath()Ljava/lang/String;",
                    remap = true
            )
    )
    private String wolds$replaceFallbackTitle(ResourceLocation instance, Operation<String> original) {
        String path = original.call(instance);
        if (this.affix == null && this.recipe != null && instance.equals(this.recipe.getJewelAttribute())) {
            return "+" + StringUtils.convertToTitleCase(this.recipe.getJewelAttribute().getPath());
        }
        return path;
    }
}