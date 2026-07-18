<div align="center">
<p>
    <img width="200" src="https://raw.githubusercontent.com/CCBlueX/LiquidCloud/master/LiquidBounce/liquidbounceLogo.svg">
</p>

[官方网站](https://liquidbounce.net) |
[论坛](https://forums.ccbluex.net) |
[Discord](https://liquidbounce.net/discord) |
[YouTube](https://youtube.com/CCBlueX) |
[X](https://x.com/CCBlueX)
</div>

LiquidBounce 是一款免费开源的 Minecraft 功能客户端，使用 Fabric API，并通过 Mixin 注入实现功能。

本仓库是 LiquidBounce 的简体中文维护分支。客户端功能问题请优先向
[上游项目](https://github.com/CCBlueX/LiquidBounce/issues)反馈；汉化遗漏、误译及中文界面问题可通过
[当前仓库的 Pull Request](https://github.com/zhuzhuzihan/LiquidBounce-CN/pulls)提交修正。

## 问题反馈

如果你发现客户端错误或功能缺失，可以向上游仓库提交 Issue。提交前请先搜索是否已有相同问题，
并尽可能提供客户端版本、复现步骤和日志。

## 许可证

本项目受 [GNU 通用公共许可证 v3.0](https://www.gnu.org/licenses/gpl-3.0.html) 约束。该许可证仅适用于此干净仓库中
直接包含的源代码。在开发和编译过程中，项目可能还会使用我们未取得权利的其他源代码；这些代码不在 GPL
许可证的覆盖范围内。

下面是为不熟悉该许可证的用户准备的要点摘要。此摘要不构成法律建议，也不具有法律约束力。

*你可以进行以下操作：*

- 使用
- 分享
- 修改

*如果你决定使用本项目源代码中的任何内容：*

- **你必须公开修改后作品的源代码，以及从本项目中采用的源代码。这意味着你不得在闭源或经过混淆的应用程序中
  使用本项目的代码，即使只使用其中一部分也不允许。**
- **修改后的应用程序也必须采用 GPL 许可证。**

## 配置开发环境

LiquidBounce 使用 Gradle。你可以参考 [Gradle 官方网站](https://gradle.org/install/)确认环境是否安装正确。
[主题项目](https://github.com/CCBlueX/LiquidBounce/tree/nextgen/src-theme)还需要安装
[Node.js](https://nodejs.org)。

1. 使用 `git clone --recurse-submodules https://github.com/zhuzhuzihan/LiquidBounce-CN` 克隆仓库。
2. 进入本地仓库目录：`cd LiquidBounce-CN`。
3. 运行 `./gradlew genSources` 生成源码，以改善开发体验（可选）。
4. 在你常用的 IDE 中将该目录作为 Gradle 项目打开。
5. 使用 `./gradlew runClient` 启动客户端。

## 其他库

### Mixins

Mixin 可以在类加载前对其进行运行时修改。LiquidBounce 使用 Mixin 将自身代码注入 Minecraft 客户端，
从而无需随客户端分发 Mojang 受版权保护的代码。你可以阅读 Mixin
[文档](https://docs.spongepowered.org/5.1.0/en/plugin/internals/mixins.html)了解更多信息。

## 参与贡献

我们欢迎任何形式的贡献。如果你希望帮助改进项目，可以修改 LiquidBounce 的源代码或中文翻译并提交 Pull Request。
提交翻译前请先阅读[简体中文汉化规范](LOCALIZATION.md)。

## 仓库统计

![Alt](https://repobeats.axiom.co/api/embed/ad3a9161793c4dfe50934cd4442d25dc3ca93128.svg "Repobeats analytics image")

## 法律信息

**CCBlueX**  
Vahrenwalder Str. 269A
30179 Hannover
德国

**所有者及内容负责人：** Marco Beyer
