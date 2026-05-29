package dev.lizainslie.toolhangers.component

import kotlinx.serialization.Serializable

@Serializable
enum class ToolHangerOrientation {
    VERTICAL,
    HORIZONTAL
    ;

    companion object {
        operator fun get(name: String) = entries.find {
            it.name.equals(name, true)
        }
            // this will catch us at compile time & fail if we use an invalid orientation
            ?: throw IllegalArgumentException("Unknown ToolHangerOrientation: $name")
    }
}