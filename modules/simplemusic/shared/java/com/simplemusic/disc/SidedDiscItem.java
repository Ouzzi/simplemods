package com.simplemusic.disc;

/**
 * A music disc with an A- and a B-side. The turning itself (right click, cooldown, sound) is SimpleLib's
 * {@link com.simplelib.item.SidedDiscItem}; this only names Simple Music's side table ({@link MusicDiscs#turnOver}).
 */
public final class SidedDiscItem extends com.simplelib.item.SidedDiscItem {
    public SidedDiscItem(Properties properties) {
        super(properties, MusicDiscs::turnOver);
    }
}
