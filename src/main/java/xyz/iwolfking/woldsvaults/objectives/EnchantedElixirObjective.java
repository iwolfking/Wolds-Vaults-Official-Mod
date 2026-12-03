package xyz.iwolfking.woldsvaults.objectives;

import com.mojang.blaze3d.platform.Window;
import com.mojang.blaze3d.vertex.PoseStack;
import iskallia.vault.core.Version;
import iskallia.vault.core.data.adapter.Adapters;
import iskallia.vault.core.data.adapter.vault.CompoundAdapter;
import iskallia.vault.core.data.key.FieldKey;
import iskallia.vault.core.data.key.SupplierKey;
import iskallia.vault.core.random.JavaRandom;
import iskallia.vault.core.vault.Vault;
import iskallia.vault.core.vault.objective.ElixirObjective;
import iskallia.vault.core.vault.objective.Objective;
import iskallia.vault.core.vault.objective.elixir.ElixirGoal;
import iskallia.vault.core.vault.objective.elixir.ElixirTask;
import iskallia.vault.core.vault.player.Listener;
import iskallia.vault.core.vault.player.Runner;
import iskallia.vault.core.world.storage.VirtualWorld;
import net.minecraft.ChatFormatting;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiComponent;
import net.minecraft.network.chat.TextComponent;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.player.Player;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;
import xyz.iwolfking.woldsvaults.WoldsVaults;
import xyz.iwolfking.woldsvaults.api.core.WoldLogger;
import xyz.iwolfking.woldsvaults.api.core.vault_events.VaultEvent;
import xyz.iwolfking.woldsvaults.api.core.vault_events.lib.EventTag;
import xyz.iwolfking.woldsvaults.api.util.ObjectiveDifficulty;
import xyz.iwolfking.woldsvaults.api.util.ObjectiveHelper;
import xyz.iwolfking.woldsvaults.api.util.VaultModifierUtils;
import xyz.iwolfking.woldsvaults.init.ModConfigs;
import xyz.iwolfking.woldsvaults.modifiers.vault.EnchantedElixirEventAmountModifier;
import xyz.iwolfking.woldsvaults.modifiers.vault.EnchantedElixirPoolModifier;
import xyz.iwolfking.woldsvaults.objectives.data.EnchantedEventsRegistry;
import xyz.iwolfking.woldsvaults.objectives.enchanted_elixir.ElixirBreakpointMap;
import xyz.iwolfking.woldsvaults.objectives.enchanted_elixir.ElixirCollectionMap;

import java.util.*;

public class EnchantedElixirObjective extends ElixirObjective {
    public static final FieldKey<ElixirBreakpointMap> ELIXIR_BREAKPOINTS = FieldKey.of("elixir_breakpoints", ElixirBreakpointMap.class).with(Version.v1_0, CompoundAdapter.of(ElixirBreakpointMap::new), DISK.all().or(CLIENT.all())).register(FIELDS);
    public static final FieldKey<ElixirCollectionMap> ELIXIR_COLLECTION = FieldKey.of("elixir_collection", ElixirCollectionMap.class).with(Version.v1_0, CompoundAdapter.of(ElixirCollectionMap::new), DISK.all().or(CLIENT.all())).register(FIELDS);

    protected EnchantedElixirObjective() {
        this.set(GOALS, new GoalMap());
        this.set(ELIXIR_BREAKPOINTS, new ElixirBreakpointMap());
        this.set(ELIXIR_COLLECTION, new ElixirCollectionMap());
    }

    public static final SupplierKey<Objective> E_KEY = SupplierKey.of("enchanted_elixir", Objective.class).with(Version.v1_12, EnchantedElixirObjective::new);

    public static EnchantedElixirObjective create() {
        return new EnchantedElixirObjective();
    }

    @Override
    public SupplierKey<Objective> getKey() {
        return E_KEY;
    }

    @Override
    public void initServer(VirtualWorld world, Vault vault) {
        ObjectiveHelper.handleAddingNormalizedToVault(vault, world);
        super.initServer(world, vault);
    }

    private final List<Listener> completedListeners = new ArrayList<>();

    private float cascadeIncrease = 0.0F;

