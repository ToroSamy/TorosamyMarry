# TorosamyMarry

为 Paper 服务器提供结婚、离婚与伴侣互动（共同的家、互相传送、亲吻、拥抱）的插件，基于 TorosamyCore。

## 功能特性

- **求婚与结婚**：`/marry groom <玩家>`（作为男方）或 `/marry bride <玩家>`（作为女方）发起求婚，请求超过 `request-expired-time` 秒自动失效并通知双方；对方执行 `/marry accept <玩家>` 完成结婚，全服播放标题与音效。
- **请求管理**：发送方可用 `/marry cancel` 取消，接收方可用 `/marry accept` / `/marry deny` 处理；聊天栏消息附带可点击的接受 / 拒绝 / 取消按钮。
- **男 / 女身份记录**：婚姻数据记录男方、女方名称、结婚时间、双方最后下线时间与共同的家。
- **离婚**：`/marry divorce` 离婚，结果立即写入档案（`divorced: true` 与 `end-time`）；档案保留便于手动查看 / 清理，启动与重载时会跳过已离婚档案。
- **共同的家**：`/marry sethome` 将脚下位置设为共同的家，`/marry home` 或 `/mhome` 传送回去。
- **传送到伴侣身边**：`/marry tp` 或 `/mtp`。
- **传送倒计时**：传送默认倒计时 `teleport-wait-time` 秒，倒计时期间移动会取消；拥有绕过权限的玩家直接传送。
- **伴侣互动**：`/kiss`、`/hug` 播放音效、爱心粒子与标题，并受 `kiss-distance` / `hug-distance` 限制（设 0 或负数表示不检查距离）。
- **上下线提醒**：伴侣上线 / 下线时互相发送提示与音效；上线时若伴侣离线，会显示其最后下线时间。
- **结婚纪念日**：`/marry time` 显示结婚日期与已经历的天 / 时 / 分 / 秒。
- **PlaceholderAPI**：`%marry_status%` 输出 `placeholder-api-married` / `placeholder-api-unmarried` 文案，离线玩家同样可解析。

## 环境要求

| 项目 | 要求 |
| --- | --- |
| 服务端 | Paper（`api-version: 1.13`；构建依赖 `paper-api 26.3`，JDK 25） |
| 前置插件 | TorosamyCore 3.2.0（必需，提供指令框架、请求管理、传送任务与消息工具）；PlaceholderAPI（TorosamyCore 的依赖） |

## 安装

1. 将 TorosamyCore 与本插件的 `.jar` 放入服务端 `plugins/` 目录，并安装 PlaceholderAPI。
2. 启动服务器，插件会生成 `plugins/TorosamyMarry/config.yml` 与 `lang.yml`。
3. 按需修改配置与提示文本，执行 `/marryadmin reload` 生效（会同时重新读取婚姻档案并清空在途求婚请求）。
4. 使用 LuckPerms 等权限插件分配权限节点（插件未在 `plugin.yml` 中声明权限，默认仅 OP 可用）。

## 指令

| 指令 | 说明 | 所需权限 |
| --- | --- | --- |
| `/marry groom <玩家>` | 作为男方向指定玩家求婚 | `torosamymarry.use` |
| `/marry bride <玩家>` | 作为女方向指定玩家求婚 | `torosamymarry.use` |
| `/marry accept <玩家>` | 接受指定玩家发来的求婚 | `torosamymarry.use` |
| `/marry deny <玩家>` | 拒绝指定玩家发来的求婚 | `torosamymarry.use` |
| `/marry cancel` | 取消自己发出的求婚请求 | `torosamymarry.use` |
| `/marry help` | 查看指令帮助 | `torosamymarry.help` |
| `/marry divorce` | 与伴侣离婚 | `torosamymarry.divorce` |
| `/marry time` | 查看结婚纪念日与结婚时长 | `torosamymarry.time` |
| `/marry sethome` | 将当前脚下位置设为共同的家 | `torosamymarry.sethome` |
| `/marry home` | 传送回共同的家 | `torosamymarry.home` |
| `/mhome` | 传送回共同的家（同 `/marry home`） | `torosamymarry.home` |
| `/marry tp` | 传送至在线伴侣身边 | `torosamymarry.tp` |
| `/mtp` | 传送至在线伴侣身边（同 `/marry tp`） | `torosamymarry.tp` |
| `/kiss` | 亲吻在线伴侣 | `torosamymarry.kiss` |
| `/hug` | 拥抱在线伴侣 | `torosamymarry.hug` |
| `/marryadmin reload` | 重载配置并重新载入婚姻数据 | `torosamymarry.admin.reload` |

> 指令中的 `<玩家>` 参数只接受在线玩家。

## 权限

| 权限节点 | 说明 | 默认 |
| --- | --- | --- |
| `torosamymarry.use` | 发起 / 接受 / 拒绝 / 取消求婚 | 仅 OP |
| `torosamymarry.help` | 查看帮助 | 仅 OP |
| `torosamymarry.divorce` | 离婚 | 仅 OP |
| `torosamymarry.time` | 查看结婚纪念日与时长 | 仅 OP |
| `torosamymarry.sethome` | 设置共同的家 | 仅 OP |
| `torosamymarry.home` | 传送回共同的家 | 仅 OP |
| `torosamymarry.tp` | 传送至伴侣身边 | 仅 OP |
| `torosamymarry.kiss` | 亲吻伴侣 | 仅 OP |
| `torosamymarry.hug` | 拥抱伴侣 | 仅 OP |
| `torosamymarry.admin.reload` | 重载配置 | 仅 OP |
| `torosamymarry.home.wait.time.bypass` | 跳过 `/mhome`、`/mtp` 的传送倒计时（可通过配置修改） | 仅 OP |

