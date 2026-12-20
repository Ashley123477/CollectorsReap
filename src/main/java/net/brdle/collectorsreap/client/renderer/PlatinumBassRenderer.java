package net.brdle.collectorsreap.client.renderer;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.math.Axis;
import net.brdle.collectorsreap.Util;
import net.brdle.collectorsreap.client.model.PlatinumBassModel;
import net.brdle.collectorsreap.common.entity.PlatinumBass;
import net.brdle.collectorsreap.client.renderer.state.SwimmingRenderState;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.resources.Identifier;
import net.minecraft.util.Mth;
import org.jetbrains.annotations.NotNull;

public class PlatinumBassRenderer extends MobRenderer<PlatinumBass, SwimmingRenderState, PlatinumBassModel> {
	private static final String resource = "platinum_bass";
	public static final ModelLayerLocation LAYER_LOCATION = new ModelLayerLocation(Util.cr(resource), "main");
	private static final Identifier TEXTURE = Util.cr("textures/entity/" + resource + "/" + resource + ".png");

	public PlatinumBassRenderer(EntityRendererProvider.Context manager) {
		super(manager, new PlatinumBassModel(manager.bakeLayer(LAYER_LOCATION)), 0.8F);
	}

	@Override
	public @NotNull SwimmingRenderState createRenderState() {
		return new SwimmingRenderState();
	}

	@Override
	public void extractRenderState(@NotNull PlatinumBass entity, @NotNull SwimmingRenderState state, float partialTicks) {
		super.extractRenderState(entity, state, partialTicks);
		state.swimAnimationState.copyFrom(entity.swimAnimationState);
		state.drownAnimationState.copyFrom(entity.drownAnimationState);
	}

	@Override
	public @NotNull Identifier getTextureLocation(@NotNull SwimmingRenderState state) {
		return TEXTURE;
	}

	@Override
	protected void setupRotations(@NotNull SwimmingRenderState state, @NotNull PoseStack stack, float bodyRot, float scale) {
		super.setupRotations(state, stack, bodyRot, scale);
		float f = 4.3F * Mth.sin(0.6F * state.ageInTicks);
		stack.mulPose(Axis.YP.rotationDegrees(f));
		if (!state.isInWater) {
			stack.translate(0.1D, 0.1D, -0.1D);
			stack.mulPose(Axis.ZP.rotationDegrees(90F));
		}
	}
}