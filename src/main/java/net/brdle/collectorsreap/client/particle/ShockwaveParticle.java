package net.brdle.collectorsreap.client.particle;

import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.particle.HugeExplosionParticle;
import net.minecraft.client.particle.Particle;
import net.minecraft.client.particle.ParticleProvider;
import net.minecraft.client.particle.SpriteSet;
import net.minecraft.core.particles.SimpleParticleType;
import net.minecraft.util.RandomSource;
import org.jetbrains.annotations.NotNull;

public class ShockwaveParticle extends HugeExplosionParticle {
	ShockwaveParticle(ClientLevel pLevel, double pX, double pY, double pZ, double pQuadSizeMultiplier, SpriteSet pSprites) {
		super(pLevel, pX, pY, pZ, pQuadSizeMultiplier, pSprites);
		this.lifetime = 12;
		this.quadSize = 3F;
		this.setSpriteFromAge(pSprites);
	}

	public static class Provider implements ParticleProvider<SimpleParticleType> {
		private final SpriteSet sprite;

		public Provider(SpriteSet pSprites) {
			this.sprite = pSprites;
		}

		public Particle createParticle(@NotNull SimpleParticleType pType, @NotNull ClientLevel pLevel, double pX, double pY, double pZ, double pXSpeed, double pYSpeed, double pZSpeed, @NotNull RandomSource random) {
			ShockwaveParticle acid = new ShockwaveParticle(pLevel, pX, pY, pZ, pXSpeed, this.sprite);
			acid.setSprite(this.sprite.get(random));
			return acid;
		}
	}
}