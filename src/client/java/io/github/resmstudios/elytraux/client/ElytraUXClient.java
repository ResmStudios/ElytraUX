package io.github.resmstudios.elytraux.client;

import io.github.resmstudios.elytraux.Constants;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.minecraft.client.KeyMapping;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.network.protocol.game.ServerboundPlayerCommandPacket;

@Environment(EnvType.CLIENT)
public class ElytraUXClient implements ClientModInitializer {
    private int flyingTime = 0;
    private static final int STOP_PROTECTION_TICKS = 3;

    @Override
    public void onInitializeClient() {
        Constants.LOGGER.info(Constants.MOD_NAME + " client initialized!");

        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            LocalPlayer player = client.player;
            if (player == null) {
                flyingTime = 0;
                return;
            }

            KeyMapping keyJump = client.options.keyJump;

            boolean isPlayerFlying = player.isFallFlying();

            while (keyJump.consumeClick() && flyingTime > STOP_PROTECTION_TICKS) {
                if (!isPlayerFlying) continue;

                player.stopFallFlying();
                player.connection.send(new ServerboundPlayerCommandPacket(
                        player,
                        ServerboundPlayerCommandPacket.Action.START_FALL_FLYING
                ));
            }

            countFlyingTime(isPlayerFlying, keyJump);
        });
    }

    private void countFlyingTime(boolean isPlayerFlying, KeyMapping keyJump) {
        if (isPlayerFlying && !keyJump.isDown()) flyingTime = (flyingTime + 1) % 1000;
        else flyingTime = 0;
    }
}
