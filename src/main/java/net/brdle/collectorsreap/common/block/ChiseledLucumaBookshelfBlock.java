package net.brdle.collectorsreap.common.block;

import com.mojang.serialization.MapCodec;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.level.block.ChiseledBookShelfBlock;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.Vec3;

import java.util.OptionalInt;

// 3 shelves of 2 books, vanilla has 2 of 3
public class ChiseledLucumaBookshelfBlock extends ChiseledBookShelfBlock {
	public static final MapCodec<ChiseledBookShelfBlock> CODEC = simpleCodec(ChiseledLucumaBookshelfBlock::new);

	public ChiseledLucumaBookshelfBlock(Properties properties) {
		super(properties);
	}

	@Override
	public MapCodec<ChiseledBookShelfBlock> codec() {
		return CODEC;
	}

	@Override
	public OptionalInt getHitSlot(BlockHitResult hitResult, Direction blockFacing) {
		Direction hitDirection = hitResult.getDirection();
		if (blockFacing != hitDirection) {
			return OptionalInt.empty();
		}
		BlockPos facePos = hitResult.getBlockPos().relative(hitDirection);
		Vec3 hit = hitResult.getLocation().subtract(facePos.getX(), facePos.getY(), facePos.getZ());
		float x;
		switch (hitDirection) {
			case NORTH -> x = (float) (1.0 - hit.x());
			case SOUTH -> x = (float) hit.x();
			case WEST -> x = (float) hit.z();
			case EAST -> x = (float) (1.0 - hit.z());
			default -> {
				return OptionalInt.empty();
			}
		}
		return OptionalInt.of(getSection((float) hit.y()) * 2 + (x <= 0.5F ? 0 : 1));
	}

	public static int getSection(float y) {
		return (
			y < 0.25F ? 2 : // Bottom Shelf
			y < 0.6875F ? 1 : // Middle Shelf
			0 // Top Shelf
		);
	}
}
