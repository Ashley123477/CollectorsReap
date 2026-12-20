package net.brdle.collectorsreap.client;

import com.mojang.serialization.MapCodec;
import net.brdle.collectorsreap.common.item.StrawBrushItem;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.renderer.item.properties.conditional.ConditionalItemModelProperty;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemDisplayContext;
import net.minecraft.world.item.ItemStack;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public record PollinatedProperty() implements ConditionalItemModelProperty {
	public static final MapCodec<PollinatedProperty> MAP_CODEC = MapCodec.unit(new PollinatedProperty());

	@Override
	public boolean get(@NotNull ItemStack stack, @Nullable ClientLevel level, @Nullable LivingEntity owner, int seed, @NotNull ItemDisplayContext displayContext) {
		return StrawBrushItem.isPollinated(stack);
	}

	@Override
	public @NotNull MapCodec<PollinatedProperty> type() {
		return MAP_CODEC;
	}
}