    @Override
    public void tickListener(VirtualWorld world, Vault vault, Listener listener) {
        if(world == null || vault == null || listener == null) {
            return;
        }
        if (listener instanceof Runner runner) {
            if (listener.getPriority(this) < 0) {
                listener.addObjective(vault, this);
                this.generateGoal(world, vault, runner);
                if(listener.getPlayer().isPresent()) {
                    this.get(ELIXIR_COLLECTION).put(listener.getPlayer().get(), 0);
                    generateElixirBreakpointsMap(listener, true, vault);
                }
            }
        }
        ServerPlayer listenerPlayer = listener.getPlayer().orElse(null);
        if(listenerPlayer == null) {
            return;
        }
        ElixirGoal goal = this.get(GOALS).get(listener.get(Listener.ID));
        if(this.get(ELIXIR_BREAKPOINTS) != null && this.get(ELIXIR_BREAKPOINTS).get(listener.getPlayer().get()) == null) {
            generateElixirBreakpointsMap(listener, false, vault);
            Integer currentElixir = goal.get(ElixirGoal.CURRENT);
            for(int i = 0; i < this.get(ELIXIR_BREAKPOINTS).get(listenerPlayer).size() - 1; i++) {
                if(this.get(ELIXIR_BREAKPOINTS).get(listenerPlayer).get(i) >= currentElixir) {
                    if(i + 1 >= this.get(ELIXIR_BREAKPOINTS).get(listenerPlayer).size()) {
                        completedListeners.add(listener);
                    }
                    this.get(ELIXIR_COLLECTION).put(listenerPlayer, i);
                    break;
                }
            }
        }


        if(!goal.isCompleted()) {
            ServerPlayer objPlayer = listener.getPlayer().get();
            if(goal.get(ElixirGoal.CURRENT) >= this.get(ELIXIR_BREAKPOINTS).get(objPlayer).get(this.get(ELIXIR_COLLECTION).get(objPlayer))) {
                this.get(ELIXIR_COLLECTION).put(objPlayer, this.get(ELIXIR_COLLECTION).get(objPlayer) + 1);
                    triggerRandomEvent(objPlayer, vault);
            }
        }
        if(goal.isCompleted() && !completedListeners.contains(listener)) {
            completedListeners.add(listener);
            triggerOmegaRandomEvent(listener.getPlayer().get(), vault);
        }
        if (goal.isCompleted()) {
            this.get(CHILDREN).forEach(child -> child.tickListener(world, vault, listener));
        }

    }

    private void generateGoal(VirtualWorld world, Vault vault, Runner listener) {
        ElixirGoal goal = new ElixirGoal();
        this.get(GOALS).put(listener.get(Listener.ID), goal);
        JavaRandom random = JavaRandom.ofInternal(vault.get(Vault.SEED) ^ listener.get(Listener.ID).getMostSignificantBits());
        int target = ObjectiveDifficulty.scale(ModConfigs.ENCHANTED_ELIXIR.generateTarget(vault.get(Vault.LEVEL).get(), random), this.targetMultiplier());
        goal.set(ElixirGoal.TARGET, target);
        goal.set(ElixirGoal.BASE_TARGET, target);

        for (ElixirTask task: ModConfigs.ENCHANTED_ELIXIR.generateGoals(vault.get(Vault.LEVEL).get(), random)) {
            goal.get(ElixirGoal.TASKS).add(task);
        }

        goal.initServer(world, vault, this, listener.getId());
    }

    private void generateElixirBreakpointsMap(Listener listener, boolean sendMessage, Vault vault) {

        Random random = new Random();
        int numberOfBreakpoints = random.nextInt(10, 25);

        EnchantedElixirEventAmountModifier amountModifier = VaultModifierUtils.getModifiersOfType(vault, EnchantedElixirEventAmountModifier.class).stream().findFirst().orElse(null);
        if(amountModifier != null) {
            numberOfBreakpoints = amountModifier.properties().getCount();
        }
        numberOfBreakpoints = ObjectiveDifficulty.scale(numberOfBreakpoints, this.targetMultiplier());

        if(listener.getPlayer().isPresent()) {
            ElixirGoal goal = this.get(GOALS).get(listener.get(Listener.ID));
            List<Float> elixirBreakPointsList = new ArrayList<>();
            float elixirTarget = goal.get(ElixirGoal.TARGET).floatValue();
            for(int i = 0; i < numberOfBreakpoints; i++) {
                float decimalModifier = (i + 1.0F) / (numberOfBreakpoints);
                elixirBreakPointsList.add(elixirTarget * decimalModifier);
            }
            this.get(ELIXIR_BREAKPOINTS).put(listener.getPlayer().get().getUUID(), elixirBreakPointsList);
            if(!sendMessage) {
                return;
            }

            if(numberOfBreakpoints >= 10 && numberOfBreakpoints < 15) {
                listener.getPlayer().ifPresent(serverPlayer -> {
                    serverPlayer.displayClientMessage(new TextComponent("You will experience a low number of random events this vault!").withStyle(ChatFormatting.YELLOW), false);
                });
            }
            else if(numberOfBreakpoints > 14 && numberOfBreakpoints < 19) {
                listener.getPlayer().ifPresent(serverPlayer -> {
                    serverPlayer.displayClientMessage(new TextComponent("You will experience a moderate number of random events this vault!").withStyle(ChatFormatting.AQUA), false);
                });
            }
            else if(numberOfBreakpoints > 18 && numberOfBreakpoints < 25) {
                listener.getPlayer().ifPresent(serverPlayer -> {
                    serverPlayer.displayClientMessage(new TextComponent("You will experience a high number of random events this vault!").withStyle(ChatFormatting.LIGHT_PURPLE), false);
                });
            }
            else {
                listener.getPlayer().ifPresent(serverPlayer -> {
                    serverPlayer.displayClientMessage(new TextComponent("You will experience an extraordinarily high number of random events this vault!").withStyle(ChatFormatting.RED), false);
                });
            }
        }
    }

