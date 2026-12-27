package xyz.iwolfking.woldsvaults.objectives;

import xyz.iwolfking.woldsvaults.init.ModVaultCrateTypes;
import com.google.gson.JsonObject;
import iskallia.vault.VaultMod;
import iskallia.vault.block.VaultCrateBlock;
import iskallia.vault.config.sigil.SigilConfig;
import iskallia.vault.core.data.adapter.Adapters;
import iskallia.vault.core.random.RandomSource;
import iskallia.vault.core.vault.ClassicPortalLogic;
import iskallia.vault.core.vault.Vault;
import iskallia.vault.core.vault.objective.*;
import iskallia.vault.init.ModOptions;
import iskallia.vault.item.crystal.CrystalData;
import iskallia.vault.item.crystal.objective.CrystalObjective;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.Style;
import net.minecraft.network.chat.TextComponent;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.TooltipFlag;
import xyz.iwolfking.scalingbingoseals.util.INamedObjective;
import xyz.iwolfking.woldsvaults.objectives.lib.ScalingObjective;

import javax.annotation.Nullable;
import java.util.List;
import java.util.Optional;

// avg java class name
public class ScalingUnhingedScavengerBingoCrystalObjective extends CrystalObjective implements INamedObjective, ScalingObjective {
    private float objectiveProbability;
    private int sealCount;

    public static int DEFAULT_WIDTH = 5;
    public static int DEFAULT_HEIGHT = 5;

    public ScalingUnhingedScavengerBingoCrystalObjective(float objectiveProbability, int sealCount) {
        this.objectiveProbability = objectiveProbability;
        this.sealCount = sealCount;
    }

    public ScalingUnhingedScavengerBingoCrystalObjective() {
        this.sealCount = 1;
    }

    @Override
    public Optional<Integer> getColor(float v) {
        return Optional.of(9159498);
    }

    @Override
    public void configure(Vault vault, RandomSource random, @Nullable String sigil) {
        int level = vault.get(Vault.LEVEL).get();
        ResourceLocation entryPool = SigilConfig.getConfig(sigil).map((config) -> config.getLevel(level).getScavengerPool()).orElse(VaultMod.id("default"));

        vault.ifPresent(Vault.OBJECTIVES, (objectives) -> {
            objectives.add(UnhingedScavengerBingoObjective.of(this.getWidth(), this.getHeight(), this.objectiveProbability, entryPool, false /*TODO*/, VaultMod.id("bingos")).add(GridGatewayObjective.of(this.objectiveProbability).add(AwardCrateObjective.ofConfig(ModVaultCrateTypes.UNHINGED_SCAVENGER, "unhinged_scavenger", level, true)).add(VictoryObjective.of(300))));
            objectives.add(BailObjective.create(true, ClassicPortalLogic.EXIT));
            objectives.add(DeathObjective.create(true));
            objectives.set(Objectives.KEY, CrystalData.OBJECTIVE.getType(this));
        });
    }

    @Override
    public ScalingUnhingedScavengerBingoCrystalObjective increaseBy(int extraSeals) {
        return new ScalingUnhingedScavengerBingoCrystalObjective(this.objectiveProbability, Math.min(sealCount + extraSeals, getMaxSealCount()));
    }

    @Override
    public void addText(List<Component> tooltip, int minIndex, TooltipFlag flag, float time, int level) {
        tooltip.add((new TextComponent("Objective: ")).append((new TextComponent(getHeight() + "x" + getWidth() + " Unhinged Collector")).withStyle(Style.EMPTY.withColor(this.getColor(time).orElseThrow()))));
    }

    public int getHeight() {
        return DEFAULT_HEIGHT + sealCount - 1;
    }

    public int getWidth() {
        return DEFAULT_WIDTH + sealCount - 1;
    }

    public int getSealCount() {
        return Math.min(this.sealCount, getMaxSealCount());
    }

    public int getMaxSealCount() {
        return 8; // 1 base for 5x5 + 7 to 12x12
    }

    public float getObjectiveProbability() {
        return this.objectiveProbability;
    }

    public Optional<CompoundTag> writeNbt() {
        CompoundTag nbt = new CompoundTag();
        Adapters.FLOAT.writeNbt(this.objectiveProbability).ifPresent((tag) -> {
            nbt.put("objective_probability", tag);
        });
        Adapters.INT.writeNbt(this.sealCount).ifPresent(tag -> {
            nbt.put("sealCount", tag);
        });
        return Optional.of(nbt);
    }

    public void readNbt(CompoundTag nbt) {
        this.objectiveProbability = Adapters.FLOAT.readNbt(nbt.get("objective_probability")).orElse(0.0F);
        this.sealCount = Adapters.INT.readNbt(nbt.get("sealCount")).orElse(1);
    }

    public Optional<JsonObject> writeJson() {
        JsonObject json = new JsonObject();
        Adapters.FLOAT.writeJson(this.objectiveProbability).ifPresent((tag) -> {
            json.add("objective_probability", tag);
        });
        Adapters.INT.writeJson(this.sealCount).ifPresent((tag) -> {
            json.add("sealCount", tag);
        });
        return Optional.of(json);
    }

    public String getCrystalName() {
        return getHeight() + "x" + getWidth() + " Unhinged Collector Crystal";
    }

    public void readJson(JsonObject json) {
        this.objectiveProbability = Adapters.FLOAT.readJson(json.get("objective_probability")).orElse(0.0F);
        this.sealCount = Adapters.INT.readJson(json.get("sealCount")).orElse(1);
    }

    public static float posX(int width){
        var scale = ModOptions.OBJECTIVES_HUD_SETTINGS.getValue().getSettings("bingo").getScale();
        return -1.5f * width/scale;
    }

    public static float posY(int height){
        var scale = ModOptions.OBJECTIVES_HUD_SETTINGS.getValue().getSettings("bingo").getScale();
        return (2 - height *1.3f)/ scale;
    }
}
