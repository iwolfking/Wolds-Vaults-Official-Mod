package xyz.iwolfking.woldsvaults.items;

import iskallia.vault.config.VaultRecyclerConfig;
import iskallia.vault.gear.VaultGearRarity;
import iskallia.vault.item.BasicItem;
import iskallia.vault.item.gear.RecyclableItem;
import net.minecraft.ChatFormatting;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.TextComponent;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.Mth;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.level.Level;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import xyz.iwolfking.woldsvaults.extraction.parts.ExtractorPartType;
import xyz.iwolfking.woldsvaults.extraction.parts.ExtractorRecycling;
import xyz.iwolfking.woldsvaults.extraction.parts.ExtractorTooltips;
import xyz.iwolfking.woldsvaults.extraction.parts.PartData;
import xyz.iwolfking.woldsvaults.init.ModConfigs;

import java.util.List;
import java.util.Optional;
import java.util.UUID;
import xyz.iwolfking.woldsvaults.api.core.WoldLogger;
import xyz.iwolfking.woldsvaults.api.data.WoldConstants;

/** A fabricated extractor part or attachment; carries the rolled {@link PartData} it was forged from. */
public class ExtractorPartItem extends BasicItem implements RecyclableItem {
    private final ExtractorPartType partType;

    public ExtractorPartItem(ResourceLocation id, Properties properties, ExtractorPartType partType) {
        super(id, properties);
        this.partType = partType;
    }

    public ExtractorPartType getPartType() {
        return this.partType;
    }

    public static ItemStack create(ExtractorPartItem item, PartData part) {
        ItemStack stack = new ItemStack(item);
        stack.getOrCreateTag().put(PartData.TAG, part.write());
        if (part.series != null && ModConfigs.EXTRACTOR_PARTS.getSeries(part.series) != null) {
            stack.getOrCreateTag().putString(ExtractorTooltips.FRAME_TAG, part.series);
        } else {
            WoldLogger.error("Extractor part '{}' has unknown series '{}'; it gets no tooltip frame.", part.name, part.series);
        }
        return stack;
    }

    @Nullable
    public static PartData getPart(ItemStack stack) {
        CompoundTag tag = stack.getTag();
        return tag == null ? null : PartData.read(tag.getCompound(PartData.TAG));
    }

    /** The rolled part a stack carries: a fabricated part's, or the one an identified blueprint describes; else null. */
    @Nullable
    public static PartData rolledPart(ItemStack stack) {
        if (stack.getItem() instanceof ExtractorPartItem) {
            return getPart(stack);
        }
        if (stack.getItem() instanceof ExtractorBlueprintItem) {
            return ExtractorBlueprintItem.getPart(stack);
        }
        return null;
    }

    public static boolean isPart(ItemStack stack, ExtractorPartType type) {
        return stack.getItem() instanceof ExtractorPartItem item && item.partType == type && getPart(stack) != null;
    }

    @Override
    public Optional<UUID> getUuid(ItemStack stack) {
        return Optional.of(WoldConstants.EXTRACTOR_RECYCLE_UUID);
    }

    @Override
    public boolean isValidInput(ItemStack input) {
        return !input.isEmpty() && getPart(input) != null;
    }

    /** Like worn vault gear, a worn part returns its remaining durability fraction of the output. */
    @Override
    public float getResultPercentage(ItemStack input) {
        PartData part = getPart(input);
        return part == null ? 0.0F : part.durabilityFraction();
    }

    @Override
    public VaultRecyclerConfig.RecyclerOutput getOutput(ItemStack input) {
        PartData part = getPart(input);
        if (part == null) {
            WoldLogger.errorOnce("extractor_part.recycle_no_data", "Recycling an extractor part with no part data; using the scrappy gear output.");
            return ExtractorRecycling.gearOutput(VaultGearRarity.SCRAPPY);
        }
        return ExtractorRecycling.gearOutput(part.rarity);
    }

    @Override
    public @NotNull Component getName(@NotNull ItemStack stack) {
        PartData part = getPart(stack);
        if (part == null) {
            return super.getName(stack);
        }
        return new TextComponent(part.name).withStyle(PartData.style(part.rarity));
    }

    @Override
    public boolean isBarVisible(@NotNull ItemStack stack) {
        PartData part = getPart(stack);
        return part != null && part.maxDurability > 0 && part.durability < part.maxDurability;
    }

    @Override
    public int getBarWidth(@NotNull ItemStack stack) {
        PartData part = getPart(stack);
        return part == null || part.maxDurability <= 0 ? 0 : Math.round(13.0F * part.durabilityFraction());
    }

    @Override
    public int getBarColor(@NotNull ItemStack stack) {
        PartData part = getPart(stack);
        return Mth.hsvToRgb((part == null ? 1.0F : part.durabilityFraction()) / 3.0F, 1.0F, 1.0F);
    }

    @Override
    public void appendHoverText(@NotNull ItemStack stack, @Nullable Level level, @NotNull List<Component> tooltip, @NotNull TooltipFlag flag) {
        super.appendHoverText(stack, level, tooltip, flag);
        PartData part = getPart(stack);
        if (part == null) {
            tooltip.add(new TextComponent("Blank " + this.partType.getDisplayName().toLowerCase() + " (no part data).").withStyle(ChatFormatting.DARK_GRAY));
            return;
        }
        ExtractorTooltips.appendPartBody(part, tooltip, ExtractorTooltips.hasShiftDown());
    }
}
