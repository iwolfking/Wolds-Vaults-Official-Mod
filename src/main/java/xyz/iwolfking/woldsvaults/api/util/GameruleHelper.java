package xyz.iwolfking.woldsvaults.api.util;

import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.level.GameRules;
import net.minecraft.world.level.Level;
import org.jetbrains.annotations.Nullable;
import xyz.iwolfking.woldsvaults.init.ModGameRules;
import xyz.iwolfking.woldsvaults.init.ModNetwork;
import xyz.iwolfking.woldsvaults.network.message.ClientboundSyncGamerulesMessage;

import java.util.*;

public class GameruleHelper {
    private static final Map<String, GameRules.Key<GameRules.BooleanValue>> SYNCED_BOOLEAN_RULES = new LinkedHashMap<>();

    static {
        registerSyncedRule("enableVaultDolls", ModGameRules.ENABLE_VAULT_DOLLS);
        registerSyncedRule("enablePlacingVaultDolls", ModGameRules.ENABLE_PLACING_VAULT_DOLLS);
        registerSyncedRule("vaultAllowMentoring", iskallia.vault.init.ModGameRules.ALLOW_MENTOR_BREW);
        registerSyncedRule("vaultAllowKnowledgeBrew", iskallia.vault.init.ModGameRules.ALLOW_KNOWLEDGE_BREW);
        registerSyncedRule("enableVaults", ModGameRules.ENABLE_VAULTS);
        registerSyncedRule("enableSkillAltars", ModGameRules.ENABLE_SKILL_ALTARS);
        registerSyncedRule("enableModifierWorkbench", ModGameRules.ENABLE_MODIFIER_WORKBENCH);
        registerSyncedRule("enableWaterframes", ModGameRules.ALLOW_WATERFRAMES);
        registerSyncedRule("enableAllItemsInVaults", ModGameRules.ENABLE_ALL_ITEMS_IN_VAULTS);
    }

    public static void registerSyncedRule(String syncKey, GameRules.Key<GameRules.BooleanValue> rule) {
        SYNCED_BOOLEAN_RULES.put(syncKey, rule);
    }

    public static Map<String, GameRules.Key<GameRules.BooleanValue>> getSyncedRules() {
        return Collections.unmodifiableMap(SYNCED_BOOLEAN_RULES);
    }

    public static boolean isEnabled(GameRules.Key<GameRules.BooleanValue> gamerule, Level level) {
        return level.getGameRules().getBoolean(gamerule);
    }

    public static void syncGameRules(Level level, List<ServerPlayer> players) {
        Map<String, Boolean> gameruleMap = new HashMap<>();
        for (Map.Entry<String, GameRules.Key<GameRules.BooleanValue>> entry : SYNCED_BOOLEAN_RULES.entrySet()) {
            gameruleMap.put(entry.getKey(), isEnabled(entry.getValue(), level));
        }

        if (players != null && !players.isEmpty()) {
            ClientboundSyncGamerulesMessage message = new ClientboundSyncGamerulesMessage(gameruleMap);
            players.forEach(serverPlayer -> ModNetwork.sendToClient(message, serverPlayer));
        }
    }

    public static void syncGameRules(List<ServerPlayer> players) {
        if (players != null && !players.isEmpty()) {
            syncGameRules(players.get(0).getLevel(), players);
        }
    }

    public static void syncGameRules(ServerPlayer player) {
        syncGameRules(player.getLevel(), List.of(player));
    }

    @Nullable
    public static GameRules.Key<GameRules.BooleanValue> getBooleanRule(String syncKey) {
        return SYNCED_BOOLEAN_RULES.get(syncKey);
    }
}