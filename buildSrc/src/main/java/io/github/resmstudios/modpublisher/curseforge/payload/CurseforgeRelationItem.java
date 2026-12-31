package io.github.resmstudios.modpublisher.curseforge.payload;

import com.google.gson.annotations.SerializedName;

public record CurseforgeRelationItem(
        @SerializedName("slug") String slug,
        @SerializedName("type") String type
) {
}