    /** The elixir target multiplier from the vault's difficulty; it also scales the number of random events. */
    private float targetMultiplier() {
        return Math.max(0.0F, this.getOr(TARGET_MULTIPLIER, 1.0F));
    }

    private List<EventTag>  getAllowedTags(Vault vault) {
        List<EventTag> allowedTags = new ArrayList<>();
        VaultModifierUtils.getModifiersOfType(vault, EnchantedElixirPoolModifier.class).forEach(enchantedElixirPoolModifier -> {
            allowedTags.addAll(enchantedElixirPoolModifier.properties().getAllowedTags());
        });

        return allowedTags;
    }

    private void triggerRandomEvent(ServerPlayer objPlayer, Vault vault) {
        List<EventTag> allowedTags = getAllowedTags(vault);
        if(allowedTags.isEmpty()) {
            if(EnchantedEventsRegistry.getEvents().getRandom().isPresent()) {
                EnchantedEventsRegistry.getEvents().getRandom().get().triggerEvent(objPlayer::getOnPos, objPlayer, vault, true, VaultEvent.EventDisplayType.LEGACY);
            }
        }
        else {
            EnchantedEventsRegistry.getEventsWithTags(allowedTags).getRandom().get().triggerEvent(objPlayer::getOnPos, objPlayer, vault, true, VaultEvent.EventDisplayType.LEGACY);
        }
    }

    private void triggerOmegaRandomEvent(ServerPlayer objPlayer, Vault vault) {
        List<EventTag> allowedTags = getAllowedTags(vault);
        if(allowedTags.isEmpty()) {
            if(EnchantedEventsRegistry.getEvents().getRandom().isPresent()) {
                EnchantedEventsRegistry.getOmegaEvents().getRandom().get().triggerEvent(objPlayer::getOnPos, objPlayer, vault, true, VaultEvent.EventDisplayType.LEGACY);
            }
        }
        else {
            allowedTags.add(EventTag.OMEGA);
            EnchantedEventsRegistry.getEventsWithTags(allowedTags).getRandom().get().triggerEvent(objPlayer::getOnPos, objPlayer, vault, true, VaultEvent.EventDisplayType.LEGACY);
        }

    }

    @Override
    @OnlyIn(Dist.CLIENT)
    public boolean render(Vault vault, PoseStack matrixStack, Window window, float partialTicks, Player player) {

        boolean rendered = super.render(vault, matrixStack, window, partialTicks, player);
        int midX = 0;

        ElixirGoal goal = (ElixirGoal)((GoalMap)this.get(GOALS)).get(player.getUUID());
        List<Float> breakpoints = this.get(ELIXIR_BREAKPOINTS).get(player.getUUID());
        if (breakpoints != null) {
            matrixStack.pushPose();

            matrixStack.translate(midX - 80, 16.0, 101.0);
            float barWidth = 130.0F;
            float barOffsetX = 13.0F;

            int lineHeight = 10;
            int color = 0x80B19CD9;

            for (Float bp : breakpoints) {
                float progressPoint = bp / (float)goal.get(ElixirGoal.TARGET);
                int x = (int) (barOffsetX + (int)(barWidth * progressPoint));

                GuiComponent.fill(matrixStack, x, 0, x + 1, lineHeight, color);
            }

            matrixStack.popPose();
        }


        return true;
    }

    public void setCascadeIncrease(float value) {
        cascadeIncrease = value;
    }

    public float getCascadeIncrease() {
        return cascadeIncrease;
    }

}
