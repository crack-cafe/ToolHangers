package dev.lizainslie.toolhangers.recipes

import dev.lizainslie.toolhangers.items.horizontalToolHangerItem
import io.github.ayfri.kore.features.recipes.Recipes
import io.github.ayfri.kore.features.recipes.types.craftingShaped
import io.github.ayfri.kore.features.recipes.types.keys
import io.github.ayfri.kore.features.recipes.types.pattern
import io.github.ayfri.kore.features.recipes.types.result
import io.github.ayfri.kore.generated.Items
import io.github.ayfri.kore.generated.Tags

fun Recipes.horizontalToolHangerRecipes() {
    craftingShaped("hoe_tool_hanger") {
        pattern("HAH")
        keys {
            "H" to Tags.Item.HOES
            "A" to Items.ARMOR_STAND
        }
        result(horizontalToolHangerItem)
    }
}