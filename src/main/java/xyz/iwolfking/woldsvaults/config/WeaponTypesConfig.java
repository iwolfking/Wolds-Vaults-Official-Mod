package xyz.iwolfking.woldsvaults.config;

import com.google.gson.annotations.Expose;
import iskallia.vault.config.Config;

import java.util.*;

public class WeaponTypesConfig extends Config {

    @Expose
    public Map<String, Entry> WEAPON_TYPES_MAP = new HashMap<>();
    private static final HashSet<String> ALL_ALLOWED_TYPES = new HashSet<>();

    @Override
    public String getName() {
        return "weapon_types";
    }

    @Override
    protected void reset() {

    }

    @Override
    public <T extends Config> T readConfig() {
        var config = (WeaponTypesConfig)super.readConfig();
        for (var v: config.WEAPON_TYPES_MAP.values()) {
            ALL_ALLOWED_TYPES.addAll(v.ALLOWED_TYPES.stream().map(x -> x.toLowerCase(Locale.ROOT)).toList());
        }
        return (T)config;
    }

    public static boolean isAllowedType(String type) {
        return ALL_ALLOWED_TYPES.contains(type);
    }

    public class Entry {
        @Expose
        public String NBT;

        @Expose
        public int COLOR;

        @Expose
        public List<String> ALLOWED_TYPES;

        public String displayAllowedTypes() {
            return "Allowed On: " + String.join(", ", ALLOWED_TYPES);
        }


    }
}