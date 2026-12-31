package io.github.resmstudios.modpublisher.modrinth;

import io.github.resmstudios.modpublisher.core.PublisherConfig;
import org.gradle.api.Action;
import org.gradle.api.provider.Property;
import org.gradle.api.tasks.Input;
import org.gradle.api.tasks.Nested;

public abstract class ModrinthConfig extends PublisherConfig {
    @Input
    public abstract Property<Boolean> getFeatured();

    @Input
    public abstract Property<String> getStatus();

    @Nested
    public abstract ModrinthDependencies getDependencies();

    public void dependencies(Action<? super ModrinthDependencies> action) {
        action.execute(getDependencies());
    }
}
