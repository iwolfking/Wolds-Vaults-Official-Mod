package xyz.iwolfking.woldsvaults.models;

import iskallia.vault.VaultMod;
import iskallia.vault.dynamodel.DynamicModelProperties;
import iskallia.vault.dynamodel.model.item.HandHeldModel;
import iskallia.vault.dynamodel.registry.DynamicModelRegistry;
import xyz.iwolfking.woldsvaults.models.lib.HandheldRodModel;

public class VaultRods {
    public static final DynamicModelRegistry<HandheldRodModel> REGISTRY = new DynamicModelRegistry<>();

    public static final HandheldRodModel VANILLA;
    public static final HandheldRodModel VANILLA_COMMON;
    public static final HandheldRodModel VANILLA_RARE;
    public static final HandheldRodModel VANILLA_EPIC;
    public static final HandheldRodModel VANILLA_OMEGA;
    public static final HandheldRodModel VANILLA_MYTHIC;

    public VaultRods() {
    }

    static {
        VANILLA = REGISTRY.register(new HandheldRodModel(VaultMod.id("gear/rod/vanilla"), "Classic Rod")).properties(new DynamicModelProperties().allowTransmogrification().discoverOnRoll());
        VANILLA_COMMON = REGISTRY.register(new HandheldRodModel(VaultMod.id("gear/rod/vanilla_common"), "Blue Classic Rod")).properties(new DynamicModelProperties().allowTransmogrification().discoverOnRoll());
        VANILLA_RARE = REGISTRY.register(new HandheldRodModel(VaultMod.id("gear/rod/vanilla_rare"), "Yellow Classic Rod")).properties(new DynamicModelProperties().allowTransmogrification().discoverOnRoll());
        VANILLA_EPIC = REGISTRY.register(new HandheldRodModel(VaultMod.id("gear/rod/vanilla_epic"), "Magenta Classic Rod")).properties(new DynamicModelProperties().allowTransmogrification().discoverOnRoll());
        VANILLA_OMEGA = REGISTRY.register(new HandheldRodModel(VaultMod.id("gear/rod/vanilla_omega"), "Green Classic Rod")).properties(new DynamicModelProperties().allowTransmogrification().discoverOnRoll());
        VANILLA_MYTHIC = REGISTRY.register(new HandheldRodModel(VaultMod.id("gear/rod/vanilla_mythic"), "Red Classic Rod")).properties(new DynamicModelProperties().allowTransmogrification().discoverOnRoll());
    }
}