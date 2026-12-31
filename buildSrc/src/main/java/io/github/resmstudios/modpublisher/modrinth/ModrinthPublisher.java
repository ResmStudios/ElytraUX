package io.github.resmstudios.modpublisher.modrinth;

import io.github.resmstudios.modpublisher.core.AbstractPublisher;
import io.github.resmstudios.modpublisher.modrinth.payload.ModrinthPayload;

import java.io.File;

public class ModrinthPublisher extends AbstractPublisher {
    private static final String UPLOAD_URL =
            "https://api.modrinth.com/v2/version";

    private final String token;

    public ModrinthPublisher(String token) {
        this.token = token;
    }

    public void publish(ModrinthPayload payload, File modJar) {
        upload(
                "Modrinth", UPLOAD_URL,
                "Authorization", token,
                "data", payload, modJar
        );
    }
}
