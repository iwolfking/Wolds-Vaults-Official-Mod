package xyz.iwolfking.woldsvaults.events;

import iskallia.vault.block.VaultSpawnerBlock;
import iskallia.vault.block.entity.VaultSpawnerTileEntity;
import iskallia.vault.block.SkillAltarBlock;
import iskallia.vault.config.customisation.CustomisationDiscoveryConfig;
import iskallia.vault.config.customisation.PatronAurasConfig;
import iskallia.vault.core.vault.VaultUtils;
import iskallia.vault.init.ModConfigs;
import iskallia.vault.init.ModDynamicModels;
import iskallia.vault.item.KnowledgeBrewItem;
import iskallia.vault.item.MentorsBrewItem;
import iskallia.vault.item.VaultDollItem;
import iskallia.vault.util.SideOnlyFixer;
import iskallia.vault.world.data.DiscoveredModelsData;
import iskallia.vault.world.data.DiscoveredTrailsData;
import iskallia.vault.world.data.ServerVaults;
import net.minecraft.ChatFormatting;
import net.minecraft.client.Minecraft;
import net.minecraft.network.chat.*;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.Container;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.ItemStack;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;
import net.minecraftforge.event.TickEvent;
import net.minecraftforge.event.entity.living.PotionEvent;
import net.minecraftforge.event.entity.player.EntityItemPickupEvent;
import net.minecraftforge.event.entity.player.ItemTooltipEvent;
import net.minecraftforge.event.entity.player.PlayerEvent;
import net.minecraftforge.event.world.BlockEvent;
import net.minecraftforge.eventbus.api.Event;
import net.minecraftforge.eventbus.api.EventPriority;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.registries.ForgeRegistries;
import top.theillusivec4.curios.api.event.CurioEquipEvent;
import vazkii.botania.common.item.equipment.bauble.ItemBauble;
import vazkii.botania.common.item.equipment.bauble.ItemBaubleCosmetic;
import xyz.iwolfking.vhapi.mixin.accessors.CustomisationDiscoveryConfigAccessor;
import xyz.iwolfking.woldsvaults.WoldsVaults;
import xyz.iwolfking.woldsvaults.api.util.GameruleHelper;
import xyz.iwolfking.woldsvaults.blocks.DollDismantlingBlock;
import xyz.iwolfking.woldsvaults.init.ModGameRules;
import xyz.iwolfking.woldsvaults.integration.fruit_pouch.FruitPouchHelper;
import xyz.iwolfking.woldsvaults.items.ItemScavengerPouch;
import xyz.iwolfking.woldsvaults.items.filter_necklace.FilterNecklaceItem;
import xyz.iwolfking.woldsvaults.mixins.vaulthunters.accessors.PatronAurasConfigAccessor;

import java.util.List;
import java.util.Set;

@Mod.EventBusSubscriber(
        modid = WoldsVaults.MOD_ID
)
public class PlayerEvents {

    @SubscribeEvent
    public static void onPotionApplicable(PotionEvent.PotionApplicableEvent event) {
        if (!(event.getEntityLiving() instanceof ServerPlayer player)) {
            return;
        }

        if (event.getPotionEffect().getEffect() != MobEffects.DIG_SLOWDOWN) {
            return;
        }

        if (ServerVaults.isInVault(player.getLevel())) {
            event.setResult(Event.Result.DENY);
        }
    }

    @SubscribeEvent
    public static void onCurioCanEquip(CurioEquipEvent event) {
        if ("curio".equals(event.getSlotContext().identifier())) {
            ItemStack stack = event.getStack();

            if(stack.getItem() instanceof ItemBauble && !(stack.getItem() instanceof ItemBaubleCosmetic)) {
                event.setResult(Event.Result.DENY);
            }
        }
    }

    @SubscribeEvent(
            priority = EventPriority.HIGH
    )
    public static void onFilterNecklaceUse(EntityItemPickupEvent event) {
        if (event.getPlayer() instanceof ServerPlayer player) {
            ItemEntity itemEntity = event.getItem();
            ItemStack stack = itemEntity.getItem();
            if (!stack.isEmpty()) {
                ItemStack filterNecklaceStack = FilterNecklaceItem.getNecklace(player);
                if(filterNecklaceStack.getItem() instanceof FilterNecklaceItem filterNecklaceItem) {
                    ServerLevel world = player.getLevel();
                    if (ServerVaults.get(world).isPresent()) {
                        if(filterNecklaceItem.stackMatchesFilter(stack, filterNecklaceStack)) {
                            event.setCanceled(true);
                            itemEntity.remove(Entity.RemovalReason.DISCARDED);
                            world.playSound(
                                    null,
                                    player.blockPosition(),
                                    SoundEvents.ITEM_PICKUP,
                                    SoundSource.PLAYERS,
                                    0.2F,
                                    (world.random.nextFloat() - world.random.nextFloat()) * 1.4F + 2.0F
                            );
                        }
                    }
                }

            }
        }
    }

