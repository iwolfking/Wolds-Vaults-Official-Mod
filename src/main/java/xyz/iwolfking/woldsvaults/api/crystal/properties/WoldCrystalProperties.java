package xyz.iwolfking.woldsvaults.api.crystal.properties;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import iskallia.vault.core.data.adapter.Adapters;
import iskallia.vault.item.crystal.properties.CapacityCrystalProperties;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.ListTag;
import net.minecraft.nbt.Tag;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

public class WoldCrystalProperties extends CapacityCrystalProperties {
    private static final String USED_COMPANIONS_KEY = "usedCompanions";
    private final List<UUID> usedCompanions = new ArrayList<>();

    public List<UUID> getUsedCompanions() {
        return Collections.unmodifiableList(this.usedCompanions);
    }

    public boolean hasUsedCompanion(UUID uuid) {
        return uuid != null && this.usedCompanions.contains(uuid);
    }

    public void addUsedCompanion(UUID uuid) {
        if (uuid == null || this.usedCompanions.contains(uuid)) {
            return;
        }
        this.usedCompanions.add(uuid);
    }

    @Override
    public Optional<CompoundTag> writeNbt() {
        return super.writeNbt().map(nbt -> {
            if (!this.usedCompanions.isEmpty()) {
                ListTag listTag = new ListTag();
                for (UUID uuid : this.usedCompanions) {
                    Adapters.UUID.writeNbt(uuid).ifPresent(listTag::add);
                }
                if (!listTag.isEmpty()) {
                    nbt.put(USED_COMPANIONS_KEY, listTag);
                }
            }
            return nbt;
        });
    }

    @Override
    public void readNbt(CompoundTag nbt) {
        super.readNbt(nbt);
        this.usedCompanions.clear();
        Tag raw = nbt.get(USED_COMPANIONS_KEY);
        if (raw instanceof ListTag listTag) {
            for (Tag element : listTag) {
                Adapters.UUID.readNbt(element).ifPresent(this::addUsedCompanion);
            }
        }
    }

    @Override
    public Optional<JsonObject> writeJson() {
        return super.writeJson().map(json -> {
            if (!this.usedCompanions.isEmpty()) {
                JsonArray array = new JsonArray();
                for (UUID uuid : this.usedCompanions) {
                    Adapters.UUID.writeJson(uuid).ifPresent(array::add);
                }
                if (!array.isEmpty()) {
                    json.add(USED_COMPANIONS_KEY, array);
                }
            }
            return json;
        });
    }

    @Override
    public void readJson(JsonObject json) {
        super.readJson(json);
        this.usedCompanions.clear();
        if (json.has(USED_COMPANIONS_KEY) && json.get(USED_COMPANIONS_KEY).isJsonArray()) {
            JsonArray array = json.getAsJsonArray(USED_COMPANIONS_KEY);
            for (JsonElement element : array) {
                Adapters.UUID.readJson(element).ifPresent(this::addUsedCompanion);
            }
        }
    }
}