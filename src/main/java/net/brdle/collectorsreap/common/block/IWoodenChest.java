package net.brdle.collectorsreap.common.block;

import net.minecraft.resources.Identifier;

public interface IWoodenChest {
	Identifier chestTexture();

	default boolean isTrapped() {
		return false;
	}
}
