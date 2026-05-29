package dev.lizainslie.toolhangers.recipes

import dev.lizainslie.toolhangers.items.verticalToolHangerItem
import io.github.ayfri.kore.features.recipes.Recipes
import io.github.ayfri.kore.features.recipes.types.craftingShaped
import io.github.ayfri.kore.features.recipes.types.keys
import io.github.ayfri.kore.features.recipes.types.pattern
import io.github.ayfri.kore.features.recipes.types.result
import io.github.ayfri.kore.generated.Items

fun Recipes.verticalToolHangerRecipe() {
    craftingShaped("vertical_tool_hanger") {
        pattern(
            "T",
            "A",
        )
        keys {
            "T" to Items.TRIPWIRE_HOOK
            "A" to Items.ARMOR_STAND
        }

        result(verticalToolHangerItem)
    }
}