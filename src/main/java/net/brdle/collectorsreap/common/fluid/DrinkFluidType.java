package net.brdle.collectorsreap.common.fluid;

import net.minecraft.resources.Identifier;
import net.minecraft.sounds.SoundEvents;
import net.neoforged.neoforge.common.SoundActions;
import net.neoforged.neoforge.fluids.FluidType;

public class DrinkFluidType extends FluidType {
	public static final Identifier FLUID_STILL_TEXTURE = Identifier.parse("block/water_still");
	public static final Identifier FLUID_FLOWING_TEXTURE = Identifier.parse("block/water_flow");
	private final int tintColor;

	public DrinkFluidType(int tintColor) {
		super(FluidType.Properties.create()
			.sound(SoundActions.BUCKET_FILL, SoundEvents.BUCKET_FILL)
			.sound(SoundActions.BUCKET_EMPTY, SoundEvents.BUCKET_EMPTY)
			.sound(SoundActions.FLUID_VAPORIZE, SoundEvents.FIRE_EXTINGUISH)
		);
		this.tintColor = tintColor;
	}

	public int getTintColor() { return this.tintColor; }
}
