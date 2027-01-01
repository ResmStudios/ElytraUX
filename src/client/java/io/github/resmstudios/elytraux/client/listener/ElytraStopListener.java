package io.github.resmstudios.elytraux.client.listener;

import net.minecraft.client.KeyMapping;
import net.minecraft.client.Minecraft;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.network.protocol.game.ServerboundPlayerCommandPacket;
import org.jspecify.annotations.NonNull;

public final class ElytraStopListener {
    private static int flyingTime = 0;
    private static final int STOP_PROTECTION_TICKS = 3;

    public static void onListener(@NonNull Minecraft client) {
        LocalPlayer player = client.player;
        if (player == null) {
            flyingTime = 0;
            return;
        }

        KeyMapping keyJump = client.options.keyJump;

        boolean isPlayerFlying = player.isFallFlying();

        while (keyJump.consumeClick() && flyingTime > STOP_PROTECTION_TICKS) {
            player.stopFallFlying();
            player.connection.send(
                    new ServerboundPlayerCommandPacket(
                            player,
                            ServerboundPlayerCommandPacket.Action.START_FALL_FLYING
                    )
            );
        }

        countFlyingTime(isPlayerFlying, keyJump);
    }

    private static void countFlyingTime(boolean isPlayerFlying, KeyMapping keyJump) {
        if (isPlayerFlying && !keyJump.isDown()) flyingTime = (flyingTime + 1) % 1000;
        else flyingTime = 0;
    }
}
