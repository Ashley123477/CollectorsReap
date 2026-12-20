package net.brdle.collectorsreap.client.renderer;

import net.brdle.collectorsreap.common.block.IWoodenChest;
import net.minecraft.client.renderer.Sheets;
import net.minecraft.client.renderer.blockentity.BlockEntityRendererProvider;
import net.minecraft.client.renderer.blockentity.ChestRenderer;
import net.minecraft.client.renderer.blockentity.state.ChestRenderState;
import net.minecraft.client.resources.model.sprite.SpriteId;
import net.minecraft.resources.Identifier;
import net.minecraft.world.level.block.entity.ChestBlockEntity;
import org.jetbrains.annotations.Nullable;

public class WoodenChestRenderer<T extends ChestBlockEntity> extends ChestRenderer<T> {
	public WoodenChestRenderer(BlockEntityRendererProvider.Context context) {
		super(context);
	}

	@Override
	protected @Nullable SpriteId getCustomSprite(T blockEntity, ChestRenderState state) {
		if (!(blockEntity.getBlockState().getBlock() instanceof IWoodenChest chest)) {
			return null;
		}
		String name = chest.isTrapped() ? "trapped" : "normal";
		String suffix = switch (state.type) {
			case LEFT -> "_left";
			case RIGHT -> "_right";
			default -> "";
		};
		Identifier texture = chest.chestTexture();
		return Sheets.CHEST_MAPPER.apply(texture.withSuffix("/" + name + suffix));
	}
}
