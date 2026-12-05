package xyz.iwolfking.woldsvaults.mixins.vaulthunters.custom.inventory;

import iskallia.vault.container.VaultInventoryLayout;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Mutable;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

@Mixin(value = VaultInventoryLayout.class, remap = false)
public abstract class MixinVaultInventoryLayout {

    @Shadow
    @Final
    @Mutable
    public static List<VaultInventoryLayout.EquipmentSpot> EQUIPMENT_SPOTS;

    @Shadow
    @Final
    @Mutable
    private static Set<String> EQUIPMENT_IDENTIFIERS;

    @Inject(method = "<clinit>", at = @At("RETURN"))
    private static void woldsVaults$modifyEquipmentSpots(CallbackInfo ci) {
        List<VaultInventoryLayout.EquipmentSpot> customSpots = new ArrayList<>();

        for (VaultInventoryLayout.EquipmentSpot spot : EQUIPMENT_SPOTS) {
            if (!spot.curiosIdentifier().equals("blue_trinket") && !spot.curiosIdentifier().equals("red_trinket")) {
                customSpots.add(spot);
            }
        }

        customSpots.add(new VaultInventoryLayout.EquipmentSpot("trinket_pouch", 80, 26));
        customSpots.add(new VaultInventoryLayout.EquipmentSpot("wireless_terminal", 80, 44));

        EQUIPMENT_SPOTS = List.copyOf(customSpots);
        EQUIPMENT_IDENTIFIERS = EQUIPMENT_SPOTS.stream()
                .map(VaultInventoryLayout.EquipmentSpot::curiosIdentifier)
                .collect(Collectors.toUnmodifiableSet());
    }
}