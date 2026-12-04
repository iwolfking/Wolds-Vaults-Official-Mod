package xyz.iwolfking.woldsvaults.effect.trinkets;

import com.google.common.collect.Lists;
import com.google.gson.annotations.Expose;
import iskallia.vault.gear.attribute.VaultGearAttributeInstance;
import iskallia.vault.gear.attribute.custom.effect.EffectGearAttribute;
import iskallia.vault.gear.trinket.GearAttributeTrinket;
import iskallia.vault.gear.trinket.TrinketEffect;
import iskallia.vault.init.ModGearAttributes;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.effect.MobEffect;
import net.minecraftforge.registries.ForgeRegistries;
import xyz.iwolfking.woldsvaults.api.core.WoldLogger;

import java.util.List;

public class HeadlampTrinketEffect extends TrinketEffect<HeadlampTrinketEffect.Config> implements GearAttributeTrinket {
    private final MobEffect effect;
    private final int addedAmplifier;
    public HeadlampTrinketEffect(ResourceLocation name, MobEffect effect, int addedAmplifier) {
        super(name);
        this.effect = effect;
        this.addedAmplifier = addedAmplifier;
    }

    public Class<Config> getConfigClass() {
        return Config.class;
    }

    public Config getDefaultConfig() {
        return new Config(this.effect.getRegistryName(), this.addedAmplifier, 0.0F);
    }

    /** The potion effect and the Copiously bonus the trinket config sets. */
    public List<VaultGearAttributeInstance<?>> getAttributes() {
        Config cfg = this.getConfig();
        if (cfg.getCopiously() <= 0.0F) {
            WoldLogger.errorOnce("headlamp_copiously", "Trinket {} has no copiously value in its config; it grants no Copiously", this.getRegistryName());
        }
        return Lists.newArrayList(new VaultGearAttributeInstance<>(ModGearAttributes.EFFECT, new EffectGearAttribute(cfg.getEffect(), cfg.getAddedAmplifier())), new VaultGearAttributeInstance<>(ModGearAttributes.COPIOUSLY, cfg.getCopiously()));
    }

    public static class Config extends TrinketEffect.Config {
        @Expose
        private ResourceLocation effect;
        @Expose
        private int addedAmplifier;
        @Expose
        private float copiously;

        public Config(ResourceLocation effect, int addedAmplifier, float copiously) {
            this.effect = effect;
            this.addedAmplifier = addedAmplifier;
            this.copiously = copiously;
        }

        public MobEffect getEffect() {
            return ForgeRegistries.MOB_EFFECTS.getValue(this.effect);
        }

        public int getAddedAmplifier() {
            return this.addedAmplifier;
        }

        public float getCopiously() {
            return this.copiously;
        }
    }
}
