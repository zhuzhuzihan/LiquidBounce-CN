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

package net.ccbluex.liquidbounce.utils.client.error

import net.ccbluex.liquidbounce.utils.client.error.errors.JcefIsntCompatible

class Instructions(
    val showStepIndex: Boolean,
    val steps: (error: Throwable) -> Array<String>?
)

enum class QuickFix (
    val description: String,
    val testError: (error: Throwable) -> Boolean = { false },
    val whatYouNeed: Instructions? = null,
    val whatToDo: Instructions? = null
) {
    JCEF_ISNT_COMPATIBLE_WITH_THAT_SYSTEM(
        description = "你的系统与 JCEF 不兼容",
        testError = { it is JcefIsntCompatible },
        whatYouNeed = Instructions(false) { _ ->
            arrayOf(
                "一台 64 位计算机",
                "Windows 10 或更高版本、macOS 10.15 或更高版本，或者 Linux 系统"
            )
        },
        whatToDo = Instructions(false) { _ ->
            arrayOf(
                "请将操作系统更新到较新版本"
            )
        }
    ),
    DOWNLOAD_JCEF_FAILED(
        description = "加载 JCEF 运行所需的库时发生严重错误",
        whatYouNeed = Instructions(true) { _ ->
            arrayOf(
                "稳定的网络连接",
                "足够的磁盘可用空间"
            )
        },
        whatToDo = Instructions(true) { _ ->
            arrayOf(
                "检查网络连接",
                "使用 Cloudflare Warp 等 VPN",
                "检查磁盘是否有足够的可用空间",
                "确保文件系统未阻止访问客户端文件夹"
            )
        }
    ),
    CLASS_NOT_FOUND(
        description = "找不到某个类",
        testError = { it is ClassNotFoundException },
        whatYouNeed = Instructions(false) { _ ->
            arrayOf(
                "确保已安装 Minecraft 所需的所有库"
            )
        },
        whatToDo = Instructions(false) {
            val message = it.message
            if (message == null) {
                null
            } else {
                when {
                    message.contains("viaversion") -> arrayOf("尝试安装 ViaFabric")
                    message.contains("modmenu") -> arrayOf("尝试安装 ModMenu")
                    else -> null
                }
            }
        }
    ),
    D3D11_UNSATISFIED_LINK(
        description = "未安装 D3D11",
        testError = { throwable ->
            throwable is UnsatisfiedLinkError && throwable.message?.contains("d3dcompiler_47.dll") == true
        },
        whatToDo = Instructions(true) {
            // Tracking issue: https://github.com/CCBlueX/LiquidBounce/issues/6841
            // For some reason, this seems to always happen for Russian users.
            // We were never able to reproduce this on a clean Windows install.
            arrayOf(
                "安装 Windows 更新",
                "安装 DirectX 最终用户运行时",
                "安装适用于 Visual Studio 2017-2026 的 C++ 可再发行组件",
                "重启 LiquidBounce 后重试。"
            )
        }
    ),
    JCEF_UNSATISFIED_LINK(
        description = "Windows 应用控制策略正在阻止 JCEF",
        testError = { throwable ->
            // This is not an accurate check, since there can be other causes to fail on jcef.dll; however,
            //   we found that this issue happens with "An Application Control policy has blocked this file"
            //   the most.
            throwable is UnsatisfiedLinkError && throwable.message?.contains("jcef.dll") == true
        },
        whatToDo = Instructions(true) {
            arrayOf(
                "打开 Windows 安全中心",
                "进入“应用和浏览器控制”",
                "点击“智能应用控制设置”",
                "将智能应用控制设为“关闭”，并按提示确认",
                "重启 LiquidBounce 后重试。"
            )
        }
    ),
    BROWSER_IS_NOT_RESPONDING(
        description = "浏览器无响应",
        whatToDo = Instructions(true) {
            arrayOf(
                "关闭系统全局代理",
                "关闭网络防护或杀毒软件",
                "关闭智能应用控制",
                "重启 LiquidBounce 后重试。"
            )
        }
    ),
    BROWSER_FAILED_TO_LOAD_UI(
        description = "浏览器无法加载界面。",
        whatToDo = Instructions(true) {
            arrayOf(
                "关闭系统全局代理",
                "关闭网络防护或杀毒软件",
                "重启 LiquidBounce 后重试。"
            )
        }
    );

    val messages = mapOf(
        "所需条件" to whatYouNeed,
        "解决方法" to whatToDo
    ).filter { it.value != null }
}
