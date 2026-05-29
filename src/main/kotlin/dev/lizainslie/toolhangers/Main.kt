import io.github.ayfri.kore.commands.say
import io.github.ayfri.kore.dataPack
import io.github.ayfri.kore.functions.function
import kotlinx.io.files.Path
import kotlinx.io.files.SystemFileSystem

import dev.lizainslie.toolhangers.recipes.defineRecipes

const val outputPathFolder = "./out"

fun main() {
	val myDatapack = dataPack("tool_hangers") {
		path = Path(outputPathFolder)
		SystemFileSystem.createDirectories(path)

		recipes {
			craftingShaped("vertical_tool_rack") {
				pattern(
					"T",
					"A",
				)
				keys {
					"T" to "tripwire_hook"
					"A" to "armor_stand"
				}
			}
			
			craftingShaped("vertical_tool_rack") {
				pattern(
					"T",
					"A",
				)
				keys {
					"T" to "tripwire_hook"
					"A" to "armor_stand"
				}
			}
		}
	}

	myDatapack.generateZip()
}
