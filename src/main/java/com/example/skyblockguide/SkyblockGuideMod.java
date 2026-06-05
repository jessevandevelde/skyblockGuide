package com.example.skyblockguide;

import net.fabricmc.api.ModInitializer;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class SkyblockGuideMod implements ModInitializer {
    public static final String MOD_ID = "skyblock_guide_mod";
    public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

    @Override
    public void onInitialize() {
        LOGGER.info("Skyblock Guide Mod loaded.");
    }
}
