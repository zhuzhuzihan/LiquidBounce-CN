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
package net.ccbluex.liquidbounce.features.command.commands.client.client

import net.ccbluex.liquidbounce.features.command.builder.CommandBuilder
import net.ccbluex.liquidbounce.features.command.builder.ParameterBuilder
import net.ccbluex.liquidbounce.features.command.builder.ParameterBuilder.Companion.BOOLEAN_VALIDATOR
import net.ccbluex.liquidbounce.features.misc.HideAppearance.destructClient
import net.ccbluex.liquidbounce.features.misc.HideAppearance.wipeClient
import net.ccbluex.liquidbounce.utils.client.chat
import net.ccbluex.liquidbounce.utils.client.markAsError
import net.ccbluex.liquidbounce.utils.client.regular

object CommandClientDestructSubcommand {
    fun destructCommand() = CommandBuilder.begin("destruct")
        .parameter(
            ParameterBuilder.begin<Boolean>("confirm")
                .verifiedBy(BOOLEAN_VALIDATOR)
                .optional()
                .build()
        )
        .parameter(
            ParameterBuilder.begin<Boolean>("wipe")
                .verifiedBy(BOOLEAN_VALIDATOR)
                .optional()
                .build()
        )
        .handler {
            val confirm = args.getOrNull(0) as Boolean? == true
            if (!confirm) {
                chat(
                    regular("确定要执行客户端自毁吗？" +
                    "如果确定，请在命令末尾加上 'yes' 后重新执行。")
                )
                chat(markAsError("如果还要清除客户端文件，请在末尾再加一个 'yes'。"))
                chat(regular("彻底自毁：.client destruct yes yes"))
                chat(regular("临时自毁：.client destruct yes"))
                return@handler
            }

            val wipe = args.getOrNull(1) as Boolean? == true

            chat(regular("LiquidBounce 正在执行自毁……"))
            if (!wipe) {
                chat(
                    regular("警告：你没有清除客户端文件（缺少 wipe 参数），" +
                    "因此部分文件可能仍然存在！")
                )
            }

            destructClient()
            chat(
                regular("LiquidBounce 已从客户端移除。" +
                "你可以按 F3+D 清空聊天；如果启用了文件清除，聊天记录会自动清空。")
            )

            if (wipe) {
                chat(regular("正在清除客户端文件..."))
                // Runs on a separate thread to prevent blocking the main thread and
                // repeating the process when required
                wipeClient()
            }
        }.build()
}
