package com.swordofgreed.registry;

import com.swordofgreed.SwordOfGreedMod;
import net.fabricmc.fabric.api.particle.v1.FabricParticleTypes;
import net.minecraft.particle.DefaultParticleType;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.util.Identifier;

public class ModParticles {
    public static final DefaultParticleType GOLD_EMERALD_SPARKLE = FabricParticleTypes.simple();

    public static void registerParticles() {
        Registry.register(
            Registries.PARTICLE_TYPE,
            new Identifier(SwordOfGreedMod.MOD_ID, "gold_emerald_sparkle"),
            GOLD_EMERALD_SPARKLE
        );
    }
}
