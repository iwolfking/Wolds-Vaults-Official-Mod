package xyz.iwolfking.woldsvaults.client.init;

import iskallia.vault.client.gui.screen.options.entry.CycleEntry;
import iskallia.vault.client.gui.screen.options.entry.OptionBindings;
import iskallia.vault.client.gui.screen.options.entry.OptionEntry;
import xyz.iwolfking.woldsvaults.config.forge.WoldsVaultsConfig;

import java.util.List;

public class ModOptionsCatalogue {
    public static void init(List<OptionEntry> entries) {
        entries.add(OptionBindings.toggle(ModOptions.HIDE_MINIMAP_IN_VAULTS, ModVaultOptionsMenuTab.WOLDS_TAB, "Display", "Hide Minimap in Vaults", "Automatically hides Xaero's Minimap while you are in a Vault."));
        entries.add(OptionBindings.toggle(ModOptions.HIDE_JADE_IN_VAULTS, ModVaultOptionsMenuTab.WOLDS_TAB, "Display", "Hide Jade in Vaults", "Automatically hides Jade/Waila while you are in a Vault."));
        entries.add(OptionBindings.toggle(ModOptions.HIDE_VAULT_LOOT_INFO, ModVaultOptionsMenuTab.WOLDS_TAB, "Display", "Hide Vault Loot Info", "Hides the vanilla vault loot info tooltip as it uselessly clutters up item tooltips"));
        entries.add(OptionBindings.toggle(ModOptions.ENABLE_VANILLA_VAULT_MAP, ModVaultOptionsMenuTab.WOLDS_TAB, "Display", "Enable Vanilla Vault Map", "Displays the vanilla Vault Map in Vaults instead of VaultMapper"));
        entries.add(OptionBindings.toggle(ModOptions.SERVER_TRANSFER_RELOAD_SKIP, ModVaultOptionsMenuTab.WOLDS_TAB, "Server", "Server Transfer Reload Skip", "Saves tons of time when transferring between supported servers by not reloading JEI, VHAPI and other pieces of data"));
        entries.add(OptionBindings.toggle(ModOptions.PLAY_VAULT_MUSIC, ModVaultOptionsMenuTab.WOLDS_TAB, "Misc", "Play Vault Music", "Plays the ambient Vault Music from Vault Hunters 2nd Edition"));
        entries.add(OptionBindings.toggle(ModOptions.ENABLE_BETTER_COMBAT_ANIMATIONS, ModVaultOptionsMenuTab.WOLDS_TAB, "Gameplay", "Enable Better Combat", "Toggles whether your weapons use the Better Combat animations or not (recommended to leave on!)"));
        entries.add(OptionBindings.cycle(ModOptions.MINING_SPEEDOMETER_TOOLTIP_FORMAT, ModVaultOptionsMenuTab.WOLDS_TAB, "Display", "Mining Speed Tooltip", "Controls how the Mining Speed Jade tooltip displays", List.of(
                CycleEntry.Choice.of(WoldsVaultsConfig.OutputFormat.NEXT_MINING_SPEED_BREAKPOINT, "Next Mining Speed Breakpoint"),
                CycleEntry.Choice.of(WoldsVaultsConfig.OutputFormat.ADDITIONAL_MINING_SPEED, "Additional Mining Speed"),
                CycleEntry.Choice.of(WoldsVaultsConfig.OutputFormat.TOTAL_MINING_SPEED_WITHBASE, "Total Mining Speed (with base)"),
                CycleEntry.Choice.of(WoldsVaultsConfig.OutputFormat.TOTAL_MINING_SPEED_WITHOUTBASE, "Total Mining Speed (without base)")
        )));


    }
}
