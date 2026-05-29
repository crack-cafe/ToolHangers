package dev.lizainslie.toolhangers

import dev.lizainslie.toolhangers.constants.defineTags
import dev.lizainslie.toolhangers.predicates.definePlacementPredicates
import io.github.ayfri.kore.dataPack
import kotlinx.io.files.Path
import kotlinx.io.files.SystemFileSystem

import dev.lizainslie.toolhangers.recipes.defineRecipes

const val outputPathFolder = "./out"

fun main() {
	val myDatapack = dataPack("tool_hangers") {
		path = Path(outputPathFolder)
		SystemFileSystem.createDirectories(path)

		defineTags()
		defineRecipes()
		definePlacementPredicates()
	}

	myDatapack.generateZip()
}
