package net.brdle.collectorsreap.common.block;

import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.brdle.collectorsreap.common.block.entity.CRBlockEntities;
import net.brdle.collectorsreap.common.block.entity.WoodenTrappedChestBlockEntity;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.resources.Identifier;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.stats.Stat;
import net.minecraft.stats.Stats;
import net.minecraft.util.Mth;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.block.ChestBlock;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.ChestBlockEntity;
import net.minecraft.world.level.block.state.BlockState;

public class WoodenTrappedChestBlock extends ChestBlock implements IWoodenChest {
	public static final MapCodec<WoodenTrappedChestBlock> CODEC = RecordCodecBuilder.mapCodec(i -> i.group(
		Identifier.CODEC.fieldOf("texture").forGetter(WoodenTrappedChestBlock::chestTexture),
		propertiesCodec()
	).apply(i, WoodenTrappedChestBlock::new));

	private final Identifier texture;

	public WoodenTrappedChestBlock(Identifier texture, Properties properties) {
		super(CRBlockEntities.TRAPPED_CHEST::get, SoundEvents.CHEST_OPEN, SoundEvents.CHEST_CLOSE, properties);
		this.texture = texture;
	}

	@Override
	public MapCodec<? extends ChestBlock> codec() {
		return CODEC;
	}

	@Override
	public Identifier chestTexture() {
		return this.texture;
	}

	@Override
	public boolean isTrapped() {
		return true;
	}

	@Override
	public BlockEntity newBlockEntity(BlockPos pos, BlockState state) {
		return new WoodenTrappedChestBlockEntity(pos, state);
	}

	@Override
	protected Stat<Identifier> getOpenChestStat() {
		return Stats.CUSTOM.get(Stats.TRIGGER_TRAPPED_CHEST);
	}

	@Override
	protected boolean isSignalSource(BlockState state) {
		return true;
	}

	@Override
	protected int getSignal(BlockState state, BlockGetter level, BlockPos pos, Direction direction) {
		return Mth.clamp(ChestBlockEntity.getOpenCount(level, pos), 0, 15);
	}

	@Override
	protected int getDirectSignal(BlockState state, BlockGetter level, BlockPos pos, Direction direction) {
		return direction == Direction.UP ? state.getSignal(level, pos, direction) : 0;
	}
}
