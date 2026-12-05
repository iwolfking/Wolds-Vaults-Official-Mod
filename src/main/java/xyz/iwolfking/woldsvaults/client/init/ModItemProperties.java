package xyz.iwolfking.woldsvaults.client.init;

import iskallia.vault.VaultMod;
import iskallia.vault.core.vault.influence.VaultGod;
import net.minecraft.client.renderer.item.ItemProperties;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.resources.ResourceLocation;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.event.lifecycle.FMLClientSetupEvent;
import xyz.iwolfking.woldsvaults.WoldsVaults;
import xyz.iwolfking.woldsvaults.init.ModItems;
import xyz.iwolfking.woldsvaults.items.GodReputationItem;
import xyz.iwolfking.woldsvaults.items.LayoutModificationItem;
import xyz.iwolfking.woldsvaults.items.ToolModifierNullifyingItem;
import xyz.iwolfking.woldsvaults.items.WeaponTypeSettingItem;
import xyz.iwolfking.woldsvaults.items.alchemy.DecoPotionItem;

import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

@Mod.EventBusSubscriber(modid = WoldsVaults.MOD_ID, bus = Mod.EventBusSubscriber.Bus.MOD, value = Dist.CLIENT)
public class ModItemProperties {

    public static final Map<ResourceLocation, Float> POUCH_ID_TO_INDEX = new HashMap<>();
    public static final Map<String, Float> LAYOUT_TYPE_TO_INDEX = Map.of(
            "circle",   0.01F,
            "infinite", 0.02F,
            "polygon",  0.03F,
            "rings",    0.04F,
            "spiral",   0.05F,
            "tunnels",  0.06F,
            "wave",     0.07F
    );
    private static final Map<VaultGod, Float> GOD_TO_INDEX = Map.of(
            VaultGod.IDONA,   0.01F,
            VaultGod.TENOS,  0.02F,
            VaultGod.VELARA, 0.03F,
            VaultGod.WENDARR,   0.04F
    );
    public static final Map<String, Float> CHISELING_MODIFIER_TO_INDEX = new HashMap<>();

    public static final Map<String, Float> WEAPON_TYPE_TO_INDEX = new LinkedHashMap<>();

    static {
        List<String> weaponTypes = List.of(
                "Anchor",
                "Axe",
                "Battlestaff",
                "Claw",
                "Claymore",
                "Cutlass",
                "Dagger",
                "Double-Axe",
                "Fist",
                "Hammer",
                "Katana",
                "Pickaxe",
                "Rapier",
                "Spear",
                "Staff",
                "Sword",
                "Trident",
                "Twin-Blade",
                "Wand",
                "Halberd",
                "None"
        );
        for (int i = 0; i < weaponTypes.size(); i++) {
            WEAPON_TYPE_TO_INDEX.put(weaponTypes.get(i), (float) Math.round((i + 1) * 1.0) / 100.0F);
        }
    }



    static {
        POUCH_ID_TO_INDEX.put(WoldsVaults.id("basic_vanilla"), 0.01F);
        POUCH_ID_TO_INDEX.put(WoldsVaults.id("basic_alt_r"),   0.02F);
        POUCH_ID_TO_INDEX.put(WoldsVaults.id("basic_alt_g"),   0.03F);
        POUCH_ID_TO_INDEX.put(WoldsVaults.id("standard"),      0.04F);
        POUCH_ID_TO_INDEX.put(WoldsVaults.id("explorer"),      0.05F);
        POUCH_ID_TO_INDEX.put(WoldsVaults.id("light"),         0.06F);
        POUCH_ID_TO_INDEX.put(WoldsVaults.id("wizard"),        0.07F);
        POUCH_ID_TO_INDEX.put(WoldsVaults.id("heavy"),         0.08F);
        POUCH_ID_TO_INDEX.put(WoldsVaults.id("slayer"),        0.09F);
        POUCH_ID_TO_INDEX.put(WoldsVaults.id("looters_dream"), 0.10F);
        POUCH_ID_TO_INDEX.put(WoldsVaults.id("warrior"),       0.11F);
        POUCH_ID_TO_INDEX.put(WoldsVaults.id("hyper"),         0.12F);
        POUCH_ID_TO_INDEX.put(WoldsVaults.id("prismatic"),     0.13F);
        List<String> types = ToolModifierNullifyingItem.CHISELING_MODIFIER_TYPES;
        for (int i = 0; i < types.size(); i++) {
            CHISELING_MODIFIER_TO_INDEX.put(VaultMod.id(types.get(i)).toString(), (i + 1) * 0.01F);
        }
    }

