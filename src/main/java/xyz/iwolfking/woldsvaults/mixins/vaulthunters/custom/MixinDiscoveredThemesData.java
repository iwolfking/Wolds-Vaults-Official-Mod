package xyz.iwolfking.woldsvaults.mixins.vaulthunters.custom;

import iskallia.vault.init.ModConfigs;
import iskallia.vault.research.ResearchTree;
import iskallia.vault.world.data.DiscoveredThemesData;
import iskallia.vault.world.data.PlayerResearchesData;
import net.minecraft.server.level.ServerPlayer;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import java.util.Set;
import java.util.UUID;

@Mixin(value = DiscoveredThemesData.class, remap = false)
public abstract class MixinDiscoveredThemesData {
    @Shadow
    public abstract Set<String> getDiscoveredThemes(UUID playerUUID);

    @Inject(method = "syncTo", at = @At("HEAD"))
    private void unlockAugmentCraftingOnSync(ServerPlayer player, CallbackInfo ci) {
        Set<String> discoveredThemes = getDiscoveredThemes(player.getUUID());
        ResearchTree researchTree = PlayerResearchesData.get(player.getLevel()).getResearches(player);
        if(!researchTree.isResearched("Augment Crafting")) {
            if(discoveredThemes.size() > 5) {
                if(ModConfigs.RESEARCHES.getByName("Augment Crafting") != null) {
                    researchTree.research(ModConfigs.RESEARCHES.getByName("Augment Crafting"));
                }
            }
        }
    }
}
