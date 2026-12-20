package net.brdle.collectorsreap.common.item.drink;

import net.brdle.collectorsreap.compat.Modid;
import net.minecraft.world.item.ItemStack;
import org.jetbrains.annotations.NotNull;

public class ShakeItem extends CompatDrinkable {
	public ShakeItem(Properties properties) {
		super(properties, false, false, Modid.N);
	}

	@Override
	public int getUseDuration(@NotNull ItemStack stack, net.minecraft.world.entity.LivingEntity entity) {
		return 40;
	}
}
