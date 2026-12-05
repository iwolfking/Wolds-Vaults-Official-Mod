package xyz.iwolfking.woldsvaults.mixins.vaulthunters.accessors;

import iskallia.vault.network.message.VaultForgeRequestCraftMessage;
import net.minecraft.resources.ResourceLocation;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin(value = VaultForgeRequestCraftMessage.class, remap = false)
public interface AccessorVaultForgeRequestCraftMessage {
    @Accessor("recipe")
    ResourceLocation woldsVaults$getRecipe();

    @Accessor("level")
    int woldsVaults$getLevel();

    @Accessor("shift")
    boolean woldsVaults$isShift();
}