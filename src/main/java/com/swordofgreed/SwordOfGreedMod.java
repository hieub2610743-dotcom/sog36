package com.swordofgreed;

import com.swordofgreed.item.ModItems;
import com.swordofgreed.registry.ModParticles;
import net.fabricmc.api.ModInitializer;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class SwordOfGreedMod implements ModInitializer {
    public static final String MOD_ID = "swordofgreed";
    public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

    @Override
    public void onInitialize() {
        ModParticles.registerParticles();
        ModItems.registerModItems();
        LOGGER.info("Mod Bao Kiem Tham Lam da san sang!");
    }
}
