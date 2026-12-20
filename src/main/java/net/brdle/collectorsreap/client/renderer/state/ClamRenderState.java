package net.brdle.collectorsreap.client.renderer.state;

import net.minecraft.client.renderer.entity.state.LivingEntityRenderState;
import net.minecraft.world.entity.AnimationState;

public class ClamRenderState extends LivingEntityRenderState {
	public final AnimationState openAnimationState = new AnimationState();
	public int variant;
}
