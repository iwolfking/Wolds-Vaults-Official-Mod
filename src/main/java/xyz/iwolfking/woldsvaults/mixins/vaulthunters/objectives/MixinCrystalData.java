package xyz.iwolfking.woldsvaults.mixins.vaulthunters.objectives;

import com.google.gson.JsonObject;
import iskallia.vault.VaultMod;
import iskallia.vault.core.data.adapter.basic.TypeSupplierAdapter;
import iskallia.vault.core.data.serializable.ISerializable;
import iskallia.vault.core.vault.modifier.VaultModifierStack;
import iskallia.vault.core.vault.modifier.modifier.ChanceCatalystModifier;
import iskallia.vault.item.crystal.CrystalData;
import iskallia.vault.item.crystal.CrystalEntry;
import iskallia.vault.item.crystal.layout.CrystalLayout;
import iskallia.vault.item.crystal.model.CrystalModel;
import iskallia.vault.item.crystal.modifiers.CrystalModifiers;
import iskallia.vault.item.crystal.properties.CrystalProperties;
import iskallia.vault.item.crystal.theme.CrystalTheme;
import net.minecraft.nbt.CompoundTag;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Overwrite;
import org.spongepowered.asm.mixin.Shadow;
import xyz.iwolfking.woldsvaults.api.core.layout.impl.ClassicRingsCrystalLayout;
import xyz.iwolfking.woldsvaults.api.core.layout.impl.ClassicTunnelCrystalLayout;
import xyz.iwolfking.woldsvaults.api.core.layout.impl.ClassicWaveCrystalLayout;
import xyz.iwolfking.woldsvaults.api.core.layout.impl.ClassicWaveLayout;
import xyz.iwolfking.woldsvaults.api.core.theme.InfusedCrystalTheme;
import xyz.iwolfking.woldsvaults.api.crystal.properties.WoldCrystalProperties;
import xyz.iwolfking.woldsvaults.models.crystal.UnhingedCrystalModel;
import xyz.iwolfking.woldsvaults.modifiers.vault.map.modifiers.ChanceCatalystModifierSettable;

@Mixin(value = CrystalData.class, remap = false)
public abstract class MixinCrystalData extends CrystalEntry implements ISerializable<CompoundTag, JsonObject>
{

    @Shadow public static TypeSupplierAdapter<CrystalModel> MODEL;

    @Shadow private CrystalModifiers modifiers;

    @Shadow private CrystalTheme theme;

    @Shadow
    public static TypeSupplierAdapter<CrystalLayout> LAYOUT;

    @Shadow
    public static TypeSupplierAdapter<CrystalTheme> THEME;

    @Shadow
    public static TypeSupplierAdapter<CrystalProperties> PROPERTIES;

    static {
        MODEL.register("unhinged", UnhingedCrystalModel.class, UnhingedCrystalModel::new);
        LAYOUT.register("tunnels", ClassicTunnelCrystalLayout.class, ClassicTunnelCrystalLayout::new);
        LAYOUT.register("rings", ClassicRingsCrystalLayout.class, ClassicRingsCrystalLayout::new);
        LAYOUT.register("wave", ClassicWaveCrystalLayout.class, ClassicWaveCrystalLayout::new);
        THEME.register("infused_theme", InfusedCrystalTheme.class, InfusedCrystalTheme::new);
        PROPERTIES.register("wold_properties", WoldCrystalProperties.class, WoldCrystalProperties::new);
    }

    /**
     * @author iwolfking
     * @reason Always allow catalyst fragments
     */
    @Overwrite
    public boolean canGenerateCatalystFragments() {
        boolean hasCatalystDenyingModifier = false;
        for(VaultModifierStack modStack : this.modifiers.getList()) {

            if(modStack.getModifierId().equals(VaultMod.id("gilded_cascade"))) {
                if(modStack.getSize() > 2) {
                    hasCatalystDenyingModifier = true;
                }
            }

            if(modStack.getModifier() instanceof ChanceCatalystModifier || modStack.getModifier() instanceof ChanceCatalystModifierSettable) {
                hasCatalystDenyingModifier = false;
            }
        }

        return !hasCatalystDenyingModifier;
    }

}
