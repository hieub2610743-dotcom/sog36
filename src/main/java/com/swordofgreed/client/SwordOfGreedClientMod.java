package com.swordofgreed.client;

import com.swordofgreed.client.particle.GoldEmeraldSparkleParticle;
import com.swordofgreed.registry.ModParticles;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.particle.v1.ParticleFactoryRegistry;

public class SwordOfGreedClientMod implements ClientModInitializer {
    @Override
    public void onInitializeClient() {
        ParticleFactoryRegistry.getInstance().register(
            ModParticles.GOLD_EMERALD_SPARKLE,
            GoldEmeraldSparkleParticle.Factory::new
        );
    }
}
