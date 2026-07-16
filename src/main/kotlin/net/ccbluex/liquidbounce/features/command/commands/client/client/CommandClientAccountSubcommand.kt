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

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import net.ccbluex.liquidbounce.api.core.HttpException
import net.ccbluex.liquidbounce.api.models.auth.ClientAccount.Companion.EMPTY_ACCOUNT
import net.ccbluex.liquidbounce.api.services.auth.OAuthClient.startAuth
import net.ccbluex.liquidbounce.config.ConfigSystem
import net.ccbluex.liquidbounce.event.EventManager
import net.ccbluex.liquidbounce.event.events.UserLoggedInEvent
import net.ccbluex.liquidbounce.event.events.UserLoggedOutEvent
import net.ccbluex.liquidbounce.features.command.CommandExecutor.suspendHandler
import net.ccbluex.liquidbounce.features.command.builder.CommandBuilder
import net.ccbluex.liquidbounce.features.cosmetic.ClientAccountManager
import net.ccbluex.liquidbounce.utils.text.asText
import net.ccbluex.liquidbounce.utils.client.browseUrl
import net.ccbluex.liquidbounce.utils.client.chat
import net.ccbluex.liquidbounce.utils.text.joinToText
import net.ccbluex.liquidbounce.utils.client.markAsError
import net.ccbluex.liquidbounce.utils.client.regular
import net.ccbluex.liquidbounce.utils.client.variable

object CommandClientAccountSubcommand {
    fun accountCommand() = CommandBuilder.begin("account")
        .hub()
        .subcommand(loginSubcommand())
        .subcommand(logoutSubcommand())
        .subcommand(infoSubcommand())
        .build()

    private fun infoSubcommand() = CommandBuilder.begin("info")
        .suspendHandler {
            if (ClientAccountManager.clientAccount == EMPTY_ACCOUNT) {
                chat(regular("你尚未登录。"))
                return@suspendHandler
            }

            chat(regular("正在获取用户信息..."))
            try {
                val account = ClientAccountManager.clientAccount
                account.updateInfo()
                account.userInformation?.let { info ->
                    info.nickname?.let { nickname -> chat(regular("昵称："), variable(nickname)) }
                    chat(regular("邮箱："), variable(info.email))
                    chat(regular("用户 ID："), variable(info.userId))
                    chat(regular("用户组："), info.groups.map(::variable).joinToText(", ".asText()))
                    chat(regular("高级账号："), variable(if (info.premium) "是" else "否"))
                }
            } catch (e: HttpException) {
                chat(markAsError("获取用户信息失败：${e.content}"))
            }
        }.build()

    private fun logoutSubcommand() = CommandBuilder.begin("logout")
        .suspendHandler {
            if (ClientAccountManager.clientAccount == EMPTY_ACCOUNT) {
                chat(regular("你尚未登录。"))
                return@suspendHandler
            }

            chat(regular("正在退出登录..."))
            withContext(Dispatchers.IO) {
                ClientAccountManager.clientAccount = EMPTY_ACCOUNT
                ConfigSystem.store(ClientAccountManager)
                EventManager.callEvent(UserLoggedOutEvent)
                chat(regular("已成功退出登录。"))
            }
        }.build()

    private fun loginSubcommand() = CommandBuilder.begin("login")
        .suspendHandler {
            if (ClientAccountManager.clientAccount != EMPTY_ACCOUNT) {
                chat(regular("你已经登录。"))
                return@suspendHandler
            }

            chat(regular("正在启动 OAuth 授权流程..."))
            val account = startAuth(::browseUrl)
            ClientAccountManager.clientAccount = account
            ConfigSystem.store(ClientAccountManager)
            EventManager.callEvent(UserLoggedInEvent)
            chat(regular("客户端授权成功。"))
        }.build()
}
