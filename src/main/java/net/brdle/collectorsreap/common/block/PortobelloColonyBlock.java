package net.brdle.collectorsreap.common.block;

import net.brdle.collectorsreap.data.CRBlockTags;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.Holder;
import net.minecraft.util.RandomSource;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.block.state.BlockState;
import org.jetbrains.annotations.NotNull;
import vectorwing.farmersdelight.common.block.MushroomColonyBlock;

public class PortobelloColonyBlock extends MushroomColonyBlock {
	public PortobelloColonyBlock(Properties properties, Holder<Item> mushroomType) {
		super(mushroomType, properties);
	}

	@Override
	public boolean canSurvive(@NotNull BlockState pState, LevelReader level, BlockPos pos) {
		BlockPos blockpos = pos.below();
		BlockState blockstate = level.getBlockState(blockpos);
		if (blockstate.is(CRBlockTags.PORTOBELLO_SPAWNABLE_ON)) {
			return true;
		}
		// A block that explicitly accepts or rejects the plant decides; otherwise use the vanilla mushroom rule.
		final net.neoforged.neoforge.common.util.TriState soil = blockstate.canSustainPlant(level, blockpos, Direction.UP, pState);
		return soil.isDefault() ? blockstate.isSolidRender(level, blockpos) : soil.isTrue();
	}

	@Override
	public boolean isValidBonemealTarget(@NotNull LevelReader pLevel, @NotNull BlockPos pPos, @NotNull BlockState pState) {
		return false;
	}

	@Override
	public boolean isBonemealSuccess(@NotNull Level level, @NotNull RandomSource random, @NotNull BlockPos pos, @NotNull BlockState state) {
		return false;
	}
}
