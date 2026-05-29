package dev.lizainslie.toolhangers.functions.place.internal

import dev.lizainslie.toolhangers.component.ToolHangerOrientation
import io.github.ayfri.kore.DataPack
import io.github.ayfri.kore.arguments.types.resources.FunctionArgument
import io.github.ayfri.kore.commands.function
import io.github.ayfri.kore.functions.Function
import io.github.ayfri.kore.functions.FunctionWithMacros
import io.github.ayfri.kore.functions.Macros
import io.github.ayfri.kore.functions.function
import io.github.ayfri.kore.functions.getValue
import io.github.ayfri.kore.utils.nbt
import io.github.ayfri.kore.utils.set

internal object InternalPlacementFunctions {
    lateinit var TRY_PLACE: FunctionWithMacros<TryPlaceMacros>
}

class TryPlaceMacros : Macros() {
    val orientation by "orientation"
}

fun DataPack.createInternalPlacementFunctions() {
    InternalPlacementFunctions.TRY_PLACE = function("place/internal/try_place", ::TryPlaceMacros) {
        comment("=== Tool Hanger Placement ===")

        val orientation = ToolHangerOrientation[macros.orientation]

        // Step 1: Raycast from player's eyes to find the block face
        comment("Raycast to detect clicked face and position")
        // We'll build this next

        // Step 2: Validate that we hit a side face (not top or bottom)
        comment("Reject if player clicked top or bottom face")
        // execute if block ~ ~ ~ #... unless ... run return fail

        // Step 3: Calculate summon position + rotation based on face
        comment("Calculate offset position and rotation for wall mounting")
        // This will depend on which face was hit (north/south/east/west)

        // Step 4: Summon the root marker entity
        comment("Summon root marker with tags and initial data")
        // summon marker ~ ~ ~ {Tags:["tool_hanger_root", ...], data:{tool_hanger:{variant:"..."}}}

        // Step 5: Summon interaction entity as child
        comment("Summon interaction entity (click target)")
        // Position it slightly in front of the marker or as passenger

        comment("Placement successful")
        // Play armor stand place sound here later
    }
}

fun Function.tryPlaceHanger(orientation: ToolHangerOrientation) {
    function(InternalPlacementFunctions.TRY_PLACE, nbt {
        this["orientation"] = orientation.toString()
    })
}