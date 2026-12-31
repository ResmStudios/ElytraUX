package io.github.resmstudios.modpublisher.curseforge.payload;

import com.google.gson.annotations.SerializedName;

import java.util.List;

public record CurseforgeRelations(
        @SerializedName("projects") List<CurseforgeRelationItem> projects
) {
}
