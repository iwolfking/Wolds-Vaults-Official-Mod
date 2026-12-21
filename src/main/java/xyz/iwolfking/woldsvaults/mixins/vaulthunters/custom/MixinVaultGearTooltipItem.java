package xyz.iwolfking.woldsvaults.mixins.vaulthunters.custom;

import iskallia.vault.client.gui.tooltip.gear.GearTooltipStyles;
import iskallia.vault.config.UniqueGearConfig;
import iskallia.vault.gear.VaultGearState;
import iskallia.vault.gear.attribute.VaultGearAttributeInstance;
import iskallia.vault.gear.attribute.VaultGearModifier;
import iskallia.vault.gear.data.VaultGearData;
import iskallia.vault.gear.item.VaultGearItem;
import iskallia.vault.gear.marks.GearMark;
import iskallia.vault.gear.marks.GearMarks;
import iskallia.vault.gear.tooltip.*;
import iskallia.vault.gear.unique.UniqueEffects;
import iskallia.vault.init.ModConfigs;
import iskallia.vault.init.ModGearAttributes;
import iskallia.vault.util.TextUtil;
import net.minecraft.ChatFormatting;
import net.minecraft.network.chat.*;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.item.ItemStack;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Overwrite;
import org.spongepowered.asm.mixin.Shadow;

import java.util.*;

@Mixin(value = VaultGearTooltipItem.class, remap = false)
public interface MixinVaultGearTooltipItem{


    @Shadow
    void addTooltipCraftingPotential(VaultGearData data, ItemStack stack, List<Component> tooltip, VaultGearState state);

    @Shadow
    void addTooltipToolCapacity(VaultGearData data, ItemStack stack, List<Component> tooltip, VaultGearState state);

    @Shadow
    void addTooltipRarity(VaultGearData data, ItemStack stack, List<Component> tooltip, VaultGearState state);

    @Shadow
    void addSlotTooltip(List<Component> tooltip, EquipmentSlot slot);

    @Shadow
    void addRepairTooltip(List<Component> tooltip, int usedRepairs, int totalRepairs);

    @Shadow
    void addTooltipDurability(List<Component> tooltip, ItemStack stack);

    @Shadow
    void addTooltipGearModel(VaultGearData data, ItemStack stack, List<Component> tooltip);

    @Shadow
    void addExtraTooltips(VaultGearData data, ItemStack stack, List<Component> tooltip, GearTooltip flag);

    @Shadow
    Component applyGearTooltipColour(Component component);

    @Shadow
    void addTooltipItemLevel(VaultGearData data, ItemStack stack, List<Component> tooltip, VaultGearState state, GearTooltipViewer viewer);

    @Shadow
    void addTooltipPatreonGearStats(ItemStack stack, List<Component> tooltip);

    @Shadow
    void addTooltipEtching(ItemStack stack, List<Component> tooltip, VaultGearData data, GearTooltipViewer viewer);


    @Shadow
    void addTooltipLevelAndSlot(VaultGearData data, List<Component> tooltip, GearTooltipViewer viewer, EquipmentSlot slot);

    @Shadow
    void addTooltipRepairsAndDurability(List<Component> tooltip, ItemStack stack, int usedRepairs, int totalRepairs);

    @Shadow
    void addTooltipAffixGroups(VaultGearData data, ItemStack stack, List<Component> tooltip, GearTooltip flag, GearTooltipViewer viewer, GearTooltipStyle style, boolean closingGap);

