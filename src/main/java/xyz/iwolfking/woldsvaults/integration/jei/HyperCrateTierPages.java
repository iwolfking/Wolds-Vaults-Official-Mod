package xyz.iwolfking.woldsvaults.integration.jei;

import net.minecraft.client.resources.language.I18n;
import net.minecraft.network.chat.TranslatableComponent;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraftforge.registries.ForgeRegistries;
import xyz.iwolfking.vhapi.integration.jevh.LabeledLootInfo;
import xyz.iwolfking.woldsvaults.api.core.WoldLogger;
import xyz.iwolfking.woldsvaults.config.HyperObjectiveConfig;
import xyz.iwolfking.woldsvaults.init.ModConfigs;

import java.util.ArrayList;
import java.util.List;

/**
 * The Rare, Epic and Omega Crate Tier pages: one page per tier, listing every reward its pool can add to the
 * completion crate with the chance per roll and the rolls each stack of the tier makes. Read from the loaded HYPER
 * objective table.
 */
public final class HyperCrateTierPages {
    private HyperCrateTierPages() {
    }

    public static List<LabeledLootInfo> create() {
        List<LabeledLootInfo> pages = new ArrayList<>();
        HyperObjectiveConfig config = ModConfigs.HYPER_OBJECTIVE;
        if (config == null) {
            WoldLogger.error("The HYPER objective table is not installed; JEI shows no crate tier pages.");
            return pages;
        }
        addTier(pages, "rare", config.rareRewards, config.getRareRolls());
        addTier(pages, "epic", config.epicRewards, config.getEpicRolls());
        addTier(pages, "omega", config.omegaRewards, config.getOmegaRolls());
        return pages;
    }

    private static void addTier(List<LabeledLootInfo> pages, String tier, List<HyperObjectiveConfig.InjectionEntry> pool, int rolls) {
        if (pool == null || pool.isEmpty()) {
            WoldLogger.error("The {} crate tier reward pool is empty; JEI skips its page.", tier);
            return;
        }
        double totalWeight = 0.0D;
        for (HyperObjectiveConfig.InjectionEntry entry : pool) {
            totalWeight += Math.max(0, entry.getWeight());
        }
        if (totalWeight <= 0.0D) {
            WoldLogger.error("The {} crate tier reward pool has no weight; JEI skips its page.", tier);
            return;
        }
        List<ItemStack> stacks = new ArrayList<>();
        for (HyperObjectiveConfig.InjectionEntry entry : pool) {
            if (entry.getWeight() <= 0) {
                continue;
            }
            Item item = ForgeRegistries.ITEMS.getValue(ResourceLocation.parse(entry.getItem()));
            if (item == null || item == Items.AIR) {
                WoldLogger.error("The {} crate tier pool lists {}, which is not a registered item; JEI leaves it out.", tier, entry.getItem());
                continue;
            }
            ItemStack stack = new ItemStack(item);
            if (entry.getBoosterPack() != null) {
                stack.getOrCreateTag().putString("id", entry.getBoosterPack());
            }
            if (entry.getDeckCore() != null) {
                stack.getOrCreateTag().putString("Modifier", entry.getDeckCore());
                stack.getOrCreateTag().putString("ModifierRoll", "greater");
            }
            String note = entry.isGreedCoins() ? I18n.get("jei.woldsvaults.crate_tier.greed_coins")
                    : entry.isRandomEtching() ? I18n.get("jei.woldsvaults.crate_tier.etching") : null;
            stacks.add(WoldsVaultsJeiPlugin.formatItemStack(stack, entry.getMin(), entry.getMax(), entry.getWeight(), totalWeight, null, note));
        }
        pages.addAll(LabeledLootInfo.pages(stacks,
                new TranslatableComponent("jei.woldsvaults.crate_tier." + tier),
                new TranslatableComponent("jei.woldsvaults.crate_tier.rolls", rolls)));
    }
}
