package xyz.iwolfking.woldsvaults.blocks.containers.weaving;

import iskallia.vault.client.gui.framework.ScreenTextures;
import iskallia.vault.client.gui.screen.options.ui.OptionsCanvas;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.network.chat.Component;

public final class WeavingInfoBox {
    private static final int BOX_WIDTH = 144;
    private static final int TEXT_WRAP_WIDTH = 136;
    private static final float MIN_BOX_HEIGHT = 70.0F;
    private static final float GAP_ADVANCE = 3.0F;
    private static final float LINE_ADVANCE = 10.0F;
    private static final int RICH_RGB = 11184810;

    private WeavingInfoBox() {
    }

    public static void draw(OptionsCanvas canvas, float x, float y, List<Entry> entries) {
        List<Runnable> draws = new ArrayList<>();
        float cursor = y + 4.0F;

        for (Entry entry : entries) {
            if (entry instanceof GapEntry) {
                cursor += GAP_ADVANCE;
            } else if (entry instanceof RichEntry rich) {
                float drawY = cursor;
                draws.add(() -> canvas.text(rich.component(), x + 4.0F, drawY, RICH_RGB, true));
                cursor += LINE_ADVANCE;
            } else if (entry instanceof TextEntry text) {
                for (String part : canvas.wrap(text.text(), TEXT_WRAP_WIDTH)) {
                    float drawY = cursor;
                    draws.add(() -> canvas.text(part, x + 4.0F, drawY, text.rgb(), true));
                    cursor += LINE_ADVANCE;
                }
            }
        }

        float height = Math.max(MIN_BOX_HEIGHT, cursor - y + 4.0F - 1.0F);
        canvas.nineSlice(ScreenTextures.INSET_BLACK_BACKGROUND, x, y, BOX_WIDTH, height);
        draws.forEach(Runnable::run);
    }

    public static Entry text(String text, int rgb) {
        return new TextEntry(text, rgb);
    }

    public static Entry rich(Component component) {
        return new RichEntry(component);
    }

    public static Entry gap() {
        return GapEntry.INSTANCE;
    }

    public sealed interface Entry permits TextEntry, RichEntry, GapEntry {
    }

    public record TextEntry(String text, int rgb) implements Entry {
    }

    public record RichEntry(Component component) implements Entry {
    }

    public enum GapEntry implements Entry {
        INSTANCE
    }
}