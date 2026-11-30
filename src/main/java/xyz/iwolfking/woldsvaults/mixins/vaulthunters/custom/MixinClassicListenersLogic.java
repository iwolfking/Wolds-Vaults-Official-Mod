package xyz.iwolfking.woldsvaults.mixins.vaulthunters.custom;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.llamalad7.mixinextras.sugar.Local;
import iskallia.vault.VaultMod;
import iskallia.vault.config.VaultCrystalConfig;
import iskallia.vault.config.entry.LevelEntryList;
import iskallia.vault.core.vault.Vault;
import iskallia.vault.core.vault.VaultUtils;
import iskallia.vault.core.vault.WorldManager;
import iskallia.vault.core.vault.objective.Objectives;
import iskallia.vault.core.vault.player.ClassicListenersLogic;
import iskallia.vault.gear.trinket.TrinketEffect;
import iskallia.vault.gear.trinket.TrinketHelper;
import iskallia.vault.init.ModConfigs;
import iskallia.vault.item.gear.VaultCharmItem;
import iskallia.vault.item.gear.VaultNecklaceItem;
import iskallia.vault.skill.base.Skill;
import iskallia.vault.skill.expertise.type.TrinketerExpertise;
import iskallia.vault.world.data.PlayerExpertisesData;
import java.util.List;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemStack;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.Redirect;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import xyz.iwolfking.woldsvaults.init.ModItems;

import java.util.Map;
import java.util.UUID;

@Mixin(value = ClassicListenersLogic.class, remap = false)
public class MixinClassicListenersLogic {
    @Redirect(method = "lambda$onJoin$15", at = @At(value = "INVOKE", target = "Liskallia/vault/item/gear/VaultUsesHelper;addUsedVault(Lnet/minecraft/world/item/ItemStack;Ljava/util/UUID;)V"))
    private void trinketerEffectsNecklaces(ItemStack stack, UUID vaultId, @Local(argsOnly = true) ServerPlayer player) {
        double damageAvoidanceChance = PlayerExpertisesData.get(player.getLevel())
                .getExpertises(player)
                .getAll(TrinketerExpertise.class, Skill::isUnlocked)
                .stream()
                .mapToDouble(TrinketerExpertise::getDamageAvoidanceChance)
                .sum();
        if (player.level.random.nextDouble() < damageAvoidanceChance) {
            if(stack.getItem() instanceof VaultNecklaceItem vaultNecklaceItem) {
                vaultNecklaceItem.addFreeUsedVault(stack, vaultId);
            }
        } else {
            if(stack.getItem() instanceof VaultNecklaceItem vaultNecklaceItem) {
                vaultNecklaceItem.addUsedVault(stack, vaultId);
            }
        }
    }

    @Redirect(method = "lambda$onJoin$14", at = @At(value = "INVOKE", target = "Liskallia/vault/item/gear/VaultUsesHelper;addUsedVault(Lnet/minecraft/world/item/ItemStack;Ljava/util/UUID;)V"))
    private void trinketerEffectsGodCharms(ItemStack stack, UUID vaultId, @Local(argsOnly = true) ServerPlayer player) {
        double damageAvoidanceChance = PlayerExpertisesData.get(player.getLevel())
                .getExpertises(player)
                .getAll(TrinketerExpertise.class, Skill::isUnlocked)
                .stream()
                .mapToDouble(TrinketerExpertise::getDamageAvoidanceChance)
                .sum();
        if (player.level.random.nextDouble() < damageAvoidanceChance) {
            if(stack.getItem() instanceof VaultCharmItem vaultCharmItem) {
                vaultCharmItem.addFreeUsedVault(stack, vaultId);
            }
        } else {
            if(stack.getItem() instanceof VaultCharmItem vaultCharmItem) {
                vaultCharmItem.addUsedVault(stack, vaultId);
            }
        }
    }

    @Inject(
            method = {"getVaultObjective(Ljava/lang/String;)Ljava/lang/String;"},
            at = {@At("HEAD")},
            cancellable = true
    )
    private void addCustomObjectiveNames(String key, CallbackInfoReturnable<String> cir) {
        if(key.equals("scaling_ballistic_bingo")) {
            cir.setReturnValue("Ballistic Bingo");
        }
        if(key.equals("scaling_scavenger_bingo")) {
            cir.setReturnValue("Collector");
        }
    }

    @WrapOperation(method = "lambda$shouldAddFree$37", at = @At(value = "INVOKE", target = "Lnet/minecraft/resources/ResourceLocation;equals(Ljava/lang/Object;)Z", ordinal = 0))
    private static boolean combinedTrinketCountsAsTrinket(ResourceLocation instance, Object pOther, Operation<Boolean> original) {
        if(pOther instanceof ResourceLocation stackId) {
            if(stackId.equals(ModItems.COMBINED_TRINKET.getRegistryName()) && instance.equals(iskallia.vault.init.ModItems.TRINKET.getRegistryName())) {
                return true;
            }
        }

        return original.call(instance, pOther);
    }

    @Inject(
            method = "getVaultObjective(Liskallia/vault/core/vault/Vault;)Ljava/lang/String;",
            at = @At("HEAD"),
            cancellable = true
    )
    private void improveRaidChatMessage(Vault vault, CallbackInfoReturnable<String> cir) {
        String key = vault.get(Vault.OBJECTIVES).get(Objectives.KEY);
        if (!"raid".equalsIgnoreCase(key)) {
            return;
        }

        WorldManager world = vault.get(Vault.WORLD);
        ResourceLocation themeReg = world != null ? world.get(WorldManager.THEME) : null;
        if (themeReg == null) {
            return;
        }

        if (woldsVaults$isThemeInPool(VaultMod.id("infinite_raid"), themeReg)) {
            cir.setReturnValue("∞ Raid");
        } else if (woldsVaults$isThemeInPool(VaultMod.id("infinite_raid_hard"), themeReg)) {
            cir.setReturnValue("∞ Brutal Raid");
        }
    }

    @Unique
    private static boolean woldsVaults$isThemeInPool(ResourceLocation themeId, ResourceLocation targetTheme) {
        LevelEntryList<VaultCrystalConfig.ThemeEntry> entries = ModConfigs.VAULT_CRYSTAL.THEMES.get(themeId);
        if (entries == null) {
            return false;
        }
        return entries.stream().anyMatch(entry ->
                entry != null && entry.pool != null && entry.pool.containsKey(targetTheme));
    }

    @WrapOperation(method = "lambda$onJoin$21", at = @At(value = "INVOKE",
            target = "Liskallia/vault/gear/trinket/TrinketHelper;getTrinkets(Lnet/minecraft/world/entity/LivingEntity;)Ljava/util/List;"))
    private List<TrinketHelper.TrinketStack<TrinketEffect<?>>> skipPersonalTrinketUsesInRoyale(LivingEntity entity,
            Operation<List<TrinketHelper.TrinketStack<TrinketEffect<?>>>> original, @Local(argsOnly = true) Vault vault) {
        return VaultUtils.isRoyaleVault(vault) ? List.of() : original.call(entity);
    }
}
