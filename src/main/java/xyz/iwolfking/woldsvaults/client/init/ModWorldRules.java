package xyz.iwolfking.woldsvaults.client.init;

import iskallia.vault.client.gui.screen.options.WorldRulesTab;
import net.minecraft.client.Minecraft;
import net.minecraft.world.level.GameRules;
import xyz.iwolfking.vhapi.api.events.vault.ClientVaultEvents;
import xyz.iwolfking.vhapi.api.events.vault.impl.client.WorldRulesEntriesEvent;
import xyz.iwolfking.woldsvaults.init.ModGameRules;
import xyz.iwolfking.woldsvaults.init.ModNetwork;
import xyz.iwolfking.woldsvaults.network.packets.ServerboundSetBooleanGamerulePacket;

public final class ModWorldRules {

    public static void init() {
        ClientVaultEvents.WORLD_RULES_ENTRIES_EVENT.register(ModWorldRules.class, data -> {
            addRuleToggle(data, "allowFlightInVaults", ModGameRules.ALLOW_FLIGHT_IN_VAULTS,
                    ModWorldRulesTab.WOLDS_TAB, "Vault", "Allow Flight in Vaults",
                    "Allow players to fly inside vaults.", false);

            addRuleToggle(data, "allowBreakingSpawnersInVault", ModGameRules.ALLOW_BREAKING_SPAWNERS_IN_VAULT,
                    ModWorldRulesTab.WOLDS_TAB, "Vault", "Break Spawners in Vaults",
                    "Allow breaking spawners inside vaults.", false);

            addRuleToggle(data, "enableVaults", ModGameRules.ENABLE_VAULTS,
                    ModWorldRulesTab.WOLDS_TAB, "Vault", "Enable Vaults",
                    "Allow entering vaults.", true);

            addRuleToggle(data, "enableVaultFailOnPlayerDeath", ModGameRules.ENABLE_VAULT_FAIL_ON_PLAYER_DEATH,
                    ModWorldRulesTab.WOLDS_TAB, "Vault", "Fail Vault on Player Death",
                    "Fail the vault run when a player dies.", false);

            addRuleToggle(data, "normalizedEnabled", ModGameRules.NORMALIZED_ENABLED,
                    ModWorldRulesTab.WOLDS_TAB, "Balance", "Difficulty Lock Modifiers",
                    "Enable difficulty lock modifiers.", true);

            addRuleToggle(data, "enableOldAffinityHandling", ModGameRules.ENABLE_OLD_AFFINITY_HANDLING,
                    ModWorldRulesTab.WOLDS_TAB, "Balance", "Legacy God Affinity",
                    "Use legacy god affinity handling.", false);

            addRuleToggle(data, "oldOverpowerMechanic", ModGameRules.OLD_OVERPOWER_MECHANIC,
                    ModWorldRulesTab.WOLDS_TAB, "Balance", "Old Overpower Mechanic",
                    "Use the older overpower mechanic.", false);

            addRuleToggle(data, "enableTeleportingChampions", ModGameRules.ENABLE_TELEPORTING_CHAMPIONS,
                    ModWorldRulesTab.WOLDS_TAB, "Balance", "Teleporting Champions",
                    "Allow champions to teleport.", false);

            addRuleToggle(data, "unlimitedAlchemyOverstacking", ModGameRules.UNLIMITED_ALCHEMY_OVERSTACKING,
                    ModWorldRulesTab.WOLDS_TAB, "Balance", "Unlimited Alchemy Overflow",
                    "Allow unlimited overflow in alchemy.", false);

            addRuleToggle(data, "enableRandomThemeInfusion", ModGameRules.ENABLE_RANDOM_THEME_INFUSION,
                    ModWorldRulesTab.WOLDS_TAB, "Gameplay", "Random Theme Infusion",
                    "Enable random theme infusion.", true);

            addRuleToggle(data, "enablePlacingVaultDolls", ModGameRules.ENABLE_PLACING_VAULT_DOLLS,
                    ModWorldRulesTab.WOLDS_TAB, "Vault Dolls", "Place Vault Dolls",
                    "Allow placing vault dolls.", false);

            addRuleToggle(data, "enableVaultDolls", ModGameRules.ENABLE_VAULT_DOLLS,
                    ModWorldRulesTab.WOLDS_TAB, "Vault Dolls", "Enable Vault Dolls",
                    "Enable vault dolls.", true);

            addRuleToggle(data, "enableSkillAltars", ModGameRules.ENABLE_SKILL_ALTARS,
                    ModWorldRulesTab.WOLDS_TAB, "Stations", "Enable Skill Altars",
                    "Enable skill altars.", false);

            addRuleToggle(data, "enableModifierWorkbench", ModGameRules.ENABLE_MODIFIER_WORKBENCH,
                    ModWorldRulesTab.WOLDS_TAB, "Stations", "Enable Modifier Workbench",
                    "Enable the modifier workbench.", false);

            addRuleToggle(data, "allowWaterframes", ModGameRules.ALLOW_WATERFRAMES,
                    ModWorldRulesTab.WOLDS_TAB, "Other", "Allow Waterframes",
                    "Allow Waterframes to be crafted.", true);

            addRuleToggle(data, "enableAllItemsInVaults", ModGameRules.ENABLE_ALL_ITEMS_IN_VAULTS,
                    ModWorldRulesTab.WOLDS_TAB, "Gameplay", "All Items in Vaults",
                    "Allow all items inside vaults.", false);
        });
    }

    private static void addRuleToggle(
            WorldRulesEntriesEvent.Data data,
            String syncKey,
            GameRules.Key<GameRules.BooleanValue> ruleKey,
            WorldRulesTab tab,
            String section,
            String label,
            String description,
            boolean defaultValue
    ) {
        data.addToggle(
                "wold_" + syncKey,
                tab,
                section,
                label,
                description,
                () -> {
                    Minecraft mc = Minecraft.getInstance();
                    return mc.player != null && mc.player.getLevel().getGameRules().getBoolean(ruleKey);
                },
                enabled -> {
                    Minecraft mc = Minecraft.getInstance();
                    if (mc.player != null) {
                        mc.player.getLevel().getGameRules().getRule(ruleKey).set(enabled, null);
                    }
                    ModNetwork.sendToServer(new ServerboundSetBooleanGamerulePacket(syncKey, enabled));
                },
                defaultValue
        );
    }
}