package xyz.iwolfking.woldsvaults.mixins.vaulthunters.custom.vault_forge;

import iskallia.vault.client.data.ClientForgeRecipesData;
import iskallia.vault.client.gui.screen.block.forge.VaultForgeScreen;
import iskallia.vault.client.gui.screen.canvas.CanvasBigSlot;
import iskallia.vault.client.gui.screen.canvas.CanvasContainerScreen;
import iskallia.vault.client.gui.screen.canvas.CanvasStationFrame;
import iskallia.vault.client.gui.screen.options.ui.OptionsInput;
import iskallia.vault.client.gui.screen.options.ui.OptionsWidgets;
import iskallia.vault.client.gui.tooltip.TooltipSeparator;
import iskallia.vault.container.VaultForgeContainer;
import iskallia.vault.gear.crafting.recipe.VaultForgeRecipe;
import net.minecraft.ChatFormatting;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.MutableComponent;
import net.minecraft.network.chat.TextComponent;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.item.ItemStack;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Constant;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyArg;
import org.spongepowered.asm.mixin.injection.ModifyConstant;
import org.spongepowered.asm.mixin.injection.Redirect;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import xyz.iwolfking.woldsvaults.blocks.containers.weaving.WeavingInfoBox;
import xyz.iwolfking.woldsvaults.blocks.containers.weaving.WeavingRecipeGrid;
import xyz.iwolfking.woldsvaults.client.init.ModVaultForgeTabs;
import xyz.iwolfking.woldsvaults.init.ModForgeRecipeTypes;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

@Mixin(value = VaultForgeScreen.class, remap = false)
public abstract class MixinVaultForgeScreen extends CanvasContainerScreen<VaultForgeContainer> {
    @Shadow
    @Final
    private static CanvasBigSlot.EmptyIcon EMPTY_FOCUS_ICON;

    @Shadow
    protected abstract int level();

    @Shadow
    protected abstract MutableComponent costLine(ItemStack input);

    @Shadow
    protected abstract ItemStack display(VaultForgeRecipe recipe);

    @Shadow
    @Final
    private Map<String, VaultForgeRecipe> buttonRecipes;
    @Shadow
    private VaultForgeContainer.Tab tab;
    @Shadow
    @Final
    private OptionsWidgets widgets;
    @Unique
    private static final int WOLDSVAULTS$DELTA_Y = 24;

    @Unique
    private static final int WOLDSVAULTS$BASE_HEIGHT = 240;

    @Unique
    private static final int WOLDSVAULTS$NEW_HEIGHT = WOLDSVAULTS$BASE_HEIGHT + WOLDSVAULTS$DELTA_Y;

    protected MixinVaultForgeScreen(VaultForgeContainer container, Inventory inventory, Component title) {
        super(container, inventory, title, 176, WOLDSVAULTS$NEW_HEIGHT);
    }

    @ModifyConstant(method = "<init>", constant = @Constant(intValue = 240))
    private static int woldsVaults$initHeight(int constant) {
        return WOLDSVAULTS$NEW_HEIGHT;
    }

    @Inject(method = "<init>", at = @At("TAIL"))
    private void instantiateNewTabData(VaultForgeContainer container, Inventory inventory, Component title, CallbackInfo ci) {
        weavingHost = new WeavingRecipeGrid.Host() {
            @Override
            public boolean canCraft(VaultForgeRecipe recipe) {
                return true;
            }

            @Override
            public void select(VaultForgeRecipe recipe, boolean canCraft, String widgetId, float x, float y) {
                if (canCraft) {
                    craft(recipe, widgetId, x, y);
                } else {
                    refuse(recipe, widgetId, x, y);
                }
            }

            @Override
            public OptionsInput.Hit tooltip(OptionsInput.Hit hit, VaultForgeRecipe recipe, boolean canCraft) {
                buttonRecipes.put(hit.id(), recipe);
                return hit.tooltipLeftOfCursor(hit.tooltipMinScreenY()).tooltip(() -> woldsVaults$weavingTooltip(recipe, canCraft));
            }
        };
      weavingRecipeGrid = new WeavingRecipeGrid(canvas, input, widgets);
    }

    @Redirect(
            method = "fitHeight",
            at = @At(value = "INVOKE", target = "Liskallia/vault/client/gui/screen/canvas/CanvasStationFrame;fitHeight(I)I")
    )
    private int woldsVaults$fitHeight(int height) {
        return CanvasStationFrame.fitHeight(WOLDSVAULTS$NEW_HEIGHT);
    }

    @Inject(method = "drawWindow", at = @At("HEAD"))
    private void woldsVaults$ensureCenteredTopPos(long now, CallbackInfo ci) {
        this.topPos = CanvasStationFrame.windowTop(this.height, WOLDSVAULTS$NEW_HEIGHT);
    }

