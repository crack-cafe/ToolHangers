package dev.lizainslie.toolhangers.items

import io.github.ayfri.kore.arguments.chatcomponents.textComponent
import io.github.ayfri.kore.arguments.colors.Color
import io.github.ayfri.kore.arguments.components.item.customData
import io.github.ayfri.kore.arguments.components.item.customName
import io.github.ayfri.kore.arguments.components.item.enchantmentGlintOverride
import io.github.ayfri.kore.generated.Items

val horizontalToolHangerItem = Items.ARMOR_STAND {
    customName(textComponent("Horizontal Tool Hanger", Color.DARK_PURPLE))
    enchantmentGlintOverride(true)
    customData {

    }
}