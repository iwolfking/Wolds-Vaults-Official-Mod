package xyz.iwolfking.woldsvaults.mixins.vaulthunters.fixes;

import com.llamalad7.mixinextras.sugar.Local;
import iskallia.vault.core.Version;
import iskallia.vault.core.data.key.PaletteKey;
import iskallia.vault.core.util.ThemeBlockRetriever;
import iskallia.vault.core.world.generator.theme.ClassicVaultTheme;
import iskallia.vault.core.world.template.data.TemplateEntry;
import iskallia.vault.core.world.template.data.DirectTemplateEntry;
import iskallia.vault.core.world.template.data.IndirectTemplateEntry;
import net.minecraft.resources.ResourceLocation;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyArg;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import xyz.iwolfking.woldsvaults.api.core.WoldLogger;

import java.util.List;
import java.util.Set;
import java.util.function.Predicate;

@Mixin(value = ThemeBlockRetriever.class, remap = false)
public class MixinThemeBlockRetriever {

    @ModifyArg(
            method = "generateRooms",
            at = @At(
                    value = "INVOKE",
                    target = "Liskallia/vault/core/world/template/data/TemplatePool;iterate(Ljava/util/function/Predicate;)V"
            )
    )
    private static Predicate<TemplateEntry> handleIndirectTemplates(Predicate<TemplateEntry> par1, @Local(name = "palettes") List<PaletteKey> palettes) {
        return (template) -> woldsVaults$getPalettesRec(template, palettes);
    }

    @Unique
    private static boolean woldsVaults$getPalettesRec(TemplateEntry template, List<PaletteKey> palettes) {
        if (template instanceof IndirectTemplateEntry ite) {
            ite.getReference().get(Version.latest()).iterate(innerTemplate -> woldsVaults$getPalettesRec(innerTemplate, palettes));
        }
        if (template instanceof DirectTemplateEntry dte) {
            dte.getPalettes().forEach(palettes::add);
        }
        return true;
    }

    @Inject(
            method = "buildBlocksForTheme",
            at = @At(
                    value = "INVOKE",
                    target = "Liskallia/vault/core/world/generator/theme/ClassicVaultTheme;getTunnels()Liskallia/vault/core/data/key/TemplatePoolKey;"
            ),
            cancellable = true
    )
    private static void guardNullTunnelKey(
            ResourceLocation themeId,
            CallbackInfoReturnable<List<ResourceLocation>> cir,
            @Local ClassicVaultTheme classicVaultTheme,
            @Local Set<ResourceLocation> blocks
    ) {
        if (classicVaultTheme.getTunnels() == null) {
            WoldLogger.debug("Theme Tunnels didn't load: " + themeId.toString());
            cir.setReturnValue(List.copyOf(blocks));
        }
    }

    @Inject(
            method = "buildBlocksForTheme",
            at = @At(
                    value = "INVOKE",
                    target = "Liskallia/vault/core/world/generator/theme/ClassicVaultTheme;getStarts()Liskallia/vault/core/data/key/TemplatePoolKey;"
            ),
            cancellable = true
    )
    private static void guardNullStartsKey(
            ResourceLocation themeId,
            CallbackInfoReturnable<List<ResourceLocation>> cir,
            @Local ClassicVaultTheme classicVaultTheme,
            @Local Set<ResourceLocation> blocks
    ) {
        if (classicVaultTheme.getStarts() == null) {
            WoldLogger.debug("Theme Starts didn't load: " + themeId.toString());
            cir.setReturnValue(List.copyOf(blocks));
        }
    }

    @Inject(
            method = "buildBlocksForTheme",
            at = @At(
                    value = "INVOKE",
                    target = "Liskallia/vault/core/world/generator/theme/ClassicVaultTheme;getRooms()Liskallia/vault/core/data/key/TemplatePoolKey;"
            ),
            cancellable = true
    )
    private static void guardNullRoomsKey(
            ResourceLocation themeId,
            CallbackInfoReturnable<List<ResourceLocation>> cir,
            @Local ClassicVaultTheme classicVaultTheme,
            @Local Set<ResourceLocation> blocks
    ) {
        if (classicVaultTheme.getRooms() == null) {
            WoldLogger.debug("Theme Rooms didn't load: " + themeId.toString());
            cir.setReturnValue(List.copyOf(blocks));
        }
    }
}