package net.brdle.collectorsreap.client.model;

import net.brdle.collectorsreap.client.animation.ClamAnimation;
import net.brdle.collectorsreap.client.renderer.state.ClamRenderState;
import net.minecraft.client.animation.KeyframeAnimation;
import net.minecraft.client.model.EntityModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;
import org.jetbrains.annotations.NotNull;

public class ClamModel extends EntityModel<ClamRenderState> {
	private final KeyframeAnimation idleAnimation;

	public ClamModel(ModelPart root) {
		super(root);
		this.idleAnimation = ClamAnimation.CLAM_IDLE.bake(root);
	}

	public static LayerDefinition createBodyLayer() {
		MeshDefinition meshdefinition = new MeshDefinition();
		PartDefinition partdefinition = meshdefinition.getRoot();
		PartDefinition Main = partdefinition.addOrReplaceChild("Main", CubeListBuilder.create(), PartPose.offset(0F, 24F, 0F));
		PartDefinition Top = Main.addOrReplaceChild("Top", CubeListBuilder.create().texOffs(0, 13).addBox(-5F, -1F, -8F, 10F, 3F, 10F, new CubeDeformation(0F))
			.texOffs(24, 28).addBox(-4F, -3F, -7F, 8F, 2F, 8F, new CubeDeformation(0.1F)), PartPose.offset(0F, -6F, 2F));
		PartDefinition Hinge = Main.addOrReplaceChild("Hinge", CubeListBuilder.create().texOffs(30, 4).addBox(-4F, -5F, 4F, 8F, 2F, 1F, new CubeDeformation(0.1F))
			.texOffs(30, 0).addBox(-5F, -5F, 5F, 10F, 2F, 2F, new CubeDeformation(0F)), PartPose.offset(0F, 0F, 0F));
		PartDefinition Bottom = Main.addOrReplaceChild("Bottom", CubeListBuilder.create().texOffs(0, 26).addBox(-4F, -2F, -5F, 8F, 2F, 8F, new CubeDeformation(0.1F))
			.texOffs(0, 0).addBox(-5F, -5F, -6F, 10F, 3F, 10F, new CubeDeformation(0F)), PartPose.offset(0F, 0F, 0F));
		return LayerDefinition.create(meshdefinition, 64, 64);
	}

	@Override
	public void setupAnim(@NotNull ClamRenderState state) {
		super.setupAnim(state);
		this.idleAnimation.apply(state.openAnimationState, state.ageInTicks);
	}
}