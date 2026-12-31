package io.github.resmstudios.elytraux.client;

import io.github.resmstudios.elytraux.Constants;
import io.github.resmstudios.elytraux.client.listener.ElytraStopListener;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;

@Environment(EnvType.CLIENT)
public class ElytraUXClient implements ClientModInitializer {
    @Override
    public void onInitializeClient() {
        Constants.LOGGER.info(Constants.MOD_NAME + " client initialized!");

        ClientTickEvents.END_CLIENT_TICK.register(ElytraStopListener::onListener);
    }
}
