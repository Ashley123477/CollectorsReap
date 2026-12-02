package net.brdle.collectorsreap.common.fluid;

import net.brdle.collectorsreap.Util;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.sounds.SoundEvents;
import net.neoforged.neoforge.common.SoundActions;
import net.neoforged.neoforge.fluids.FluidType;

public class CreamCheeseFluidType extends FluidType {
	public static final ResourceLocation CREAM_CHEESE_STILL_TEXTURE = Util.cr("block/cream_cheese_still");
	public static final ResourceLocation CREAM_CHEESE_FLOWING_TEXTURE = Util.cr("block/cream_cheese_flow");

	public CreamCheeseFluidType() {
		super(FluidType.Properties.create()
			.sound(SoundActions.BUCKET_FILL, SoundEvents.BUCKET_FILL)
			.sound(SoundActions.BUCKET_EMPTY, SoundEvents.BUCKET_EMPTY)
			.sound(SoundActions.FLUID_VAPORIZE, SoundEvents.FIRE_EXTINGUISH)
		);
	}
}