    /**
     * @author
     * @reason add divine
     */
    @Overwrite
    default void addTooltipImportantBaseAttributes(VaultGearData data, ItemStack stack, List<Component> tooltip, boolean displayDetail, GearTooltipViewer viewer, boolean showMaxDurability) {
        int txtLength = tooltip.size();
        if (showMaxDurability && !VaultGearItem.of(stack).isImmortal(stack)) {
            data.getAttributes(ModGearAttributes.DURABILITY).filter((inst) -> inst.getValue() > 0).forEach((attr) -> {
                Optional<Component> var10000 = attr.getDisplay(data, VaultGearModifier.AffixType.IMPLICIT, stack, displayDetail).map((display) -> viewer.liveClientView() ? this.applyGearTooltipColour(display) : display);
                Objects.requireNonNull(tooltip);
                var10000.ifPresent(tooltip::add);
            });
        }

        data.getAttributes(ModGearAttributes.SOULBOUND).filter(VaultGearAttributeInstance::getValue).forEach((attr) -> {
            Optional<Component> var10000 = attr.getDisplay(data, VaultGearModifier.AffixType.IMPLICIT, stack, displayDetail).map((display) -> viewer.liveClientView() ? this.applyGearTooltipColour(display) : display);
            Objects.requireNonNull(tooltip);
            var10000.ifPresent(tooltip::add);
        });
        data.getAttributes(ModGearAttributes.NON_RECYCLABLE).filter(VaultGearAttributeInstance::getValue).forEach((attr) -> {
            Optional<Component> var10000 = attr.getDisplay(data, VaultGearModifier.AffixType.IMPLICIT, stack, displayDetail).map((display) -> viewer.liveClientView() ? this.applyGearTooltipColour(display) : display);
            Objects.requireNonNull(tooltip);
            var10000.ifPresent(tooltip::add);
        });
        data.getAttributes(xyz.iwolfking.woldsvaults.init.ModGearAttributes.DIVINE).filter(VaultGearAttributeInstance::getValue).forEach(booleanVaultGearAttributeInstance -> booleanVaultGearAttributeInstance.getDisplay(data, VaultGearModifier.AffixType.IMPLICIT, stack,displayDetail).ifPresent(tooltip::add));
        if (tooltip.size() > txtLength && displayDetail) {
            tooltip.add(TextComponent.EMPTY);
        }

    }



