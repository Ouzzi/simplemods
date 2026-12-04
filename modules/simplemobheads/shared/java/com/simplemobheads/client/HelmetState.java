package com.simplemobheads.client;

import net.minecraft.world.item.ItemStack;

/** The helmet of a placed head and its size, carried on {@code SkullBlockRenderState} from extraction to drawing. */
public interface HelmetState {
    ItemStack simplemobheads$helmet();

    float simplemobheads$helmetSize();

    void simplemobheads$setHelmet(ItemStack helmet, float size);
}
