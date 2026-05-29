package dev.lizainslie.toolhangers.component

import io.github.ayfri.kore.arguments.components.ComponentsScope
import kotlinx.serialization.Serializable

@Serializable
data class ToolHangerItemComponent(
    val orientation: ToolHangerOrientation,
)

fun ComponentsScope.toolHanger(orientation: ToolHangerOrientation) {
    this["tool_hanger"]
}