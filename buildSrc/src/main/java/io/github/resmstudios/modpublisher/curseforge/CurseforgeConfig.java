package io.github.resmstudios.modpublisher.curseforge;

import io.github.resmstudios.modpublisher.core.PublisherConfig;
import org.gradle.api.Action;
import org.gradle.api.provider.Property;
import org.gradle.api.tasks.Input;
import org.gradle.api.tasks.Nested;

public abstract class CurseforgeConfig extends PublisherConfig {
    @Input
    public abstract Property<String> getChangelogType();

    @Input
    public abstract Property<Boolean> getManualRelease();

    @Nested
    public abstract CurseforgeDependencies getDependencies();

    public void dependencies(Action<? super CurseforgeDependencies> action) {
        action.execute(getDependencies());
    }
}
