package net.brdle.collectorsreap.client.renderer;

import net.brdle.collectorsreap.Util;
import net.brdle.collectorsreap.client.model.UrchinModel;
import net.brdle.collectorsreap.common.entity.Urchin;
import net.minecraft.client.renderer.entity.state.LivingEntityRenderState;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.resources.Identifier;
import org.jetbrains.annotations.NotNull;

public class UrchinRenderer extends MobRenderer<Urchin, LivingEntityRenderState, UrchinModel> {
	public static final ModelLayerLocation LAYER_LOCATION = new ModelLayerLocation(Util.cr("urchin"), "main");
	private static final Identifier TEXTURE = Util.cr("textures/entity/urchin/urchin.png");

	public UrchinRenderer(EntityRendererProvider.Context manager) {
		super(manager, new UrchinModel(manager.bakeLayer(LAYER_LOCATION)), 0.4F);
	}

	@Override
	public @NotNull LivingEntityRenderState createRenderState() {
		return new LivingEntityRenderState();
	}

	@Override
	public @NotNull Identifier getTextureLocation(@NotNull LivingEntityRenderState state) {
		return TEXTURE;
	}

}