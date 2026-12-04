package com.simplebuilding.mixin;

import net.minecraft.world.entity.player.Player;
import org.spongepowered.asm.mixin.Mixin;

/**
 * 26.3 twin of the 26.2 trim-ability mixin: empty. On 26.3 the armour trim abilities live in Simple Mobs
 * ({@code simplemobs} TrimAbilities and its mixins); the shared mixin list
 * names this class on both lines.
 */
@Mixin(Player.class)
public abstract class PlayerTrimMixin {
}
