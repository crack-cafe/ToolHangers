package dev.lizainslie.toolhangers.advancements.place

import dev.lizainslie.toolhangers.predicates.ToolHangersPredicates
import io.github.ayfri.kore.DataPack
import io.github.ayfri.kore.features.advancements.advancement
import io.github.ayfri.kore.features.advancements.criteria
import io.github.ayfri.kore.features.advancements.display
import io.github.ayfri.kore.features.advancements.function
import io.github.ayfri.kore.features.advancements.rewards
import io.github.ayfri.kore.features.advancements.triggers.itemUsedOnBlock
import io.github.ayfri.kore.features.predicates.conditions.reference
import io.github.ayfri.kore.features.predicates.predicate
import io.github.ayfri.kore.generated.Items

fun DataPack.defineVerticalPlacementAdvancement() {
    advancement("place_vertical_tool_hanger") {
        display(Items.ARMOR_STAND, "", "") {
            hidden = true
        }

        criteria {
            itemUsedOnBlock("vertical_tool_hanger_use") {
                predicate {
                    reference(ToolHangersPredicates.HOLDING_VERTICAL_TOOL_HANGER)
                }
            }

        }

        rewards {
//            function("toolhangers:place/vertical")
        }
    }
}