    @SubscribeEvent
    public static void onFilterNecklaceCraft(PlayerEvent.ItemCraftedEvent event) {
        if (event.getPlayer() instanceof ServerPlayer serverPlayer) {
            ItemStack result = event.getCrafting();
            ResourceLocation resultId = ForgeRegistries.ITEMS.getKey(result.getItem());
            if (resultId != null) {
                if (resultId.toString().equals("woldsvaults:filter_necklace")) {
                    DiscoveredModelsData discoveredModelsData = DiscoveredModelsData.get(serverPlayer.getLevel());
                    discoveredModelsData.discoverAllArmorPieceAndBroadcast(serverPlayer, ModDynamicModels.Armor.DANK);

                }
            }
        }
    }

    @SubscribeEvent(priority = EventPriority.LOWEST)
    public static void onBreakSpawnerInVault(BlockEvent.BreakEvent event) {
        if(event.getState().getBlock() instanceof VaultSpawnerBlock && !isMustBreakSpawner(event) && VaultUtils.getVault(event.getPlayer().getLevel()).isPresent() && !GameruleHelper.isEnabled(ModGameRules.ALLOW_BREAKING_SPAWNERS_IN_VAULT, event.getPlayer().getLevel())) {
            event.getPlayer().displayClientMessage(new TextComponent("Breaking Spawners in Vaults is ").withStyle(ChatFormatting.WHITE).append(new TextComponent("Disabled").withStyle(ChatFormatting.RED)).append(" in this world!").withStyle(ChatFormatting.WHITE), true);
            event.setCanceled(true);
        }
    }

    /** Some spawner rooms can only be cleared by breaking the spawner. */
    private static boolean isMustBreakSpawner(BlockEvent.BreakEvent event) {
        return event.getWorld().getBlockEntity(event.getPos()) instanceof VaultSpawnerTileEntity spawner && spawner.isMustBreak();
    }

    //TODO: Refactor this into something more dynamic
    @OnlyIn(Dist.CLIENT)
    @SubscribeEvent(priority = EventPriority.LOWEST)
    public static void onItemTooltip(ItemTooltipEvent event) {
        Player player = event.getPlayer();
        if(player != null) {
            if(event.getItemStack().getItem() instanceof VaultDollItem && !GameruleHelper.isEnabled(ModGameRules.ENABLE_VAULT_DOLLS, event.getPlayer().getLevel())) {
                event.getToolTip().add(new TextComponent("Vault Dolls are disabled in this world!").withStyle(ChatFormatting.RED));
            }
            else if(event.getItemStack().getItem() instanceof KnowledgeBrewItem && !GameruleHelper.isEnabled(iskallia.vault.init.ModGameRules.ALLOW_KNOWLEDGE_BREW, event.getPlayer().getLevel())) {
                event.getToolTip().add(new TextComponent("Knowledge Brews are disabled in this world!").withStyle(ChatFormatting.RED));
            }
            else if(event.getItemStack().getItem() instanceof MentorsBrewItem && !GameruleHelper.isEnabled(iskallia.vault.init.ModGameRules.ALLOW_MENTOR_BREW, event.getPlayer().getLevel())) {
                event.getToolTip().add(new TextComponent("Mentor Brews are disabled in this world!").withStyle(ChatFormatting.RED));
            }
            else if(event.getItemStack().getItem() instanceof BlockItem blockItem && blockItem.getBlock() instanceof DollDismantlingBlock && !GameruleHelper.isEnabled(ModGameRules.ENABLE_VAULT_DOLLS, event.getPlayer().getLevel())) {
                event.getToolTip().add(new TextComponent("Vault Dolls are disabled in this world!").withStyle(ChatFormatting.RED));
            }
            else if(event.getItemStack().getItem() instanceof BlockItem blockItem && blockItem.getBlock() instanceof SkillAltarBlock && !GameruleHelper.isEnabled(ModGameRules.ENABLE_SKILL_ALTARS, event.getPlayer().getLevel())) {
                event.getToolTip().add(new TextComponent("Skill Altars are disabled in this world!").withStyle(ChatFormatting.RED));
            }
            else if(event.getItemStack().getItem().getRegistryName().getNamespace().equals("waterframes") && !GameruleHelper.isEnabled(ModGameRules.ALLOW_WATERFRAMES, event.getPlayer().getLevel())) {
                event.getToolTip().add(new TextComponent("WaterFrames have been disabled by your admin!").withStyle(ChatFormatting.RED));
            }
        }

    }

