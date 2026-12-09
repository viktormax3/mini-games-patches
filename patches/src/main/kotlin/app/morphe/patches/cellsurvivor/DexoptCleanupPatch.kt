package app.morphe.patches.cellsurvivor

import app.morphe.patches.cellsurvivor.Constants.COMPATIBILITY_CELL_SURVIVOR
import app.morphe.patcher.patch.deleteResource
import app.morphe.patcher.patch.patch

@Suppress("unused")
val dexoptCleanupPatch =
    patch(
        name = "Cleanup Dexopt Profiles",
        description = "Removes baseline.prof to prevent ART installation checksum mismatch warnings.",
    ) {
        compatibleWith(COMPATIBILITY_CELL_SURVIVOR)

        execute {
            try {
                deleteResource("assets/dexopt/baseline.prof")
                deleteResource("assets/dexopt/baseline.profm")
            } catch (_: Exception) {
            }
        }
    }
