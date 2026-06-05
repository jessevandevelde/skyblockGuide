package com.example.skyblockguide.client;

import com.example.skyblockguide.SkyblockGuideMod;
import com.mojang.brigadier.Command;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.command.v2.ClientCommandManager;
import net.fabricmc.fabric.api.client.command.v2.ClientCommandRegistrationCallback;
import net.minecraft.client.MinecraftClient;

public class SkyblockGuideClient implements ClientModInitializer {
    @Override
    public void onInitializeClient() {
        SkyblockGuideMod.LOGGER.info("Skyblock Guide Mod client loaded.");

        ClientCommandRegistrationCallback.EVENT.register((dispatcher, registryAccess) -> dispatcher.register(
                ClientCommandManager.literal("sbg").executes(context -> {
                    MinecraftClient.getInstance().execute(() -> MinecraftClient.getInstance().setScreen(new SkyblockGuideScreen()));
                    return Command.SINGLE_SUCCESS;
                })
        ));
    }
}
