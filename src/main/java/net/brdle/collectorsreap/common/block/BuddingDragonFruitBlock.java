package net.brdle.collectorsreap.common.block;

import net.minecraft.world.level.ScheduledTickAccess;
import net.minecraft.world.level.LevelReader;
import net.brdle.collectorsreap.common.item.CRItems;
import net.brdle.collectorsreap.data.CRBlockTags;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.*;
import net.minecraft.world.level.block.BonemealableBlock;
import net.minecraft.world.level.block.state.BlockState;
import vectorwing.farmersdelight.common.block.BuddingBushBlock;
import org.jetbrains.annotations.NotNull;

public class BuddingDragonFruitBlock extends BuddingBushBlock implements BonemealableBlock {
	public BuddingDragonFruitBlock(Properties properties) {
		super(properties);
	}

	@Override
	public @NotNull ItemLike getBaseSeedId() {
		return CRItems.DRAGON_FRUIT_SEEDS.get();
	}


	@Override
	protected boolean mayPlaceOn(BlockState state, @NotNull BlockGetter level, @NotNull BlockPos pos) {
		return state.is(CRBlockTags.CROPS_PLANTABLE_ON);
	}

	@Override
	public @NotNull BlockState updateShape(@NotNull BlockState state, @NotNull LevelReader level, @NotNull ScheduledTickAccess ticks, @NotNull BlockPos currentPos, @NotNull Direction facing, @NotNull BlockPos facingPos, @NotNull BlockState facingState, @NotNull RandomSource random) {
		final BlockState updated = super.updateShape(state, level, ticks, currentPos, facing, facingPos, facingState, random);
		// Fully grown, becomes the vine
		if (updated.is(this) && updated.getValue(AGE) == 4) {
			return CRBlocks.PINK_DRAGON_FRUIT_CROP.get().defaultBlockState();
		}
		return updated;
	}

	@Override
	public boolean canGrowPastMaxAge() {
		return true;
	}

	@Override
	public void growPastMaxAge(@NotNull BlockState state, ServerLevel level, @NotNull BlockPos pos, @NotNull RandomSource random) {
		level.setBlockAndUpdate(pos, CRBlocks.PINK_DRAGON_FRUIT_CROP.get().defaultBlockState());
	}

	@Override
	public boolean isValidBonemealTarget(@NotNull LevelReader level, @NotNull BlockPos pos, @NotNull BlockState state) {
		return true;
	}

	@Override
	public boolean isBonemealSuccess(@NotNull Level level, @NotNull RandomSource random, @NotNull BlockPos pos, @NotNull BlockState state) {
		return true;
	}

	@Override
	public void performBonemeal(@NotNull ServerLevel level, @NotNull RandomSource random, @NotNull BlockPos pos, @NotNull BlockState state) {
		int maxAge = getMaxAge();
		int ageGrowth = Math.min(getAge(state) + level.getRandom().nextInt(1, 4), 7);
		if (ageGrowth <= maxAge) {
			level.setBlockAndUpdate(pos, state.setValue(AGE, ageGrowth));
		} else {
			level.setBlockAndUpdate(
				pos,
				CRBlocks.PINK_DRAGON_FRUIT_CROP.get().defaultBlockState().setValue(
					DragonFruitVineBlock.VINE_AGE,
					ageGrowth - maxAge - 1
				)
			);
		}
	}
}