    @SubscribeEvent(priority = EventPriority.HIGHEST)
    public static void onItemPickup(EntityItemPickupEvent event) {
        Player player = event.getPlayer();
        if(player != null) {
            Inventory inventory = player.getInventory();
            ItemStack stack = event.getItem().getItem();
            if(ItemScavengerPouch.interceptPlayerInventoryItemAddition(inventory, stack)) {
                event.getItem().setItem(ItemStack.EMPTY);
                event.setCanceled(true);
                player.level.playSound(null, player.blockPosition(), SoundEvents.ITEM_PICKUP, SoundSource.PLAYERS, 0.2F, (player.level.random.nextFloat() - player.level.random.nextFloat()) * 1.4F + 2.0F);
            }

            if(FruitPouchHelper.interceptPlayerInventoryItemAddition(inventory, stack)) {
                event.getItem().setItem(ItemStack.EMPTY);
                event.setCanceled(true);
                player.level.playSound(null, player.blockPosition(), SoundEvents.ITEM_PICKUP, SoundSource.PLAYERS, 0.2F, (player.level.random.nextFloat() - player.level.random.nextFloat()) * 1.4F + 2.0F);
            }
        }
    }

    private static void sendDisabledMessage(ItemStack item) {
        MutableComponent name = (MutableComponent) item.getDisplayName();
        Style style = Style.EMPTY.withColor(TextColor.fromRgb(-203978));
        name.setStyle(style);
        Component text = name.append(new TextComponent(" cannot be crafted in this world!"));
        Minecraft.getInstance().gui.setOverlayMessage(text, false);
    }

    private static void cancelCraft(PlayerEvent.ItemCraftedEvent event, ItemStack craftedItemStack) {
            Player player = event.getPlayer();
            Container craftingMatrix = event.getInventory();
            if (event.getPlayer().level.isClientSide) {
                sendDisabledMessage(craftedItemStack);
            }

            for (int i = 0; i < craftingMatrix.getContainerSize(); i++) {
                ItemStack itemStack = craftingMatrix.getItem(i);
                if (itemStack != ItemStack.EMPTY) {
                    ItemStack itemStackToDrop = itemStack.copy();
                    itemStackToDrop.setCount(1);
                    player.drop(itemStackToDrop, false, false);
                }
            }

            int slot = SideOnlyFixer.getSlotFor(player.getInventory(), craftedItemStack);
            if (slot != -1) {
                ItemStack stackInSlot = player.getInventory().getItem(slot);
                if (stackInSlot.getCount() < craftedItemStack.getCount()) {
                    craftedItemStack.setCount(stackInSlot.getCount());
                }

                stackInSlot.shrink(craftedItemStack.getCount());
            } else {
                craftedItemStack.shrink(craftedItemStack.getCount());
            }
        }

    @SubscribeEvent
    public static void onPlayerLoggedIn(PlayerEvent.PlayerLoggedInEvent event) {
        if (event.getEntity() instanceof ServerPlayer player) {
            checkAndGrantAuras(player);
        }
    }

    @SubscribeEvent
    public static void onPlayerTick(TickEvent.PlayerTickEvent event) {
        if (event.phase == TickEvent.PlayerTickEvent.Phase.END && event.player instanceof ServerPlayer player) {
            if (player.tickCount % 20 == 0) {
                checkAndGrantAuras(player);
            }
        }
    }

    public static void checkAndGrantAuras(ServerPlayer player) {
        PatronAurasConfig aurasConfig = ModConfigs.PATRON_AURAS;
        Set<String> discoverableAuras = ((PatronAurasConfigAccessor)aurasConfig).getAuras().keySet();

        DiscoveredTrailsData data = DiscoveredTrailsData.get(player.getServer());
        for (String auraId : discoverableAuras) {
            if(!data.hasDiscoveredTrail(player.getUUID(), auraId) && ModConfigs.CUSTOMISATION_DISCOVERY.getTrailDiscovery(auraId) != null && ModConfigs.CUSTOMISATION_DISCOVERY.getTrailDiscovery(auraId).test(player)) {
                data.discoverTrailAndBroadcast(player, auraId);
            }
        }
    }
}
