package net.brdle.collectorsreap.client.particle;

import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.particle.*;
import net.minecraft.core.particles.SimpleParticleType;
import net.minecraft.util.RandomSource;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public class SurgeParticle extends SingleQuadParticle {
	private final SpriteSet sprites;

	SurgeParticle(ClientLevel level, double x, double y, double z, SpriteSet sprites) {
		super(level, x, y, z, sprites.first());
		this.hasPhysics = false;
		this.gravity = 0F;
		this.friction = 1F;
		this.sprites = sprites;
		this.lifetime = 7;
		this.setSpriteFromAge(sprites);
	}

	public void tick() {
		super.tick();
		this.setSpriteFromAge(this.sprites);
	}

	@Override
	protected @NotNull SingleQuadParticle.Layer getLayer() {
		return SingleQuadParticle.Layer.OPAQUE;
	}

	public static class Provider implements ParticleProvider<SimpleParticleType> {
		private final SpriteSet sprites;

		public Provider(SpriteSet sprites) {
			this.sprites = sprites;
		}

		@Override
		public @Nullable Particle createParticle(@NotNull SimpleParticleType type, @NotNull ClientLevel level, double x, double y, double z, double xSpeed, double ySpeed, double zSpeed, @NotNull RandomSource random) {
			return new SurgeParticle(level, x, y, z, this.sprites);
		}
	}
}