    /**
     * @author iwolfking
     * @reason add weapon type
     */
    @Overwrite
    default List<Component> createTooltip(ItemStack stack, GearTooltip flag, GearTooltipViewer viewer) {
        if (!ModConfigs.isInitialized()) {
            return Collections.emptyList();
        }

        boolean shiftDown = viewer.shiftDown();
        VaultGearData data = VaultGearData.read(stack);
        GearTooltipStyle style = viewer.liveClientView() ? GearTooltipStyles.resolve((VaultGearTooltipItem) (Object)this, stack, data, flag, viewer) : GearTooltipStyle.CLASSIC;
        EquipmentSlot gearSlot = stack.getItem() instanceof VaultGearItem slotGear ? slotGear.getGearType(stack).getEquipmentSlot() : null;
        List<Component> tooltip = new ArrayList<>();
        VaultGearState state = data.getState();
        if (style.equipped()) {
            tooltip.add(new TextComponent("Equipped").withStyle(ChatFormatting.GRAY));
        }

        if (shiftDown && data.getState() == VaultGearState.IDENTIFIED && data.hasAttribute(ModGearAttributes.UNIQUE_ITEM_KEY)) {
            data.getFirstValue(ModGearAttributes.UNIQUE_ITEM_KEY)
                    .flatMap(ModConfigs.UNIQUE_GEAR::getEntry)
                    .map(UniqueGearConfig.Entry::getLore)
                    .filter(lore -> !lore.isEmpty())
                    .map(TextUtil::applyColorTags)
                    .ifPresent(mutableComponent -> tooltip.add(mutableComponent.withStyle(ChatFormatting.GRAY).withStyle(ChatFormatting.ITALIC)));
        }

        if (style.compactHeader() && gearSlot != null) {
            this.addTooltipLevelAndSlot(data, tooltip, viewer, gearSlot);
        } else {
            this.addTooltipItemLevel(data, stack, tooltip, state, viewer);
        }

        if (flag.displayCraftingDetail()) {
            this.addTooltipCraftingPotential(data, stack, tooltip, state);
            this.addTooltipToolCapacity(data, stack, tooltip, state);
        }

        if (flag.displayBase()) {
            data.getFirstValue(ModGearAttributes.CRAFTED_BY)
                    .ifPresent(
                            crafter -> tooltip.add(
                                    new TranslatableComponent("tooltip.the_vault.crafted_by").append(new TextComponent(crafter).setStyle(Style.EMPTY.withColor(16770048)))
                            )
                    );
        }

        if (shiftDown || state == VaultGearState.UNIDENTIFIED) {
            this.addTooltipRarity(data, stack, tooltip, state);
        }

        if (state == VaultGearState.IDENTIFIED) {
            int usedRepairs = data.getUsedRepairSlots();
            int totalRepairs = data.getRepairSlots();
            if (style.compactHeader()) {
                this.addTooltipRepairsAndDurability(tooltip, stack, usedRepairs, totalRepairs);
            } else {
                if (gearSlot != null) {
                    this.addSlotTooltip(tooltip, gearSlot);
                }

                if (VaultGearItem.of(stack).isImmortal(stack)) {
                    tooltip.add(UnbreakableText.line());
                } else {
                    this.addRepairTooltip(tooltip, usedRepairs, totalRepairs);
                    this.addTooltipDurability(tooltip, stack);
                }
            }

            if (shiftDown && flag.displayBase()) {
                this.addTooltipGearModel(data, stack, tooltip);
            }

            this.addExtraTooltips(data, stack, tooltip, flag);
            this.addTooltipImportantBaseAttributes(data, stack, tooltip, flag.displayModifierDetail(), viewer, !style.compactHeader());
            List<EffectBlockLines.EffectBlock> uniqueEffectBlocks = viewer.liveClientView() ? UniqueEffects.blocks(data, stack, viewer) : List.of();
            boolean closingGap = !data.isModifiable() && uniqueEffectBlocks.isEmpty();
            if (style.combinedAffixLines() != null) {
                tooltip.addAll(style.combinedAffixLines());
                if (closingGap) {
                    tooltip.add(style.gapLine().get());
                }
            } else {
                this.addTooltipAffixGroups(data, stack, tooltip, flag, viewer, style, closingGap);
            }

            EffectBlockLines.addBlocks(tooltip, uniqueEffectBlocks, true);
        }

        if (state == VaultGearState.IDENTIFIED) {
            DripTooltipLines.add(stack, tooltip, viewer);
            SealDealTooltipLines.add(stack, tooltip);
        }

        //Added
        data.getAttributes(xyz.iwolfking.woldsvaults.init.ModGearAttributes.WEAPON_TYPE).forEach(weaponTypeAttributeInstance -> weaponTypeAttributeInstance.getDisplay(data, VaultGearModifier.AffixType.IMPLICIT, stack, flag.displayModifierDetail()).map(tooltip::add));
        //End Added


        Set<GearMark> marks = GearMarks.of(data);
        if (marks.contains(GearMark.IMBUED)) {
            MutableComponent ct = new TextComponent("").append(new TextComponent("Imbued").setStyle(Style.EMPTY.withColor(11018748)));
            if (flag.displayModifierDetail()) {
                ct.append(new TextComponent(" (Can't be modified further in Artisan Station)").withStyle(ChatFormatting.GRAY));
            }

            tooltip.add(ct);
        }

        if (data.hasAttribute(ModGearAttributes.LEGENDARY_PENDING)) {
            tooltip.add(new TextComponent("One affix turns Legendary").setStyle(Style.EMPTY.withColor(15853364)));
        }

        if (marks.contains(GearMark.CORRUPTED)) {
            MutableComponent ct = new TextComponent("").append(new TranslatableComponent("tooltip.the_vault.corrupted").setStyle(Style.EMPTY.withColor(7864324)));
            if (flag.displayModifierDetail()) {
                ct.append(new TextComponent(" (Cannot be modified)").withStyle(ChatFormatting.GRAY));
            }

            tooltip.add(ct);
        }

        if (viewer.liveClientView()) {
            this.addTooltipPatreonGearStats(stack, tooltip);
        }

        tooltip.addAll(style.compareLines());
        if (state == VaultGearState.IDENTIFIED) {
            this.addTooltipEtching(stack, tooltip, data, viewer);
        }

        return tooltip;
    }
}