    @SubscribeEvent
    public static void onClientSetup(FMLClientSetupEvent event) {
        event.enqueueWork(() -> {
            ItemProperties.register(
                ModItems.TRINKET_POUCH,
                WoldsVaults.id("pouch_id"),
                (stack, level, entity, seed) -> {
                    CompoundTag tag = stack.getTag();
                    if (tag != null && tag.contains("id")) {
                        ResourceLocation pouchId = ResourceLocation.tryParse(tag.getString("id"));
                        return POUCH_ID_TO_INDEX.getOrDefault(pouchId, 0.0F);
                    }
                    return 0.0F;
                }
            );
            ItemProperties.register(
                    ModItems.LAYOUT_MANIPULATOR,
                    WoldsVaults.id("layout_type"),
                    (stack, level, entity, seed) -> {
                        CompoundTag tag = stack.getTag();
                        if (tag != null && tag.contains(LayoutModificationItem.TAG_LAYOUT)) {
                            String layout = tag.getString(LayoutModificationItem.TAG_LAYOUT);
                            return LAYOUT_TYPE_TO_INDEX.getOrDefault(layout, 0.0F);
                        }
                        return 0.0F;
                    }
            );
            ItemProperties.register(
                    ModItems.GOD_OFFERING,
                    WoldsVaults.id("god_offering"),
                    (stack, level, entity, seed) -> {
                        VaultGod god = GodReputationItem.getGod(stack);
                        if (god != null) {
                            return GOD_TO_INDEX.getOrDefault(god, 0.0F);
                        }
                        return 0.0F;
                    }
            );
            ItemProperties.register(
                    ModItems.CHISELING_FOCUS,
                    WoldsVaults.id("chiseling_modifier"),
                    (stack, level, entity, seed) -> {
                        if (!stack.isEmpty() && stack.hasTag() && stack.getTag() != null) {
                            String modifier = stack.getTag().getString("modifier");
                            return CHISELING_MODIFIER_TO_INDEX.getOrDefault(modifier, 0.0F);
                        }
                        return 0.0F;
                    }
            );
            ItemProperties.register(ModItems.DECO_POTION, WoldsVaults.id("potion_variant"),
                    (pStack, pLevel, pEntity, pSeed) ->  {
                        if (!(pStack.getItem() instanceof DecoPotionItem item)) return 0.0f;
                        return switch (item.getType()) {
                            case ONE_INGREDIENT -> 0.1F;
                            case TWO_INGREDIENT -> 0.2F;
                            case THREE_INGREDIENT -> 0.3F;
                            case BREWING -> 0.4F;
                            case UNKNOWN -> 0.0F;
                        };
                    }
            );
            ItemProperties.register(
                    ModItems.WEAPON_TYPE_SETTER,
                    WoldsVaults.id("weapon_type"),
                    (stack, level, entity, seed) -> {
                        if (stack.getItem() instanceof WeaponTypeSettingItem setter) {
                            String modifier = setter.getModifierTagString(stack);
                            return WEAPON_TYPE_TO_INDEX.getOrDefault(modifier, 0.0F);
                        }
                        return 0.0F;
                    }
            );
        });
    }
}