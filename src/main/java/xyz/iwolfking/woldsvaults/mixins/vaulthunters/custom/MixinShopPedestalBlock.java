package xyz.iwolfking.woldsvaults.mixins.vaulthunters.custom;

import iskallia.vault.block.ShopPedestalBlock;
import iskallia.vault.block.entity.ShopPedestalBlockTile;
import iskallia.vault.config.ShopPedestalConfig;
import iskallia.vault.container.oversized.OverSizedItemStack;
import iskallia.vault.core.event.CommonEvents;
import iskallia.vault.core.random.JavaRandom;
import iskallia.vault.core.vault.Vault;
import iskallia.vault.core.vault.objective.Objective;
import iskallia.vault.core.vault.objective.Objectives;
import iskallia.vault.core.vault.objective.ParadoxObjective;
import iskallia.vault.event.event.ShopPedestalPriceEvent;
import iskallia.vault.skill.base.Skill;
import iskallia.vault.skill.tree.ExpertiseTree;
import iskallia.vault.util.CoinDefinition;
import iskallia.vault.util.InventoryUtil;
import iskallia.vault.util.LootInitialization;
import iskallia.vault.world.data.PlayerExpertisesData;
import iskallia.vault.world.data.ServerVaults;
import net.minecraft.core.BlockPos;
import net.minecraft.network.chat.TranslatableComponent;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.EntityBlock;
import net.minecraft.world.level.block.GameMasterBlock;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.BooleanProperty;
import net.minecraft.world.level.block.state.properties.Property;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.items.CapabilityItemHandler;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Overwrite;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import xyz.iwolfking.woldsvaults.api.util.ShopPedestalHelper;
import xyz.iwolfking.woldsvaults.expertises.ShopRerollExpertise;
import xyz.iwolfking.woldsvaults.init.ModEffects;

import java.util.List;
import java.util.Optional;

@Mixin(value = ShopPedestalBlock.class, remap = false)
public abstract class MixinShopPedestalBlock extends Block implements EntityBlock, GameMasterBlock {
    @Unique
    private static final BooleanProperty REROLLED = BooleanProperty.create("rerolled");

    @Shadow
    @Final
    public static BooleanProperty ACTIVE;

    public MixinShopPedestalBlock(Properties pProperties) {
        super(pProperties);
    }

    @Inject(method = "<init>", at = @At("TAIL"), remap = true)
    private void overrideDefaultBlockstate(CallbackInfo ci) {
        this.registerDefaultState(this.defaultBlockState().setValue(ACTIVE, true).setValue(REROLLED, false));
    }

