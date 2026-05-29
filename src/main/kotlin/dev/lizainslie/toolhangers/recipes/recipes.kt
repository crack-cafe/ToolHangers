package dev.lizainslie.toolhangers.recipes

import io.github.ayfri.kore.DataPack
import io.github.ayfri.kore.features.recipes.recipes

fun DataPack.defineRecipes() {
    recipes {
        verticalToolHangerRecipe()
        horizontalToolHangerRecipes()
    }
}