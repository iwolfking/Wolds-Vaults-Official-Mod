package xyz.iwolfking.woldsvaults.mixins.vaulthunters.custom.inventory;

import iskallia.vault.container.VaultCuriosPanel;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Mutable;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import java.util.List;

@Mixin(value = VaultCuriosPanel.class, remap = false)
public abstract class MixinVaultCuriosPanel {

    @Shadow
    @Final
    @Mutable
    private static List<String> COMPACT_EQUIPMENT_ORDER;

    @Inject(
            method = "<clinit>",
            at = @At(
                    value = "FIELD",
                    target = "Liskallia/vault/container/VaultCuriosPanel;COMPACT_EQUIPMENT_ORDER:Ljava/util/List;",
                    shift = At.Shift.AFTER
            )
    )
    private static void woldsVaults$updateCompactOrder(CallbackInfo ci) {
        COMPACT_EQUIPMENT_ORDER = List.of(
                "vault_charm",
                "deck",
                "vault_pendant",
                "compass",
                "vault_pouch",
                "vault_magnet",
                "vault_pet",
                "trinket_pouch",
                "wireless_terminal"
        );
    }
}