package dev.lizainslie.toolhangers.constants

import dev.lizainslie.toolhangers.items.horizontalToolHangerItem
import dev.lizainslie.toolhangers.items.verticalToolHangerItem
import io.github.ayfri.kore.DataPack
import io.github.ayfri.kore.arguments.types.resources.tagged.ItemTagArgument
import io.github.ayfri.kore.features.tags.entityTypeTag
import io.github.ayfri.kore.features.tags.itemTag
import io.github.ayfri.kore.generated.arguments.tagged.EntityTypeTagArgument

object ToolHangersTags {
    lateinit var TOOL_HANGER_ITEMS: ItemTagArgument

    lateinit var TOOL_HANGER: EntityTypeTagArgument
    lateinit var TOOL_HANGER_VERTICAL: EntityTypeTagArgument
    lateinit var TOOL_HANGER_HORIZONTAL: EntityTypeTagArgument
    lateinit var TOOL_HANGER_ROOT: EntityTypeTagArgument
    lateinit var TOOL_HANGER_TOOL: EntityTypeTagArgument
}

fun DataPack.defineTags() {
    ToolHangersTags.TOOL_HANGER_ITEMS = itemTag("tool_hanger_items") {
        add(verticalToolHangerItem)
        add(horizontalToolHangerItem)
    }

    ToolHangersTags.TOOL_HANGER = entityTypeTag("tool_hanger") {}
    ToolHangersTags.TOOL_HANGER_VERTICAL = entityTypeTag("tool_hanger_vertical") {}
    ToolHangersTags.TOOL_HANGER_HORIZONTAL = entityTypeTag("tool_hanger_horizontal") {}
    ToolHangersTags.TOOL_HANGER_ROOT = entityTypeTag("tool_hanger_root") {}
    ToolHangersTags.TOOL_HANGER_TOOL = entityTypeTag("tool_hanger_tool") {}
}