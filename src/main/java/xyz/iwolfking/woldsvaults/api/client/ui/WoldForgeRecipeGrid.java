package xyz.iwolfking.woldsvaults.api.client.ui;

import iskallia.vault.client.data.ClientForgeRecipesData;
import iskallia.vault.client.gui.framework.ScreenTextures;
import iskallia.vault.client.gui.screen.options.ui.IconLook;
import iskallia.vault.client.gui.screen.options.ui.OptionsCanvas;
import iskallia.vault.client.gui.screen.options.ui.OptionsInput;
import iskallia.vault.client.gui.screen.options.ui.OptionsScroll;
import iskallia.vault.client.gui.screen.options.ui.OptionsWidgets;
import iskallia.vault.gear.crafting.recipe.VaultForgeRecipe;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import javax.annotation.Nullable;
import net.minecraft.world.item.ItemStack;
import xyz.iwolfking.woldsvaults.blocks.containers.weaving.WeavingStationContainer;

public final class WoldForgeRecipeGrid {
    private static final String AREA_ID = "weaving:recipes";
    private static final String SCROLLBAR_ID = "weaving:recipes:scrollbar";
    private static final String ITEM_PREFIX = "weaving:recipe:";
    private static final int COLS = 7;
    private static final int CELL = 21;

    private final OptionsCanvas canvas;
    private final OptionsInput input;
    private final OptionsWidgets widgets;
    private final OptionsScroll scroll = new OptionsScroll();
    private final Map<VaultForgeRecipe, ItemStack> icons = new HashMap<>();

    public WoldForgeRecipeGrid(OptionsCanvas canvas, OptionsInput input, OptionsWidgets widgets) {
        this.canvas = canvas;
        this.input = input;
        this.widgets = widgets;
    }

    public void draw(
        Host host,
        float x,
        float y,
        float width,
        float height,
        List<VaultForgeRecipe> recipes,
        @Nullable VaultForgeRecipe selected
    ) {
        int rows = Math.max(1, (recipes.size() + COLS - 1) / COLS);
        float contentHeight = rows * CELL + 4.0F;
        float maxScroll = Math.max(0.0F, contentHeight - height);
        this.scroll.update(maxScroll, this.input.deltaSeconds());

        this.canvas.nineSlice(ScreenTextures.INSET_BLACK_BACKGROUND, x, y, width, height);
        this.input.hit(this.canvas, AREA_ID, x, y, width, height)
            .scrollsList(direction -> this.scroll.scrollBy(direction * CELL));

        float clipX = x + 1.0F;
        float clipY = y + 1.0F;
        float clipW = width - 10.0F;
        float clipH = height - 2.0F;

        this.canvas.pushClip(clipX, clipY, clipW, clipH);
        float top = clipY + 1.0F - Math.round(this.scroll.shown());

        for (int index = 0; index < recipes.size(); index++) {
            VaultForgeRecipe recipe = recipes.get(index);
            float cellX = clipX + 1.0F + (index % COLS) * CELL;
            float cellY = top + (index / COLS) * CELL;
            if (cellY + 20.0F < clipY || cellY > clipY + clipH) {
                continue;
            }
            this.drawRecipeButton(host, recipe, selected, cellX, cellY);
        }

        this.canvas.popClip();

        float scrollbarX = x + width - 8.0F;
        this.widgets.slimScrollbar(SCROLLBAR_ID, scrollbarX, clipY, clipH, maxScroll, this.scroll);
    }

    private void drawRecipeButton(
        Host host,
        VaultForgeRecipe recipe,
        @Nullable VaultForgeRecipe selected,
        float baseX,
        float baseY
    ) {
        String id = ITEM_PREFIX + recipe.getId();
        boolean canCraft = host.canCraft(recipe);
        boolean isSelected = selected != null && selected.getId().equals(recipe.getId());
        ItemStack icon = this.icons.computeIfAbsent(recipe, shown -> shown.getDisplayOutput(0));
        IconLook look = canCraft ? IconLook.availableIf(true) : IconLook.SILHOUETTE;

        if (isSelected) {
            this.canvas.sprite(ScreenTextures.INSET_ITEM_SLOT_BACKGROUND, Math.round(baseX + 1.0F), Math.round(baseY + 1.0F));
        }

        OptionsInput.Hit hit = this.widgets.button(id, "", baseX, baseY, 20.0F, 20.0F)
                .disabled(!canCraft)
                .icon(icon, look)
                .onClick(() -> host.select(recipe, canCraft, id, baseX + 2.0F, baseY + 2.0F))
                .onDisabledClick(() -> host.select(recipe, false, id, baseX + 10.0F, baseY - 4.0F))
                .draw();

        host.tooltip(hit, recipe, canCraft);
    }

    public static List<VaultForgeRecipe> loadRecipes(WeavingStationContainer menu) {
        if (menu.getTile() == null) {
            return List.of();
        }
        return ClientForgeRecipesData.getRecipes(menu.getTile().getSupportedRecipeTypes());
    }

    public interface Host {
        boolean canCraft(VaultForgeRecipe recipe);

        void select(VaultForgeRecipe recipe, boolean canCraft, String widgetId, float x, float y);

        OptionsInput.Hit tooltip(OptionsInput.Hit hit, VaultForgeRecipe recipe, boolean canCraft);
    }
}