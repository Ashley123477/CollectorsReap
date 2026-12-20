package net.brdle.collectorsreap.common.block;

import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.brdle.collectorsreap.common.block.entity.CRBlockEntities;
import net.brdle.collectorsreap.common.block.entity.WoodenChestBlockEntity;
import net.minecraft.core.BlockPos;
import net.minecraft.resources.Identifier;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.level.block.ChestBlock;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;

public class WoodenChestBlock extends ChestBlock implements IWoodenChest {
	public static final MapCodec<WoodenChestBlock> CODEC = RecordCodecBuilder.mapCodec(i -> i.group(
		Identifier.CODEC.fieldOf("texture").forGetter(WoodenChestBlock::chestTexture),
		propertiesCodec()
	).apply(i, WoodenChestBlock::new));

	private final Identifier texture;

	public WoodenChestBlock(Identifier texture, Properties properties) {
		super(CRBlockEntities.CHEST::get, SoundEvents.CHEST_OPEN, SoundEvents.CHEST_CLOSE, properties);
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
	public BlockEntity newBlockEntity(BlockPos pos, BlockState state) {
		return new WoodenChestBlockEntity(pos, state);
	}
}
