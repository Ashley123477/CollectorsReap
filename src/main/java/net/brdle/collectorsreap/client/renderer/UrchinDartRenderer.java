package net.brdle.collectorsreap.client.renderer;

import net.brdle.collectorsreap.Util;
import net.brdle.collectorsreap.common.entity.UrchinDart;
import net.minecraft.client.renderer.entity.ArrowRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.state.ArrowRenderState;
import net.minecraft.resources.Identifier;
import org.jetbrains.annotations.NotNull;

public class UrchinDartRenderer extends ArrowRenderer<UrchinDart, ArrowRenderState> {
	public static final Identifier URCHIN_DART_LOCATION = Util.cr("textures/entity/urchin_dart/urchin_dart.png");

	public UrchinDartRenderer(EntityRendererProvider.Context context) {
		super(context);
	}

	@Override
	protected @NotNull Identifier getTextureLocation(@NotNull ArrowRenderState state) {
		return URCHIN_DART_LOCATION;
	}

	@Override
	public @NotNull ArrowRenderState createRenderState() {
		return new ArrowRenderState();
	}
}