package xyz.iwolfking.woldsvaults.gods.charms;

import iskallia.vault.core.event.CommonEvents;
import iskallia.vault.item.gear.VaultCharmItem;
import iskallia.vault.snapshot.AttributeSnapshotHelper;
import iskallia.vault.util.calc.PlayerStat;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.item.ItemStack;
import net.minecraftforge.event.entity.living.LivingDamageEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.event.lifecycle.FMLCommonSetupEvent;
import xyz.iwolfking.woldsvaults.WoldsVaults;
import xyz.iwolfking.woldsvaults.gods.trees.idona.IdonaStackTuning;
import xyz.iwolfking.woldsvaults.init.ModGearAttributes;
import xyz.iwolfking.woldsvaults.items.gear.MythicVaultCharmItem;

import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import iskallia.vault.gear.attribute.type.VaultGearAttributeTypeMerger;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.event.entity.player.PlayerEvent;
import net.minecraftforge.event.server.ServerStoppingEvent;

/**
 * Aspect of Treasure Lite: opening a chest adds a stack worth the charm's rolled percentage of item
 * quantity and item rarity, taking or dealing damage clears them. The cap is one stack per
 * {@link #UNITS_PER_STACK} scale units on the charm, raised by additional stacking stacks and Super Stacker
 * like every stacking talent.
 */
@Mod.EventBusSubscriber(modid = WoldsVaults.MOD_ID, bus = Mod.EventBusSubscriber.Bus.MOD)
public final class AspectOfTreasureLite {
    private static final Map<UUID, Integer> STACKS = new ConcurrentHashMap<>();
    private static final int UNITS_PER_STACK = 5;

    private AspectOfTreasureLite() {
    }

    @SubscribeEvent
    public static void onCommonSetup(FMLCommonSetupEvent event) {
        event.enqueueWork(AspectOfTreasureLite::register);
    }

    private static void register() {
        MinecraftForge.EVENT_BUS.addListener(AspectOfTreasureLite::onDamageTaken);
        MinecraftForge.EVENT_BUS.addListener(AspectOfTreasureLite::onLogout);
        MinecraftForge.EVENT_BUS.addListener(AspectOfTreasureLite::onServerStopping);
        CommonEvents.PLAYER_STAT.of(PlayerStat.ITEM_QUANTITY).register(AspectOfTreasureLite.class, data -> {
            if (data.getEntity() instanceof ServerPlayer player) {
                data.setValue(data.getValue() + bonus(player));
            }
        });
        CommonEvents.PLAYER_STAT.of(PlayerStat.ITEM_RARITY).register(AspectOfTreasureLite.class, data -> {
            if (data.getEntity() instanceof ServerPlayer player) {
                data.setValue(data.getValue() + bonus(player));
            }
        });
        CommonEvents.CHEST_LOOT_GENERATION.post().register(AspectOfTreasureLite.class, event -> {
            ServerPlayer player = event.getPlayer();
            if (player != null && perStack(player) > 0.0F) {
                STACKS.merge(player.getUUID(), 1, Integer::sum);
            }
        });
    }

    private static float bonus(ServerPlayer player) {
        float perStack = perStack(player);
        if (perStack <= 0.0F) {
            return 0.0F;
        }
        int cap = stackCap(player);
        if (cap <= 0) {
            return 0.0F;
        }
        int stacks = Math.min(STACKS.getOrDefault(player.getUUID(), 0), cap);
        return perStack * stacks;
    }

    private static float perStack(ServerPlayer player) {
        return AttributeSnapshotHelper.getInstance().getSnapshot(player)
                .getAttributeValue(ModGearAttributes.ASPECT_OF_TREASURE_LITE,
                        VaultGearAttributeTypeMerger.floatSum());
    }

    private static int stackCap(ServerPlayer player) {
        ItemStack charm = VaultCharmItem.getCharm(player).orElse(ItemStack.EMPTY);
        if (!MythicVaultCharmItem.isMythic(charm)) {
            return 0;
        }
        int baseCap = MythicCharmRolls.storedUnits(charm) / UNITS_PER_STACK;
        int bonus = AttributeSnapshotHelper.getInstance().getSnapshot(player)
                .getAttributeValue(ModGearAttributes.ADDITIONAL_STACKING_STACKS, VaultGearAttributeTypeMerger.intSum());
        return IdonaStackTuning.maxStacks(player, Math.max(0, baseCap + bonus));
    }

    public static void onDamageTaken(LivingDamageEvent event) {
        if (event.getEntity() instanceof ServerPlayer player) {
            STACKS.remove(player.getUUID());
        }
        if (event.getSource().getEntity() instanceof ServerPlayer attacker) {
            STACKS.remove(attacker.getUUID());
        }
    }

    private static void onLogout(PlayerEvent.PlayerLoggedOutEvent event) {
        STACKS.remove(event.getPlayer().getUUID());
    }

    private static void onServerStopping(ServerStoppingEvent event) {
        STACKS.clear();
    }
}
