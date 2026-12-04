package com.simplebuilding.modules.simplemobmanners;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/**
 * {@code config/simplemobmanners.json} (formerly {@code qOL.*} in Simple QoL). O13 (owner 30.11.2026): the 26.2/1.21.11-only
 * option {@code nametagBabySuffixes} is gone (26.3 has the golden dandelion); an old file that still names it loads silently,
 * Gson skips the unknown key and the next save no longer writes it.
 */
public final class MobMannersConfig {
    /** Entity type ids that are always silent, e.g. {@code minecraft:cow}. */
    public List<String> mutedEntities = new ArrayList<>();
    /** A custom name ending in one of these silences the mob. */
    public List<String> nametagMuteSuffixes = new ArrayList<>(Arrays.asList("_mute", "_shhh"));
    /** Piglins accept armour with a gold trim as gold armour. */
    public boolean piglinsIgnoreGoldTrims = true;
    /** Piglins accept a golden tool in either hand as gold. */
    public boolean piglinsIgnoreGoldTools = true;

    /** List limits: longer values and entries beyond the limit are dropped on load. */
    public static final int MAX_LENGTH = 64, MAX_ENTRIES = 64;

    public void normalizeNumbers() {
        if (mutedEntities == null) mutedEntities = new ArrayList<>();
        if (nametagMuteSuffixes == null) nametagMuteSuffixes = new ArrayList<>();
    }

    public void normalize() {
        mutedEntities = boundedList(mutedEntities);
        nametagMuteSuffixes = boundedList(nametagMuteSuffixes);
    }

    private static List<String> boundedList(List<String> values) {
        if (values == null) return new ArrayList<>();
        return new ArrayList<>(values.stream().filter(v -> v != null && !v.isBlank() && v.length() <= MAX_LENGTH).distinct().limit(MAX_ENTRIES).toList());
    }
}