插件未在 `plugin.yml` 中声明权限，因此上述节点默认只有 OP 拥有，请使用权限插件分配，例如：

```
/lp group default permission set torosamymarry.use true
/lp group default permission set torosamymarry.kiss true
/lp group default permission set torosamymarry.hug true
```

## 配置文件

首次启动生成 `config.yml` 与 `lang.yml`，运行过程中还会产生 `marry/` 数据目录。

### config.yml

```yaml
request-expired-time: 120
teleport-wait-time: 3
teleport-wait-time-bypass-permission: "torosamymarry.home.wait.time.bypass"
kiss-distance: 3
hug-distance: 3
```

| 配置项 | 说明 |
| --- | --- |
| `request-expired-time` | 求婚请求有效期，单位秒，超时自动失效并通知双方 |
| `teleport-wait-time` | 传送倒计时，单位秒；设为 0 时立即传送 |
| `teleport-wait-time-bypass-permission` | 拥有该权限的玩家跳过传送倒计时 |
| `kiss-distance` / `hug-distance` | 允许亲吻 / 拥抱的最大距离（格），设为 0 或负数表示不检查距离 |

> 时间显示格式（结婚纪念日、最后下线时间）使用 TorosamyCore 的 `timestamp-format` 配置，本插件不再单独提供该配置项。

### lang.yml

所有玩家可见文本都集中在 `lang.yml`，支持 `&` 颜色代码与 PlaceholderAPI 变量：

- `marry-*` 系列为求婚请求相关文本，`%player_name%` 会被替换为对方名字，`%expired%` 为有效秒数；
- `marry-*-command` 为聊天栏可点击按钮执行的指令，默认使用 `%player_name%` 指定对方；
- `help` 为 `/marry help` 输出的帮助列表。

示例：

```yaml
marry-sender-message: "&b[服务器娘]&a向玩家 &e%player_name% &a发起结婚请求将于 &e%expired%&a 秒后自动取消"
marry-receiver-accept-command: "/marry accept %player_name%"
marry-receiver-deny-command: "/marry deny %player_name%"
kiss-big-title: "&a伴侣亲吻了您"
```

## 数据文件

| 文件 | 说明 |
| --- | --- |
| `plugins/TorosamyMarry/marry/<uuid>.yml` | 每段婚姻一个文件 |

档案字段：

| 字段 | 说明 |
| --- | --- |
| `uuid` | 婚姻标识（与文件名一致） |
| `man-name` / `woman-name` | 男方 / 女方名称 |
| `start-time` | 结婚时间（毫秒时间戳） |
| `end-time` | 离婚时间（毫秒时间戳，未离婚为 0） |
| `divorced` | 是否已离婚 |
| `man-logout-time` / `woman-logout-time` | 双方最后下线时间 |
| `home` | 共同的家坐标（`world`、`x`、`y`、`z`、`yaw`、`pitch`） |

说明：

- 离婚不会删除档案，只会写入 `divorced: true` 与 `end-time`；启动 / 重载时会跳过已离婚档案。
- 可手动删除 `marry/` 目录下不再需要的已离婚档案。
- 家所在世界在插件启动时未加载时，该家暂时不可用，执行 `/marryadmin reload` 可恢复。

## 行为说明

- 每位玩家同时只能有一个对外求婚请求。
- 若对方已经向你发过请求，则不能再向对方发送（避免交叉请求）。
- `/marryadmin reload` 会清空所有待处理的求婚请求，聊天栏中的旧按钮将失效。
- 已离婚档案保留、不自动清理；已离婚对象在本次运行期间仍驻留内存，重启 / 重载后释放。
- 玩家身份以游戏名记录，不支持改名。
- `/marry bag`（查看伴侣背包）已移除。
- 传送绕过：插件自身的 `teleport-wait-time-bypass-permission` 之外，TorosamyCore 的传送任务还会识别其配置的 `teleport-cooldown-bypass-permission`（默认 `essentials.teleport.cooldown.bypass`）。

## 常见问题

**Q：求婚请求多久失效？**
`config.yml` 中的 `request-expired-time`，默认 120 秒；失效时会分别通知发起者与接收者。

**Q：重载后为什么之前的求婚请求都没了？**
`/marryadmin reload` 会清空所有在途请求，聊天栏里的旧按钮随之失效，需要重新发送。

**Q：传送提示「传送取消！你在倒计时期间移动了」？**
传送需要原地等待 `teleport-wait-time` 秒，期间移动或切换世界都会取消。授予 `teleport-wait-time-bypass-permission` 配置的节点（默认 `torosamymarry.home.wait.time.bypass`）可跳过倒计时。

**Q：玩家无法使用指令，提示没有权限？**
插件没有在 `plugin.yml` 中声明权限，默认仅 OP 可用，请用 LuckPerms 等权限插件为玩家组分配对应节点。

**Q：亲吻 / 拥抱提示「伴侣不在附近」？**
双方必须在同一世界，且距离不超过 `kiss-distance` / `hug-distance`。

**Q：离婚数据在哪里？**
每段婚姻（含已离婚）都在 `plugins/TorosamyMarry/marry/<uuid>.yml`，`divorced: true` 的档案可手动查看或删除。

**Q：没有安装 PlaceholderAPI 会怎样？**
TorosamyCore 依赖 PlaceholderAPI，请先安装 PlaceholderAPI 再启动本插件；安装后 `%marry_status%` 可用。