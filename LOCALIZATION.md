# LiquidBounce 简体中文汉化规范

本文档规定 LiquidBounce-CN 的简体中文翻译范围、参考来源、术语选择、实现方式和验收标准。
所有新增或修改汉化的 Pull Request 都应遵守本文档。

## 目标

- 让中文用户能够准确理解功能、设置、操作结果和错误原因。
- 保持 Minecraft、LiquidBounce 和功能客户端社区术语一致。
- 只修改显示内容，不改变配置、协议、接口或模块行为。
- 让汉化可以持续迁移到上游新版本，而不是每次覆盖整个源码。

汉化的首要标准是**准确**，其次是自然和简洁。不要为了追求“全中文”强行翻译品牌、协议、算法或社区固定术语。

## 参考来源

翻译时按以下优先级判断含义。

### 1. 当前版本源码

本仓库源码是判断当前版本实际行为的最终依据。重点查看：

- 设置创建处，例如 `boolean("Name", ...)`、`enumChoice("Mode", ...)`、`tree(...)`。
- 枚举的 `tag` 和 Choice 模式实现。
- 设置值在运行时的读取位置和条件分支。
- 用户可见消息的调用场景和占位符参数。

官方文档可能基于比本仓库更新或更旧的提交。文档与源码冲突时，以本仓库源码为准。

### 2. LiquidBounce 官方文档

