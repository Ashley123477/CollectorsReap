package net.brdle.collectorsreap.client.renderer;

import net.brdle.collectorsreap.Util;
import net.brdle.collectorsreap.client.model.ChieftainCrabModel;
import net.brdle.collectorsreap.common.entity.ChieftainCrab;
import net.brdle.collectorsreap.client.renderer.state.ChieftainCrabRenderState;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.resources.Identifier;
import org.jetbrains.annotations.NotNull;

public class ChieftainCrabRenderer extends MobRenderer<ChieftainCrab, ChieftainCrabRenderState, ChieftainCrabModel> {
	private static final String resource = "chieftain_crab";
	public static final ModelLayerLocation LAYER_LOCATION = new ModelLayerLocation(Util.cr(resource), "main");
	private static final Identifier TEXTURE = Util.cr("textures/entity/" + resource + "/" + resource + ".png");

	public ChieftainCrabRenderer(EntityRendererProvider.Context manager) {
		super(manager, new ChieftainCrabModel(manager.bakeLayer(LAYER_LOCATION)), 0.4F);
	}

	@Override
	public @NotNull ChieftainCrabRenderState createRenderState() {
		return new ChieftainCrabRenderState();
	}

	@Override
	public void extractRenderState(@NotNull ChieftainCrab entity, @NotNull ChieftainCrabRenderState state, float partialTicks) {
		super.extractRenderState(entity, state, partialTicks);
		state.idleAnimationState.copyFrom(entity.idleAnimationState);
		state.movingAnimationState.copyFrom(entity.movingAnimationState);
	}

	@Override
	public @NotNull Identifier getTextureLocation(@NotNull ChieftainCrabRenderState state) {
		return TEXTURE;
	}

}