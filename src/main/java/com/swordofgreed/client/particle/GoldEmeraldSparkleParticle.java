package com.swordofgreed.client.particle;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.particle.*;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.particle.DefaultParticleType;

@Environment(EnvType.CLIENT)
public class GoldEmeraldSparkleParticle extends SpriteBillboardParticle {
    private final SpriteProvider spriteProvider;

    protected GoldEmeraldSparkleParticle(ClientWorld world, double x, double y, double z,
                                         double velocityX, double velocityY, double velocityZ,
                                         SpriteProvider spriteProvider) {
        super(world, x, y, z, velocityX, velocityY, velocityZ);
        this.spriteProvider = spriteProvider;
        this.velocityX = velocityX;
        this.velocityY = velocityY;
        this.velocityZ = velocityZ;
        this.scale *= 0.8f + random.nextFloat() * 0.4f;
        this.maxAge = 20 + random.nextInt(15);
        this.setSpriteForAge(spriteProvider);

        // Ngau nhien mau Vang (#FFD700) hoac Ngoc luc bao (#50C878)
        if (random.nextBoolean()) {
            this.setColor(1.0f, 0.84f, 0.0f);
        } else {
            this.setColor(0.31f, 0.78f, 0.47f);
        }
    }

    @Override
    public void tick() {
        super.tick();
        this.setSpriteForAge(this.spriteProvider);
        if (this.age > this.maxAge / 2) {
            this.setAlpha(1.0f - ((float) (this.age - this.maxAge / 2) / (this.maxAge / 2)));
        }
    }

    @Override
    public ParticleTextureSheet getType() {
        return ParticleTextureSheet.PARTICLE_SHEET_TRANSLUCENT;
    }

    @Override
    protected int getBrightness(float tint) {
        return 15728880; // Full bright (emissive)
    }

    @Environment(EnvType.CLIENT)
    public static class Factory implements ParticleFactory<DefaultParticleType> {
        private final SpriteProvider spriteProvider;

        public Factory(SpriteProvider spriteProvider) {
            this.spriteProvider = spriteProvider;
        }

        @Override
        public Particle createParticle(DefaultParticleType type, ClientWorld world,
                                       double x, double y, double z,
                                       double velocityX, double velocityY, double velocityZ) {
            return new GoldEmeraldSparkleParticle(world, x, y, z, velocityX, velocityY, velocityZ, this.spriteProvider);
        }
    }
}
