package net.brdle.collectorsreap.client.renderer.state;

import net.minecraft.client.renderer.entity.state.LivingEntityRenderState;
import net.minecraft.world.entity.AnimationState;

// Platinum bass and tiger prawn
public class SwimmingRenderState extends LivingEntityRenderState {
	public final AnimationState swimAnimationState = new AnimationState();
	public final AnimationState drownAnimationState = new AnimationState();
}
