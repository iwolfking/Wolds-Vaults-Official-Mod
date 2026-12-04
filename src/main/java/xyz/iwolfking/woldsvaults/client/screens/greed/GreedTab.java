package xyz.iwolfking.woldsvaults.client.screens.greed;

import net.minecraft.network.chat.Component;
import xyz.iwolfking.woldsvaults.milestones.MilestoneCategory;

import java.util.ArrayList;
import java.util.List;

/**
 * The greed sub-tabs. {@link #MAIN} is the rank summary and {@link #RANKS} the rank map; the rest are milestone
 * lists, one per {@link MilestoneCategory}.
 */
public enum GreedTab {
    MAIN(null, "tab.main"),
    RANKS(null, "tab.ranks"),
    OFFENSE(MilestoneCategory.COMBAT, "tab.offense"),
    LOOT(MilestoneCategory.LOOTING, "tab.loot"),
    VAULT(MilestoneCategory.THEME, "tab.vault"),
    MISC(MilestoneCategory.MISC, "tab.misc"),
    CHALLENGE(MilestoneCategory.CHALLENGE, "tab.challenge");

    private final MilestoneCategory category;
    private final String langSuffix;

    GreedTab(MilestoneCategory category, String langSuffix) {
        this.category = category;
        this.langSuffix = langSuffix;
    }

    public MilestoneCategory getCategory() {
        return this.category;
    }

    /** Whether this tab is a milestone list, with the search box above it. */
    public boolean isList() {
        return this.category != null;
    }

    public Component getTitle() {
        return GreedTheme.lang(this.langSuffix);
    }

    /** The tab's hover: its name, what it holds and, on milestone lists, how milestones pay. */
    public List<Component> getTooltip() {
        List<Component> lines = new ArrayList<>();
        lines.add(GreedTheme.langColored(this.langSuffix, GreedTheme.GOLD));
        lines.addAll(GreedTheme.wrap(GreedTheme.langColored(this.langSuffix + ".tooltip", GreedTheme.TEXT)));
        if (this.isList()) {
            lines.addAll(GreedTheme.wrap(GreedTheme.langColored("milestone_pay.tooltip", GreedTheme.TEXT_DIM)));
        }
        return lines;
    }
}
