package dev.lizainslie.toolhangers.predicates

import dev.lizainslie.toolhangers.items.horizontalToolHangerItem
import dev.lizainslie.toolhangers.items.verticalToolHangerItem
import io.github.ayfri.kore.DataPack
import io.github.ayfri.kore.arguments.WEAPON
import io.github.ayfri.kore.features.predicates.conditions.entityProperties
import io.github.ayfri.kore.features.predicates.predicate
import io.github.ayfri.kore.features.predicates.sub.itemStack
import io.github.ayfri.kore.features.predicates.sub.slots
import io.github.ayfri.kore.features.worldgen.blockpredicate.anyOf

fun DataPack.definePlacementPredicates() {
    ToolHangersPredicates.HOLDING_VERTICAL_TOOL_HANGER = predicate("holding_vertical_tool_hanger") {
        entityProperties {
            anyOf {
                slots {
                    this[WEAPON.MAINHAND] = itemStack(verticalToolHangerItem)
                }

                slots {
                    this[WEAPON.OFFHAND] = itemStack(verticalToolHangerItem)
                }
            }
        }
    }

    ToolHangersPredicates.HOLDING_HORIZONTAL_TOOL_HANGER = predicate("holding_horizontal_tool_hanger") {
        entityProperties {
            anyOf {
                slots {
                    this[WEAPON.MAINHAND] = itemStack(horizontalToolHangerItem)
                }

                slots {
                    this[WEAPON.OFFHAND] = itemStack(horizontalToolHangerItem)
                }
            }
        }
    }
}