    @ModifyConstant(method = "drawWindow", constant = @Constant(floatValue = 240.0F))
    private float woldsVaults$drawWindowHeight(float constant) {
        return (float) WOLDSVAULTS$NEW_HEIGHT;
    }

    @ModifyConstant(method = "drawPanel", constant = @Constant(floatValue = 240.0F))
    private float woldsVaults$drawPanelHeight(float constant) {
        return (float) WOLDSVAULTS$NEW_HEIGHT;
    }

    @ModifyConstant(method = "drawTrinketsTabBadge", constant = @Constant(floatValue = 240.0F))
    private float woldsVaults$trinketBadgeHeight(float constant) {
        return (float) WOLDSVAULTS$NEW_HEIGHT;
    }

    @ModifyArg(
            method = "drawWindow",
            at = @At(
                    value = "INVOKE",
                    target = "Liskallia/vault/client/gui/screen/options/ui/OptionsCanvas;text(Ljava/lang/String;FFIZ)V"
            ),
            index = 2
    )
    private float woldsVaults$shiftInventoryLabelY(float y) {
        return y == 147.0F ? y + WOLDSVAULTS$DELTA_Y : y;
    }

    private WeavingRecipeGrid weavingRecipeGrid;
    private WeavingRecipeGrid.Host weavingHost;

    @Inject(
            method = "drawWindow",
            at = @At(
                    value = "INVOKE",
                    target = "Liskallia/vault/client/gui/screen/block/forge/VaultForgeScreen;drawPanel(J)V",
                    shift = At.Shift.BEFORE
            )
    )
    private void drawWeavingTab(long now, CallbackInfo ci) {
        if (this.tab == ModVaultForgeTabs.WEAVING) {
            List<VaultForgeRecipe> recipes = woldsVaults$weavingRecipes();
            this.weavingRecipeGrid.draw(
                    this.weavingHost,
                    8.0F,
                    66.0F,
                    160.0F,
                    78.0F,
                    recipes,
                    null
            );
        }
    }

    @Inject(method = "tabTitle", at = @At("HEAD"), cancellable = true)
    private static void woldsVaults$tabTitle(VaultForgeContainer.Tab tab, CallbackInfoReturnable<String> cir) {
        if (tab == ModVaultForgeTabs.WEAVING) {
            cir.setReturnValue("Weaving");
        }
    }

    @Inject(method = "emptyIcon", at = @At("HEAD"), cancellable = true)
    private void woldsVaults$emptyIcon(CallbackInfoReturnable<CanvasBigSlot.EmptyIcon> cir) {
        if (this.tab == ModVaultForgeTabs.WEAVING) {
            cir.setReturnValue(EMPTY_FOCUS_ICON);
        }
    }

    @Inject(method = "drawPanel", at = @At("TAIL"))
    private void woldsVaults$drawWeavingPanel(long now, CallbackInfo ci) {
        if (this.tab == ModVaultForgeTabs.WEAVING) {
            List<WeavingInfoBox.Entry> lines = new ArrayList<>();
            lines.add(WeavingInfoBox.text("Weaving Recipes", 16777215));
            lines.add(WeavingInfoBox.gap());
            lines.add(WeavingInfoBox.text("Hover or click a recipe to inspect or craft it.", 11184810));
            WeavingInfoBox.draw(this.canvas, 188.0F, 8.0F, lines);
        }
    }

    @Unique
    private List<Component> woldsVaults$weavingTooltip(VaultForgeRecipe recipe, boolean unlocked) {
        if (!unlocked) {
            return recipe.getDisabledText();
        } else {
            List<Component> lines = new ArrayList<>();
            lines.add(this.display(recipe).getHoverName());
            lines.add(new TooltipSeparator());

            for(ItemStack input : recipe.getInputs(this.level())) {
                lines.add(this.costLine(input));
            }

            lines.add((new TextComponent("Shift-click: straight into your inventory")).withStyle(ChatFormatting.DARK_GRAY));


            return lines;
        }
    }

    @Unique
    private List<VaultForgeRecipe> woldsVaults$weavingRecipes() {
        if (this.menu.getTile() == null) {
            return List.of();
        }
        return ClientForgeRecipesData.getRecipes(this.menu.getTile().getSupportedRecipeTypes())
                .stream()
                .filter(recipe -> recipe.getType() == ModForgeRecipeTypes.WEAVING)
                .toList();
    }

    @Shadow
    protected abstract void craft(VaultForgeRecipe recipe, String hitId, float fromX, float fromY);

    @Shadow
    protected abstract void refuse(VaultForgeRecipe recipe, String hitId, float x, float y);
}