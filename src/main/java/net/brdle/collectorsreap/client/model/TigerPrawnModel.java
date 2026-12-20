package net.brdle.collectorsreap.client.model;

import net.brdle.collectorsreap.client.animation.TigerPrawnAnimation;
import net.brdle.collectorsreap.client.renderer.state.SwimmingRenderState;
import net.minecraft.client.animation.KeyframeAnimation;
import net.minecraft.client.model.EntityModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;
import org.jetbrains.annotations.NotNull;

public class TigerPrawnModel extends EntityModel<SwimmingRenderState> {
	private final KeyframeAnimation swimAnimation;
	private final KeyframeAnimation drownAnimation;

	public TigerPrawnModel(ModelPart root) {
		super(root);
		this.swimAnimation = TigerPrawnAnimation.MODEL_SWIM.bake(root);
		this.drownAnimation = TigerPrawnAnimation.MODEL_DROWN.bake(root);
	}

	@SuppressWarnings("unused")
	public static LayerDefinition createBodyLayer() {
		MeshDefinition meshdefinition = new MeshDefinition();
		PartDefinition root = meshdefinition.getRoot();
		PartDefinition body = root.addOrReplaceChild("Whole", CubeListBuilder.create().texOffs(0, 0).addBox(0F, -1F, -14F, 0F, 3F, 2F, new CubeDeformation(0F)).texOffs(0, 8).addBox(-2F, -1F, -12F, 4F, 4F, 9F, new CubeDeformation(0F)), PartPose.offset(0F, 19F, 1F));
		PartDefinition bone = body.addOrReplaceChild("bone", CubeListBuilder.create().texOffs(0, 0).addBox(-5F, 0F, -2F, 10F, 0F, 17F, new CubeDeformation(0F)), PartPose.offsetAndRotation(0F, 0F, -12F, -0.0873F, 0F, 0F));
		PartDefinition FrontLegs = body.addOrReplaceChild("FrontLegs", CubeListBuilder.create().texOffs(16, 20).addBox(-1.5F, 0F, -3F, 0F, 3F, 7F, new CubeDeformation(0F)).texOffs(11, 14).addBox(1.5F, 0F, -3F, 0F, 3F, 7F, new CubeDeformation(0F)), PartPose.offset(0F, 3F, -8F));
		PartDefinition Tail1 = body.addOrReplaceChild("Tail1", CubeListBuilder.create().texOffs(19, 17).addBox(-1.5F, 0F, 0F, 3F, 3F, 7F, new CubeDeformation(0F)), PartPose.offsetAndRotation(0F, -1F, -3F, -0.1309F, 0F, 0F));
		PartDefinition SmallLegs = Tail1.addOrReplaceChild("SmallLegs", CubeListBuilder.create().texOffs(0, 24).addBox(-1F, 0F, -2F, 0F, 2F, 5F, new CubeDeformation(0F)).texOffs(0, 0).addBox(-3F, 0F, -2F, 0F, 2F, 5F, new CubeDeformation(0F)), PartPose.offset(2F, 3F, 3F));
		PartDefinition Tail2 = Tail1.addOrReplaceChild("Tail2", CubeListBuilder.create().texOffs(0, 21).addBox(-1.5F, 0F, 0F, 3F, 3F, 5F, new CubeDeformation(-0.001F)), PartPose.offsetAndRotation(0F, 0F, 7F, -0.3054F, 0F, 0F));
		PartDefinition TailTip = Tail2.addOrReplaceChild("TailTip", CubeListBuilder.create().texOffs(0, 4).addBox(0F, -1F, 0F, 0F, 2F, 3F, new CubeDeformation(0F)).texOffs(0, 0).addBox(-3F, 0F, 0F, 6F, 0F, 4F, new CubeDeformation(0F)), PartPose.offset(0F, 2F, 5F));
		return LayerDefinition.create(meshdefinition, 64, 64);
	}

	@Override
	public void setupAnim(@NotNull SwimmingRenderState state) {
		super.setupAnim(state);
		this.swimAnimation.apply(state.swimAnimationState, state.ageInTicks);
		this.drownAnimation.apply(state.drownAnimationState, state.ageInTicks);
	}
}