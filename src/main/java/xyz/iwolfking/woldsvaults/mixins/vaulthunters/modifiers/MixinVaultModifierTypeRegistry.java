package xyz.iwolfking.woldsvaults.mixins.vaulthunters.modifiers;

import iskallia.vault.VaultMod;
import iskallia.vault.core.vault.modifier.registry.VaultModifierType;
import iskallia.vault.core.vault.modifier.registry.VaultModifierTypeRegistry;
import net.minecraft.resources.ResourceLocation;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import xyz.iwolfking.woldsvaults.WoldsVaults;
import xyz.iwolfking.woldsvaults.modifiers.vault.*;
import xyz.iwolfking.woldsvaults.modifiers.vault.map.modifiers.*;

import java.util.Map;

@Mixin(value = VaultModifierTypeRegistry.class, remap = false)
public class MixinVaultModifierTypeRegistry {
    @Shadow @Final private static Map<ResourceLocation, VaultModifierType<?, ?>> MODIFIER_TYPE_REGISTRY;

    static {
        MODIFIER_TYPE_REGISTRY.put(VaultMod.id("modifier_type/infernal_mobs"), VaultModifierType.of(InfernalMobModifier.class, InfernalMobModifier.Properties.class, InfernalMobModifier::new));
        MODIFIER_TYPE_REGISTRY.put(VaultMod.id("modifier_type/mob_death_bomb"), VaultModifierType.of(MobDeathBombModifier.class, MobDeathBombModifier.Properties.class, MobDeathBombModifier::new));
        MODIFIER_TYPE_REGISTRY.put(VaultMod.id("modifier_type/chest_break_bomb"), VaultModifierType.of(ChestOpenBombModifier.class, ChestOpenBombModifier.Properties.class, ChestOpenBombModifier::new));
        MODIFIER_TYPE_REGISTRY.put(VaultMod.id("modifier_type/enchanted_event_chance"), VaultModifierType.of(EnchantedVaultModifier.class, EnchantedVaultModifier.Properties.class, EnchantedVaultModifier::new));
        MODIFIER_TYPE_REGISTRY.put(VaultMod.id("modifier_type/retro_spawn_modifier"), VaultModifierType.of(RetroSpawnVaultModifier.class, RetroSpawnVaultModifier.Properties.class, RetroSpawnVaultModifier::new));
        MODIFIER_TYPE_REGISTRY.put(VaultMod.id("modifier_type/experience_multiplier"), VaultModifierType.of(ExperienceMultiplierModifier.class, ExperienceMultiplierModifier.Properties.class, ExperienceMultiplierModifier::new));
        MODIFIER_TYPE_REGISTRY.put(VaultMod.id("modifier_type/difficulty_lock"), VaultModifierType.of(DifficultyLockModifier.class, DifficultyLockModifier.Properties.class, DifficultyLockModifier::new));
        MODIFIER_TYPE_REGISTRY.put(VaultMod.id("modifier_type/blacklist_removal"), VaultModifierType.of(RemoveBlacklistModifier.class, RemoveBlacklistModifier.Properties.class, RemoveBlacklistModifier::new));
        MODIFIER_TYPE_REGISTRY.put(VaultMod.id("modifier_type/loot_item_quantity_settable"), VaultModifierType.of(LootItemQuantityModifierSettable.class, LootItemQuantityModifierSettable.Properties.class, LootItemQuantityModifierSettable::new));
        MODIFIER_TYPE_REGISTRY.put(VaultMod.id("modifier_type/loot_item_rarity_settable"), VaultModifierType.of(LootItemRarityModifierSettable.class, LootItemRarityModifierSettable.Properties.class, LootItemRarityModifierSettable::new));
        MODIFIER_TYPE_REGISTRY.put(VaultMod.id("modifier_type/mob_attribute_settable"), VaultModifierType.of(MobAttributeModifierSettable.class, MobAttributeModifierSettable.Properties.class, MobAttributeModifierSettable::new));
        MODIFIER_TYPE_REGISTRY.put(VaultMod.id("modifier_type/player_attribute_settable"), VaultModifierType.of(PlayerAttributeModifierSettable.class, PlayerAttributeModifierSettable.Properties.class, PlayerAttributeModifierSettable::new));
        MODIFIER_TYPE_REGISTRY.put(VaultMod.id("modifier_type/grouped_settable"), VaultModifierType.of(GroupedSettableModifier.class, GroupedSettableModifier.Properties.class, GroupedSettableModifier::new));
        MODIFIER_TYPE_REGISTRY.put(VaultMod.id("modifier_type/add_inscription"), VaultModifierType.of(InscriptionCrystalModifierSettable.class, InscriptionCrystalModifierSettable.Properties.class, InscriptionCrystalModifierSettable::new));
        MODIFIER_TYPE_REGISTRY.put(VaultMod.id("modifier_type/decorator_cascade_settable"), VaultModifierType.of(CascadeDecoratorModifierSettable.class, CascadeDecoratorModifierSettable.Properties.class, CascadeDecoratorModifierSettable::new));
        MODIFIER_TYPE_REGISTRY.put(VaultMod.id("modifier_type/chance_catalyst_settable"), VaultModifierType.of(ChanceCatalystModifierSettable.class, ChanceCatalystModifierSettable.Properties.class, ChanceCatalystModifierSettable::new));
        MODIFIER_TYPE_REGISTRY.put(VaultMod.id("modifier_type/chance_chest_trap_settable"), VaultModifierType.of(TrapChanceModifierSettable.class, TrapChanceModifierSettable.Properties.class, TrapChanceModifierSettable::new));
        MODIFIER_TYPE_REGISTRY.put(VaultMod.id("modifier_type/crate_item_quantity_settable"), VaultModifierType.of(CrateItemQuantityModifierSettable.class, CrateItemQuantityModifierSettable.Properties.class, CrateItemQuantityModifierSettable::new));
        MODIFIER_TYPE_REGISTRY.put(VaultMod.id("modifier_type/spawner_mobs_settable"), VaultModifierType.of(MobSpawnModifierSettable.class, MobSpawnModifierSettable.Properties.class, MobSpawnModifierSettable::new));
        MODIFIER_TYPE_REGISTRY.put(VaultMod.id("modifier_type/vault_lootable_weight_settable"), VaultModifierType.of(VaultLootableWeightModifierSettable.class, VaultLootableWeightModifierSettable.Properties.class, VaultLootableWeightModifierSettable::new));
        MODIFIER_TYPE_REGISTRY.put(VaultMod.id("modifier_type/champion_chance_settable"), VaultModifierType.of(ChampionChanceModifierSettable.class, ChampionChanceModifierSettable.Properties.class, ChampionChanceModifierSettable::new));
        MODIFIER_TYPE_REGISTRY.put(VaultMod.id("modifier_type/decorator_add_settable"), VaultModifierType.of(DecoratorAddModifierSettable.class, DecoratorAddModifierSettable.Properties.class, DecoratorAddModifierSettable::new));
        MODIFIER_TYPE_REGISTRY.put(VaultMod.id("modifier_type/player_stat_settable"), VaultModifierType.of(PlayerAttributeModifierSettable.class, PlayerAttributeModifierSettable.Properties.class, PlayerAttributeModifierSettable::new));
        MODIFIER_TYPE_REGISTRY.put(VaultMod.id("modifier_type/entity_effect_settable"), VaultModifierType.of(MobEffectModifierSettable.class, MobEffectModifierSettable.Properties.class, MobEffectModifierSettable::new));
        MODIFIER_TYPE_REGISTRY.put(VaultMod.id("modifier_type/greedy"), VaultModifierType.of(GreedyVaultModifier.class, GreedyVaultModifier.Properties.class, GreedyVaultModifier::new));
        MODIFIER_TYPE_REGISTRY.put(VaultMod.id("modifier_type/champion_loot_chance"), VaultModifierType.of(ChampionDropsVaultModifier.class, ChampionDropsVaultModifier.Properties.class, ChampionDropsVaultModifier::new));
        MODIFIER_TYPE_REGISTRY.put(VaultMod.id("modifier_type/player_no_temporal_shard"), VaultModifierType.of(PlayerNoTemporalShardModifier.class, PlayerNoTemporalShardModifier.Properties.class, PlayerNoTemporalShardModifier::new));
        MODIFIER_TYPE_REGISTRY.put(WoldsVaults.id("modifier_type/anti_effect_immunity"), VaultModifierType.of(AntiImmunityModifier.class, AntiImmunityModifier.Properties.class, AntiImmunityModifier::new));
        MODIFIER_TYPE_REGISTRY.put(WoldsVaults.id("modifier_type/brazier_pool_modification"), VaultModifierType.of(BrazierPoolsModifier.class, BrazierPoolsModifier.Properties.class, BrazierPoolsModifier::new));
        MODIFIER_TYPE_REGISTRY.put(WoldsVaults.id("modifier_type/enchanted_elixir_tags"), VaultModifierType.of(EnchantedElixirPoolModifier.class, EnchantedElixirPoolModifier.Properties.class, EnchantedElixirPoolModifier::new));
        MODIFIER_TYPE_REGISTRY.put(WoldsVaults.id("modifier_type/enchanted_elixir_event_count"), VaultModifierType.of(EnchantedElixirEventAmountModifier.class, EnchantedElixirEventAmountModifier.Properties.class, EnchantedElixirEventAmountModifier::new));
        MODIFIER_TYPE_REGISTRY.put(WoldsVaults.id("modifier_type/overpower"), VaultModifierType.of(OverpowerModifier.class, OverpowerModifier.Properties.class, OverpowerModifier::new));
        MODIFIER_TYPE_REGISTRY.put(WoldsVaults.id("modifier_type/hyper_escalation"), VaultModifierType.of(HyperStatModifier.class, HyperStatModifier.Properties.class, HyperStatModifier::new));
        MODIFIER_TYPE_REGISTRY.put(WoldsVaults.id("modifier_type/mob_additional_magic_damage_on_hit"), VaultModifierType.of(MobAdditionalMagicDamageOnHitModifier.class, MobAdditionalMagicDamageOnHitModifier.Properties.class, MobAdditionalMagicDamageOnHitModifier::new));
        MODIFIER_TYPE_REGISTRY.put(WoldsVaults.id("modifier_type/mob_additional_void_damage_on_hit"), VaultModifierType.of(MobAdditionalVoidDamageOnHitModifier.class, MobAdditionalVoidDamageOnHitModifier.Properties.class, MobAdditionalVoidDamageOnHitModifier::new));
        MODIFIER_TYPE_REGISTRY.put(WoldsVaults.id("modifier_type/mob_mana_steal_on_hit"), VaultModifierType.of(MobManaStealOnHitModifier.class, MobManaStealOnHitModifier.Properties.class, MobManaStealOnHitModifier::new));
        MODIFIER_TYPE_REGISTRY.put(WoldsVaults.id("modifier_type/palette_injection"), VaultModifierType.of(PaletteInjectionModifier.class, PaletteInjectionModifier.Properties.class, PaletteInjectionModifier::new));
        MODIFIER_TYPE_REGISTRY.put(WoldsVaults.id("modifier_type/max_players"), VaultModifierType.of(MaxPlayersModifier.class, MaxPlayersModifier.Properties.class, MaxPlayersModifier::new));
    }
}
