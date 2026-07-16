/*
 * This file is part of LiquidBounce (https://github.com/CCBlueX/LiquidBounce)
 *
 * Copyright (c) 2015 - 2026 CCBlueX
 *
 * LiquidBounce is free software: you can redistribute it and/or modify
 * it under the terms of the GNU General Public License as published by
 * the Free Software Foundation, either version 3 of the License, or
 * (at your option) any later version.
 *
 * LiquidBounce is distributed in the hope that it will be useful,
 * but WITHOUT ANY WARRANTY; without even the implied warranty of
 * MERCHANTABILITY or FITNESS FOR A PARTICULAR PURPOSE. See the
 * GNU General Public License for more details.
 *
 * You should have received a copy of the GNU General Public License
 * along with LiquidBounce. If not, see <https://www.gnu.org/licenses/>.
 */
package net.ccbluex.liquidbounce.api.types.enums

import com.google.gson.annotations.SerializedName
import net.minecraft.ChatFormatting

enum class AutoSettingsStatusType(val displayName: String, val formatting: ChatFormatting) {
    @SerializedName("NotBypassing")
    NOT_BYPASSING("无法绕过", ChatFormatting.RED),

    @SerializedName("Bypassing")
    BYPASSING("可绕过", ChatFormatting.GREEN),

    @SerializedName("Undetectable")
    UNDETECTABLE("无法被检测", ChatFormatting.BLUE),

    @SerializedName("Unknown")
    UNKNOWN("未知", ChatFormatting.GOLD)
}
