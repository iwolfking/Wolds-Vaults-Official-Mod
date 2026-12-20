package xyz.iwolfking.woldsvaults.client.init;

import iskallia.vault.client.render.HudPosition;
import iskallia.vault.core.data.adapter.Adapters;
import iskallia.vault.core.data.adapter.basic.EnumAdapter;
import iskallia.vault.options.VaultOption;
import iskallia.vault.options.VaultOptionsRegistry;
import iskallia.vault.options.types.InventoryHudElementOptions;
import iskallia.vault.util.Alignment;
import xyz.iwolfking.woldsvaults.WoldsVaults;
import xyz.iwolfking.woldsvaults.client.invhud.LightmanWalletHudOptions;
import xyz.iwolfking.woldsvaults.config.forge.WoldsVaultsConfig;

public class ModOptions {
    public static final String WOLDS_OPTION_FILE = "woldsOptions.json";
    public static final VaultOption<InventoryHudElementOptions> GREEN_TRINKET = VaultOptionsRegistry.register(WOLDS_OPTION_FILE, WoldsVaults.id("inv_hud_trinket_green"), InventoryHudElementOptions.createDefault(HudPosition.of(Alignment.Horizontal.CENTER, Alignment.Vertical.BOTTOM, 139.0F, -42.0F)), null, InventoryHudElementOptions.ADAPTER);
    public static final VaultOption<InventoryHudElementOptions> TRINKET_POUCH = VaultOptionsRegistry.register(WOLDS_OPTION_FILE, WoldsVaults.id("inv_hud_trinket_pouch"), InventoryHudElementOptions.createDefault(HudPosition.of(Alignment.Horizontal.CENTER, Alignment.Vertical.BOTTOM, 160.0F, -42.0F)), null, InventoryHudElementOptions.ADAPTER);
    //public static final VaultOption<LightmanWalletHudOptions> LIGHTMAN_WALLET = VaultOptionsRegistry.register(WOLDS_OPTION_FILE, WoldsVaults.id("inv_hud_lightman_wallet"), LightmanWalletHudOptions.createDefault(HudPosition.of(Alignment.Horizontal.CENTER, Alignment.Vertical.BOTTOM, 271.0F, -14.0F)), null, LightmanWalletHudOptions.ADAPTER);

    //Config options
    public static final VaultOption<Boolean> HIDE_MINIMAP_IN_VAULTS = VaultOptionsRegistry.register(WOLDS_OPTION_FILE, WoldsVaults.id("hide_minimap_in_vaults"), true, Adapters.BOOLEAN);
    public static final VaultOption<Boolean> HIDE_JADE_IN_VAULTS = VaultOptionsRegistry.register(WOLDS_OPTION_FILE, WoldsVaults.id("hide_jade_in_vaults"), false, Adapters.BOOLEAN);
    public static final VaultOption<Boolean> HIDE_VAULT_LOOT_INFO = VaultOptionsRegistry.register(WOLDS_OPTION_FILE, WoldsVaults.id("hide_vault_loot_info"), true, Adapters.BOOLEAN);
    public static final VaultOption<Boolean> ENABLE_VANILLA_VAULT_MAP = VaultOptionsRegistry.register(WOLDS_OPTION_FILE, WoldsVaults.id("show_vanilla_vault_map"), false, Adapters.BOOLEAN);
    public static final VaultOption<Boolean> PLAY_VAULT_MUSIC = VaultOptionsRegistry.register(WOLDS_OPTION_FILE, WoldsVaults.id("play_vault_music"), false, Adapters.BOOLEAN);
    public static final VaultOption<Boolean> SERVER_TRANSFER_RELOAD_SKIP = VaultOptionsRegistry.register(WOLDS_OPTION_FILE, WoldsVaults.id("server_transfer_skip"), true, Adapters.BOOLEAN);
    public static final VaultOption<Boolean> ENABLE_BETTER_COMBAT_ANIMATIONS = VaultOptionsRegistry.register(WOLDS_OPTION_FILE, WoldsVaults.id("enable_better_combat_animations"), true, Adapters.BOOLEAN);
    public static final VaultOption<WoldsVaultsConfig.OutputFormat> MINING_SPEEDOMETER_TOOLTIP_FORMAT = VaultOptionsRegistry.register(WOLDS_OPTION_FILE, WoldsVaults.id("mining_speedometer_format"), WoldsVaultsConfig.OutputFormat.NEXT_MINING_SPEED_BREAKPOINT, Adapters.ofEnum(WoldsVaultsConfig.OutputFormat.NEXT_MINING_SPEED_BREAKPOINT.getDeclaringClass(), EnumAdapter.Mode.NAME));

    public static void init() {
        VaultOptionsRegistry.loadOptions();
    }
}