使用 [LiquidBounce Documentation](https://liquidbounce.net/docs) 确认模块和设置的设计目的、行为及上下文。

常用页面：

- [模块目录](https://liquidbounce.net/docs/modules)
- [共享设置](https://liquidbounce.net/docs/modules/shared-settings)
- [ClickGUI](https://liquidbounce.net/docs/usage/clickgui)
- 各模块页面，例如 [KillAura](https://liquidbounce.net/docs/modules/combat/killaura)

不要只根据变量名猜译。`Backtrack`、`Blink`、`Disabler`、`Hole`、`TickBase` 等名称都有特定的功能客户端含义。

### 3. Minecraft 官方简体中文

原版物品、方块、实体、状态效果、界面和游戏机制应采用 Minecraft Java 版官方简体中文译名。

例如：

- `Hotbar`：快捷栏
- `Offhand`：副手
- `Ender Pearl`：末影珍珠
- `Levitation`：飘浮
- `Resource Pack`：资源包
- `Name Tag` 物品：命名牌
- `Nametags` 模块中的玩家头顶文字：玩家名牌；不要与物品“命名牌”混淆

### 4. 社区常用术语

功能客户端领域已有稳定称呼时，优先保证用户可识别。必要时采用“英文术语（中文说明）”。

例如：

- `Blink（憋包）`
- `Disabler（反作弊绕过）`
- `TickBase`
- `VL（违规值）`
- `ESP`
- `Chams`
- `XRay（矿透）`
- `ClickGUI`

## 需要翻译的内容

### 语言资源

文件：

- `src/main/resources/resources/liquidbounce/lang/en_us.json`
- `src/main/resources/resources/liquidbounce/lang/zh_cn.json`

需要翻译：

- 命令说明、参数说明和执行结果。
- 模块说明和模块通知。
- 错误、警告、状态和操作提示。
- Marketplace、LiquidChat 和其他面向用户的消息。

`en_us.json` 是语言键基准。新增中文键前，应确认英文键存在或代码确实引用该键。

### 动态模块、设置和选项名称

文件：

- `src-theme/src/theme/localization.ts`
- `src-theme/src/theme/theme_config.ts`
- `src-theme/src/routes/clickgui/`

后端会动态返回模块名、设置名、配置组和枚举选项。这些名称不能仅依靠语言 JSON 翻译，需要在显示层建立映射。

需要覆盖：

- 模块类别和模块名。
- HUD 元素名。
- 设置组和设置名。
- Choice、Enum 和 MultiChoose 的选项。
- 全局设置和共享设置。
- 新版本新增的动态名称。

只翻译渲染结果。提交给后端的名称和值必须继续使用原始字符串。

### 主题和菜单界面

目录：`src-theme/src/`

需要翻译：

- 标题、按钮、标签和输入框占位符。
- 工具提示和无障碍标签，例如 `aria-label`、`title`。
- 通知、错误和空状态提示。
- 账号、服务器、代理、单人游戏、ClickGUI 和 HUD 编辑器界面。

动态值应在显示时调用 `localizeName()` 或 `formatName()`，不得修改发送给 REST/WebSocket 接口的原始值。

### Kotlin 硬编码用户文案

目录：`src/main/kotlin/`

需要翻译：

- `chat(...)`、`notification(...)` 等直接显示给用户的消息。
- 原生 Minecraft Screen 上的标题、按钮和说明。
- 命令参数验证错误。
- 快速修复、启动进度和账号错误。
- 用户可见的默认格式字符串。

优先使用语言键。仅在现有架构无法方便使用语言资源，或原文已经是硬编码时保留硬编码中文。

### README 和维护文档

面向中文用户和贡献者的说明应使用简体中文。命令、文件路径、代码标识和链接目标保持原样。

## 不应翻译或修改的内容

以下内容通常必须保留原文：

- 品牌和产品名称：LiquidBounce、Minecraft、Fabric、ViaFabricPlus、Discord、Microsoft。
- 反作弊和服务器名称：Grim、Vulcan、AAC、NCP、Hypixel、BlocksMC。
- 协议和技术缩写：HTTP、SOCKS5、JWT、TPS、UUID、NBT、C2S、S2C。
- 算法和格式名称：A*、JSON、Regex；可在旁边增加中文说明。
- 命令本体和示例，例如 `.client appearance show`、`.t HUD`。
- 配置键、Value 名、枚举 tag、Choice 名和序列化字段。
- REST/WebSocket 请求和响应字段。
- 服务器检测、匹配和自动排队使用的字面文本。
- URL、文件名、资源路径和注册表 ID，例如 `minecraft:stone`。
- 仅供开发者使用的内部日志、注释和异常断言，除非它们会直接展示给普通用户。

错误示例：

```kotlin
// 错误：修改配置键会破坏旧配置和接口。
boolean("启用", true)

// 正确：配置键保持不变，在前端显示层翻译 Enabled。
boolean("Enabled", true)
```

## 翻译原则

### 根据行为翻译，不要逐词直译

先阅读实现或官方文档，再决定译名。

| 原文 | 不推荐 | 推荐 | 原因 |
| --- | --- | --- | --- |
| `AutoArmor` | 自动穿甲 | 自动穿戴护甲 | “穿甲”通常表示护甲穿透 |
| `ElytraRecast` | 鞘翅重放 | 鞘翅重新展开 | 功能是重新进入滑翔 |
| `NoSlotSet` | 阻止设置物品栏 | 防强制切槽 | 实际阻止服务器切换快捷栏槽位 |
| `LogoffSpot` | 离开可视范围位置 | 下线位置 | 只记录玩家退出服务器的位置 |
| `HoleESP` | 洞穴透视 | 安全坑 ESP | Hole 指水晶 PvP 安全坑 |

### 保留功能含义，不增加原文没有的限制

不要把实现细节、特定物品或特定服务器擅自写入通用说明。

例如，`Automatically repairs your armor.` 应译为“自动修复你的盔甲”，除非源码明确限制只能使用经验瓶。

### 使用自然、直接的简体中文

- 对用户统一使用“你”，不要在同一界面混用“您”。
- 软件对象使用“名称”，角色称呼可使用“名字”。
- `Enable/Disable` 统一为“启用/禁用”。
- `Target` 统一为“目标”，不要无依据译为“敌人”。
- `Category` 译为“类别”。
- `Page` 作为序号时译为“页码”，不要译为“页数”。
- `Alias` 译为“别名”，不要与“昵称”混用。
- `Setback/LagBack` 在反作弊语境中译为“服务器拉回”或“拉回”。

### 中文排版

- 中文句子使用全角标点：`，。！？：；（）“”`。
- 省略号使用 `……`，不要使用 `...`。
- 中文和英文品牌、数字、协议名称之间通常保留一个空格。
- 命令、路径、键名和代码使用反引号。
- 坐标可写为 `X：%s、Y：%s、Z：%s`。
- 不要在 `%s` 前后随意增删会影响排版的空格。

示例：

```text
错误：请开启LiquidChat模块！
正确：请启用 LiquidChat 模块！

错误：正在加载...
正确：正在加载……
```

## 占位符和格式字符串

翻译必须保留所有格式占位符的数量、类型和参数含义。

常见形式：

- `%s`
- `%1$s`、`%2$s`
- `%s%%`，其中 `%%` 表示字面量 `%`
- Kotlin 字符串模板，例如 `$name`、`${value}`

可以调整带索引占位符的语序，但不能改变参数编号。没有索引的多个 `%s` 应保持原顺序。

错误示例：

```json
"en": "Failed to load script due to '%s'."
"zh": "无法加载名为 %s 的脚本。"
```

这里 `%s` 表示失败原因，不是脚本名。正确译文应为：

```json
"zh": "加载脚本失败，原因是“%s”。"
```

## 动态名称和上下文冲突

`localization.ts` 当前主要按小写原始名称查找翻译。同一个名称可能在不同路径表示不同含义：

- `Pitch`：转向设置中是“俯仰角”，声音设置中是“音高”。
- `Box`：渲染模式中是“方框”，挥空反馈中是“提示方框”。
- `Range`：攻击距离、扫描范围、放置距离或随机区间。
- `Timer`：模块名是“变速”，设置值可能是“游戏速度倍率”。
- `Technique`：Clicker 中是“点击方式”，Scaffold 中可能是“搭路方式”。

处理顺序：

1. 能使用中性且准确的通用译名时，使用通用译名。
2. 复合名称应添加精确映射，例如 `AttackRange`、`WallRangeColor`。
3. 如果单个名称无法兼顾不同上下文，应让组件传入完整配置路径并使用路径映射。
4. 不要使用“俯仰角 / 音高”这类把多个含义拼在一起的显示文本。

推荐的路径键形式：

```text
killaura.failswing.notifywhenfail.sound.pitch = 音高
rotations.anglesmooth.pitch = 俯仰角
blinkmanager.esp.box = 方框
killaura.failswing.box = 提示方框
```

## 新版本汉化流程

### 1. 从最新上游基线建立分支

```bash
git fetch upstream nextgen
git switch -c cn/<version> upstream/nextgen
```

不要直接在旧版本上覆盖新版源码。

### 2. 移植已有汉化提交

优先使用独立提交或补丁：

```bash
git cherry-pick <language-resource-commit>
git cherry-pick <dynamic-localization-commit>
git cherry-pick <theme-ui-commit>
git cherry-pick <kotlin-message-commit>
```

解决冲突时保留新版逻辑和组件 API，只迁移仍适用的显示文案。

### 3. 审计新增内容

每次升级至少检查：

- `en_us.json` 新增、删除和改名的键。
- 新模块、HUD 元素和全局设置。
- 新增的 `boolean(...)`、`enumChoice(...)`、`tree(...)` 等设置。
- 新的 Choice 模式和枚举 tag。
- `src-theme/src/` 中新增的用户可见英文。
- Kotlin 新增的聊天、通知、错误和 Screen 文案。

删除已经不在 `en_us.json` 且代码不再使用的简中孤立键，避免保留过时说明。

### 4. 按职责拆分提交

建议保持以下提交结构：

```text
feat(i18n): complete Simplified Chinese resources
feat(theme): localize dynamic names and settings
feat(theme): translate menus and client UI
feat(client): translate hardcoded user-facing messages
feat(i18n): localize nextgen additions
```

这样新版本可以选择性移植，也便于定位冲突。

## 验证要求

### JSON 语法

```bash
jq empty \
  src/main/resources/resources/liquidbounce/lang/en_us.json \
  src/main/resources/resources/liquidbounce/lang/zh_cn.json
```

### 语言键覆盖和 Kotlin 编译

```bash
./gradlew compileKotlin verifyI18nJsonKeys
```

`verifyI18nJsonKeys` 可能报告其他语言包缺失。简中提交必须确保 `zh_cn.json` 不缺少英文基准键。

### 前端构建

```bash
cd src-theme
npm install --no-package-lock
npm run build
```

不要仅因为本地安装依赖而提交无关的锁文件变化。

### 完整构建

```bash
./gradlew build
```

如果全库静态分析存在上游问题或运行时间过长，应在 PR 中明确说明，并至少完成：

```bash
./gradlew build -x detekt
```

### Git 差异检查

```bash
git diff --check
git status --short
```

不得提交构建产物、缓存、`node_modules`、`dist` 或无关换行变化。

## Pull Request 检查清单

提交汉化 PR 前确认：

- [ ] 已阅读实际源码或官方文档，不是仅根据名称猜译。
- [ ] 原版内容采用 Minecraft 官方简体中文术语。
- [ ] 品牌、协议、服务器名和反作弊名没有被强行翻译。
- [ ] 没有修改配置键、枚举 tag、接口字段或服务器匹配文本。
- [ ] 所有 `%s`、索引占位符和 Kotlin 模板均已保留。
- [ ] 中文标点、中英文空格和术语保持一致。
- [ ] 动态设置和选项不会显示纯英文或中英混排。
- [ ] 新增英文语言键均有简中对应项。
- [ ] 已删除确认不再使用的过时简中孤立键。
- [ ] 前端构建、Kotlin 编译和语言键检查通过。
- [ ] PR 只包含与汉化相关的文件。

## 术语表示例

| 原文 | 推荐译文 |
| --- | --- |
| KillAura | 杀戮光环 |
| Blink | Blink（憋包） |
| Backtrack | 回溯 |
| Disabler | Disabler（反作弊绕过） |
| Setback / LagBack | 服务器拉回 / 拉回 |
| Violation Level | 违规值（VL） |
| Hotbar | 快捷栏 |
| Offhand | 副手 |
| AimPoint | 瞄准点 |
| Raycast | 射线检测 |
| TargetRendering | 目标显示 |
| ThroughWallsRange | 隔墙距离 |
| MovementCorrection | 移动修正 |
| FailSwing | 伪装挥手 |
| Hole | 安全坑 |
| XRay | XRay（矿透） |
| Chams | Chams（模型透视） |

术语表不是脱离上下文的绝对替换规则。遇到含义不确定的名称，应先检查源码和文档，再在 PR 中说明选择依据。
