package net.brdle.collectorsreap.client.renderer;

import net.brdle.collectorsreap.CollectorsReap;
import net.brdle.collectorsreap.Util;
import net.brdle.collectorsreap.client.model.ClamModel;
import net.brdle.collectorsreap.common.entity.Clam;
import net.minecraft.client.Minecraft;
import net.brdle.collectorsreap.client.renderer.state.ClamRenderState;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.resources.Identifier;
import org.jetbrains.annotations.NotNull;

public class ClamRenderer extends MobRenderer<Clam, ClamRenderState, ClamModel> {
	private static final String resource = "clam";
	public static final ModelLayerLocation LAYER_LOCATION = new ModelLayerLocation(Util.cr(resource), "main");
	private static final Identifier[] TEXTURES = new Identifier[Clam.VARIANTS];

	public ClamRenderer(EntityRendererProvider.Context manager) {
		super(manager, new ClamModel(manager.bakeLayer(LAYER_LOCATION)), 0.4F);
	}

	@Override
	public @NotNull ClamRenderState createRenderState() {
		return new ClamRenderState();
	}

	@Override
	public void extractRenderState(@NotNull Clam entity, @NotNull ClamRenderState state, float partialTicks) {
		super.extractRenderState(entity, state, partialTicks);
		state.openAnimationState.copyFrom(entity.openAnimationState);
		state.variant = entity.getVariant();
	}

	@Override
	public @NotNull Identifier getTextureLocation(@NotNull ClamRenderState state) {
		int variant = state.variant;
		if (TEXTURES[variant] == null) {
			Identifier loc = Util.rl(CollectorsReap.MODID, "textures/entity/clam/clam_" + variant + ".png");
			if (!Minecraft.getInstance().getResourceManager().getResource(loc).isPresent()) {
				loc = Identifier.fromNamespaceAndPath(CollectorsReap.MODID, "textures/entity/clam/clam_0.png");
			}
			return TEXTURES[variant] = loc;
		}
		return TEXTURES[variant];
	}
}