    @Overwrite(remap = true)
    public InteractionResult use(BlockState state, Level worldIn, BlockPos pos, Player player, InteractionHand handIn, BlockHitResult hit) {
        if (worldIn.isClientSide()) {
            return InteractionResult.SUCCESS;
        }

        BlockEntity blockEntity = worldIn.getBlockEntity(pos);
        if (blockEntity instanceof ShopPedestalBlockTile tile) {
            Optional<Vault> vaultOpt = ServerVaults.get(worldIn);
            if (vaultOpt.isPresent()) {
                Vault vault = vaultOpt.get();
                Objective.ObjList objectives = vault.get(Vault.OBJECTIVES).get(Objectives.LIST);
                for (Objective obj : objectives) {
                    if (obj instanceof ParadoxObjective paradoxObjective
                            && paradoxObjective.get(ParadoxObjective.TYPE).equals(ParadoxObjective.Type.BUILD)) {
                        return InteractionResult.FAIL;
                    }
                }
            }

            if (tile.isInitialized() && player.isShiftKeyDown()) {
                if (state.getValue(REROLLED) || player.hasEffect(ModEffects.REROLLED_TIMEOUT)) {
                    return InteractionResult.FAIL;
                }

                if (!(player instanceof ServerPlayer serverPlayer)) {
                    return InteractionResult.FAIL;
                }

                ExpertiseTree expertises = PlayerExpertisesData.get(serverPlayer.getLevel()).getExpertises(player);
                boolean hasExpertise = false;
                int rerollTimeout = 0;
                for (ShopRerollExpertise expertise : expertises.getAll(ShopRerollExpertise.class, Skill::isUnlocked)) {
                    hasExpertise = true;
                    rerollTimeout += expertise.getRerollTimeout();
                }
                if (!hasExpertise) {
                    return InteractionResult.FAIL;
                }

                Vault vault = vaultOpt.orElse(null);
                if (vault == null) {
                    return InteractionResult.FAIL;
                }

                ShopPedestalConfig.ShopOffer offer = ShopPedestalHelper.generatePedestalOffer(state, worldIn, JavaRandom.ofNanoTime());
                if (offer != null && !offer.isEmpty()) {
                    ItemStack stack = LootInitialization.initializeVaultLoot(offer.offer(), vault, pos, JavaRandom.ofNanoTime());
                    tile.setOffer(stack, OverSizedItemStack.of(offer.currency().overSizedStack()));
                }

                BlockState rerolledState = state.setValue(REROLLED, true);
                worldIn.setBlock(pos, rerolledState, 3);
                tile.setInitialized(true);
                tile.setChanged();
                worldIn.sendBlockUpdated(pos, state, rerolledState, 3);
                player.addEffect(new MobEffectInstance(ModEffects.REROLLED_TIMEOUT, rerollTimeout));

                return InteractionResult.sidedSuccess(worldIn.isClientSide);
            }

            if (tile.isInitialized() && handIn == InteractionHand.MAIN_HAND) {
                ItemStack offerStack = tile.getOfferStack();
                if (offerStack.isEmpty()) {
                    return InteractionResult.PASS;
                }

                ShopPedestalPriceEvent event = new ShopPedestalPriceEvent(player, offerStack, tile.getCurrencyStack());
                MinecraftForge.EVENT_BUS.post(event);
                ItemStack currency = event.getCost();
                boolean free = currency.isEmpty() || currency.getCount() <= 0;

                return player.getCapability(CapabilityItemHandler.ITEM_HANDLER_CAPABILITY, null).map(itemHandler -> {
                    List<InventoryUtil.ItemAccess> allItems = List.of();
                    if (!player.isCreative() && !free) {
                        allItems = InventoryUtil.findAllItems(player);
                        if (!CoinDefinition.hasEnoughCurrency(allItems, currency)) {
                            player.displayClientMessage(new TranslatableComponent("message.the_vault.shop_pedestal.fail", event.getOriginalCost().getHoverName()), true);
                            return InteractionResult.sidedSuccess(worldIn.isClientSide);
                        }
                    }

                    if (!player.isCreative()) {
                        if (!free) {
                            CoinDefinition.extractCurrency(player, allItems, currency);
                        }

                        BlockState inactiveState = state.setValue(ACTIVE, false);
                        tile.setRemoved();
                        worldIn.setBlockAndUpdate(pos, inactiveState);
                    }

                    popResource(worldIn, pos.above(), offerStack.copy());
                    CommonEvents.SHOP_PEDESTAL_PURCHASE_ITEM.invoke(worldIn, player, offerStack.copy(), currency);
                    worldIn.playSound(null, pos, SoundEvents.AMETHYST_BLOCK_STEP, SoundSource.BLOCKS, 1.0F, 1.0F);
                    player.displayClientMessage(
                            new TranslatableComponent(
                                    "message.the_vault.shop_pedestal.purchase",
                                    offerStack.getCount(),
                                    offerStack.getHoverName(),
                                    currency.getCount(),
                                    currency.isEmpty() ? event.getOriginalCost().getHoverName() : currency.getHoverName()
                            ),
                            true
                    );
                    return InteractionResult.sidedSuccess(worldIn.isClientSide);
                }).orElse(InteractionResult.PASS);
            }
        }

        if (player.getAbilities().instabuild) {
            ItemStack offerHand = player.getItemInHand(InteractionHand.MAIN_HAND);
            ItemStack currencyHand = player.getItemInHand(InteractionHand.OFF_HAND);
            if (!currencyHand.isEmpty() && !offerHand.isEmpty()) {
                worldIn.setBlockAndUpdate(pos, state.setValue(ACTIVE, true));
                BlockEntity updatedEntity = worldIn.getBlockEntity(pos);
                if (updatedEntity instanceof ShopPedestalBlockTile tile) {
                    tile.setOffer(offerHand.copy(), OverSizedItemStack.of(currencyHand.copy()));
                    tile.setChanged();
                    return InteractionResult.sidedSuccess(worldIn.isClientSide);
                }

                worldIn.setBlockAndUpdate(pos, state.setValue(ACTIVE, false));
            }
        }

        return InteractionResult.PASS;
    }

    @Inject(method = "createBlockStateDefinition", at = @At("TAIL"), remap = true)
    protected void addRerolledState(StateDefinition.Builder<Block, BlockState> pBuilder, CallbackInfo ci) {
        pBuilder.add(new Property[]{REROLLED});
    }
}