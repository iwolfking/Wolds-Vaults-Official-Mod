package xyz.iwolfking.woldsvaults.client.events;

import iskallia.vault.block.entity.CrystalWorkbenchWorkspace;
import iskallia.vault.client.data.ClientGreedData;
import iskallia.vault.item.CompanionItem;
import iskallia.vault.item.crystal.CrystalData;
import net.minecraft.client.Minecraft;
import net.minecraft.world.item.ItemStack;
import xyz.iwolfking.vhapi.api.events.vault.ClientVaultEvents;
import xyz.iwolfking.woldsvaults.api.crystal.properties.WoldCrystalProperties;
import xyz.iwolfking.woldsvaults.client.init.ModVaultForgeTabs;

import java.util.UUID;

public class VaultScreenEvents {
    public static void init() {
        ClientVaultEvents.SOCKET_REFUSAL_EVENT.register(VaultScreenEvents.class, data -> {
            if(data.getSocket().equals(CrystalWorkbenchWorkspace.Socket.valueOf("MISC"))) {
                CrystalData crystalData = CrystalData.read(data.getCrystal());
                ItemStack ingredient = data.getItem();
                if(data.getItem().getItem() instanceof CompanionItem) {
                    UUID companionUUID = CompanionItem.getCompanionUUID(ingredient);
                    if(crystalData.getProperties() instanceof WoldCrystalProperties woldCrystalProperties) {
                        int maxNumberOfCompanions = (woldCrystalProperties.getLevel().orElse(0) / 25) + 1;

                        if(woldCrystalProperties.hasUsedCompanion(companionUUID)) {
                            data.setReason("Companion has already been used with this Crystal!");
                            return;
                        }
                        else if(woldCrystalProperties.getUsedCompanions().size() >= maxNumberOfCompanions) {
                            data.setReason("Max number of Companions reached!");
                            return;
                        }
                    }


                    if(CompanionItem.isOnCooldown(ingredient)) {
                        data.setReason("Companion is on cooldown!");
                    }
                    else if(CompanionItem.isOwner(ingredient, Minecraft.getInstance().player)) {
                        data.setReason("Not the Companion Owner!");
                    }
                    else if(CompanionItem.getCompanionHearts(ingredient) <= 0) {
                        data.setReason("Companion is retired!");
                    }
                }
            }
        });

        ClientVaultEvents.VAULT_FORGE_TAB_SELECT_EVENT.register(VaultScreenEvents.class, data -> {
            if(data.getSelectedTab().equals(ModVaultForgeTabs.MYTHIC)) {
                if(!ClientGreedData.isCompletedHerald()) {
                    data.setCancelReason("You must defeat The Herald first!");
                    data.setCanceled(true);
                }
            }
        });
    }
}
