package xyz.iwolfking.woldsvaults.integration.jei;

import iskallia.vault.core.vault.influence.VaultGod;
import net.minecraft.ChatFormatting;
import net.minecraft.client.resources.language.I18n;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.ListTag;
import net.minecraft.nbt.StringTag;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.TextComponent;
import net.minecraft.network.chat.TranslatableComponent;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraftforge.registries.ForgeRegistries;
import xyz.iwolfking.vhapi.integration.jevh.LabeledLootInfo;
import xyz.iwolfking.woldsvaults.api.core.WoldLogger;
import xyz.iwolfking.woldsvaults.gods.sacrifice.GodSacrifices;

import java.util.ArrayList;
import java.util.List;

/**
 * The Greed Cauldron sacrifice pages: one page per god and gate, listing every item that gate asks for with the
 * amount needed. Read from the sacrifice gate tables.
 */
public final class GodSacrificePages {
    private GodSacrificePages() {
    }

    public static List<LabeledLootInfo> create() {
        List<LabeledLootInfo> pages = new ArrayList<>();
        for (VaultGod god : VaultGod.values()) {
            List<GodSacrifices.Gate> gates = GodSacrifices.gates(god);
            if (gates.isEmpty()) {
                WoldLogger.error("{} has no sacrifice gates; JEI shows no Greed Cauldron pages for that god.", god.getName());
                continue;
            }
            for (GodSacrifices.Gate gate : gates) {
                List<ItemStack> stacks = new ArrayList<>();
                for (GodSacrifices.Entry entry : gate.entries()) {
                    Item item = ForgeRegistries.ITEMS.getValue(entry.item());
                    if (item == null || item == Items.AIR) {
                        WoldLogger.error("Sacrifice gate '{}' for {} asks for {}, which is not a registered item; JEI leaves it off the page.",
                                gate.label(), god.getName(), entry.item());
                        continue;
                    }
                    stacks.add(needed(new ItemStack(item), entry.count()));
                }
                Component line2 = gate.index() == 0 ? null : new TranslatableComponent("jei.woldsvaults.god_sacrifice.xp");
                pages.addAll(LabeledLootInfo.pages(stacks,
                        new TranslatableComponent("jei.woldsvaults.god_sacrifice.page", god.getName(), gate.label()), line2));
            }
        }
        return pages;
    }

    private static ItemStack needed(ItemStack stack, int count) {
        CompoundTag display = stack.getOrCreateTagElement("display");
        ListTag lore = display.getList("Lore", 8);
        TextComponent line = new TextComponent(I18n.get("jei.woldsvaults.god_sacrifice.needed", String.format("%,d", count)));
        lore.add(StringTag.valueOf(Component.Serializer.toJson(line.withStyle(ChatFormatting.YELLOW))));
        display.put("Lore", lore);
        return stack;
    }
}
