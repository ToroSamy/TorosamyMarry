# TorosamyMarry

为 Paper 服务器提供结婚、离婚与伴侣互动的插件：求婚、共同的家、传送到伴侣身边、亲吻 / 拥抱、上下线提醒与结婚纪念日。基于 TorosamyCore。

## 功能特性

- **求婚与结婚**：`/marry groom <玩家>`（作为男方）或 `/marry bride <玩家>`（作为女方）发起求婚；对方 `/marry accept <玩家>` 后完成结婚，全服播放标题与音效
- **请求管理**：超时自动失效（`request-expired-time`），双方均会收到提示；聊天栏消息带可点击的接受 / 拒绝 / 取消按钮
- **离婚**：`/marry divorce`，档案写入 `divorced: true` 与 `end-time` 后保留，便于查看或手动清理
- **共同的家**：`/marry sethome` 记录脚下位置，`/marry home`（别名 `/mhome`）传送回去
- **传送到伴侣**：`/marry tp`（别名 `/mtp`），带倒计时与移动取消
- **伴侣互动**：`/kiss`、`/hug` 播放音效、爱心粒子与标题，受距离限制
- **上下线提醒**：伴侣上线 / 下线时互相发送提示；上线时若伴侣离线，会显示其最后下线时间
- **结婚纪念日**：`/marry time` 显示结婚日期与已持续时间
- **PlaceholderAPI**：`%marry_status%` 输出已结婚 / 未结婚文案，离线玩家同样可解析

## 环境要求

| 项目 | 要求 |
| --- | --- |
| 服务端 | Paper（`api-version` 为 1.13） |
| 前置插件 | TorosamyCore（必需，提供指令框架、请求管理、传送任务与消息工具）、PlaceholderAPI（TorosamyCore 的依赖） |
| Java | 25（构建用） |

## 安装

1. 将 `PlaceholderAPI`、`TorosamyCore` 与本插件放入 `plugins/`。
2. 首次启动生成 `plugins/TorosamyMarry/config.yml`、`lang.yml` 与 `marry/` 数据目录。
3. 按需修改配置与文案，执行 `/marryadmin reload` 生效（会同时重新读取婚姻档案并清空在途求婚请求）。
4. 用权限插件分配下方权限节点（插件未在 `plugin.yml` 声明权限，默认只有 OP 可用）。

## 指令与权限

| 指令 | 说明 | 权限 |
| --- | --- | --- |
| `/marry groom <玩家>` | 作为男方向指定玩家求婚 | `torosamymarry.use` |
| `/marry bride <玩家>` | 作为女方向指定玩家求婚 | `torosamymarry.use` |
| `/marry accept <玩家>` | 接受指定玩家的求婚 | `torosamymarry.use` |
| `/marry deny <玩家>` | 拒绝指定玩家的求婚 | `torosamymarry.use` |
| `/marry cancel <玩家>` | 取消向指定玩家发出的求婚 | `torosamymarry.use` |
| `/marry help` | 查看帮助 | `torosamymarry.help` |
| `/marry divorce` | 与伴侣离婚 | `torosamymarry.divorce` |
| `/marry time` | 查看结婚日期与时长 | `torosamymarry.time` |
| `/marry sethome` | 把脚下位置设为共同的家 | `torosamymarry.sethome` |
| `/marry home`、`/mhome` | 传送回共同的家 | `torosamymarry.home` |
| `/marry tp`、`/mtp` | 传送至在线伴侣身边 | `torosamymarry.tp` |
| `/kiss` | 亲吻在线伴侣 | `torosamymarry.kiss` |
| `/hug` | 拥抱在线伴侣 | `torosamymarry.hug` |
| `/marryadmin reload` | 重载配置与婚姻档案 | `torosamymarry.admin.reload` |

> 指令中的 `<玩家>` 只接受在线玩家。

## 权限

| 权限节点 | 说明 |
| --- | --- |
| `torosamymarry.use` | 发起 / 接受 / 拒绝 / 取消求婚 |
| `torosamymarry.help` | 查看帮助 |
| `torosamymarry.divorce` | 离婚 |
| `torosamymarry.time` | 查看结婚纪念日 |
| `torosamymarry.sethome` | 设置共同的家 |
| `torosamymarry.home` | 传送回共同的家 |
| `torosamymarry.tp` | 传送至伴侣身边 |
| `torosamymarry.kiss` | 亲吻伴侣 |
| `torosamymarry.hug` | 拥抱伴侣 |
| `torosamymarry.admin.reload` | 重载配置 |
| `torosamymarry.home.wait.time.bypass` | 跳过传送倒计时（权限名由 `teleport-wait-time-bypass-permission` 配置） |

插件没有在 `plugin.yml` 中声明权限，因此上述节点默认只有 OP 拥有，请用 LuckPerms 等权限插件分配：

```
/lp group default permission set torosamymarry.use true
/lp group default permission set torosamymarry.kiss true
/lp group default permission set torosamymarry.hug true
```

## config.yml

```yaml
request-expired-time: 120
teleport-wait-time: 3
teleport-wait-time-bypass-permission: "torosamymarry.home.wait.time.bypass"
kiss-distance: 3
hug-distance: 3
```

| 配置项 | 说明 |
| --- | --- |
| `request-expired-time` | 求婚请求有效期（秒），超时自动失效并通知双方 |
| `teleport-wait-time` | 传送倒计时（秒），设为 0 时立即传送 |
| `teleport-wait-time-bypass-permission` | 拥有该权限的玩家跳过倒计时 |
| `kiss-distance` / `hug-distance` | 允许亲吻 / 拥抱的最大距离（格），`0` 或负数表示不检查 |

> 时间显示格式（结婚纪念日、最后下线时间）使用 TorosamyCore 的 `timestamp-format`，本插件不再单独提供。

## lang.yml

所有玩家可见文本都在 `lang.yml`，支持 `&` 颜色代码与 PlaceholderAPI 变量：

| 前缀 | 内容 |
| --- | --- |
| `marry-*` | 求婚请求相关文案，`%player_name%` 为对方名字，`%expired%` 为剩余秒数 |
| `marry-*-command` | 聊天栏可点击按钮执行的指令，默认用 `%player_name%` 指定对方 |
| `kiss-*` / `hug-*` | 亲吻 / 拥抱的标题与提示 |
| `partner-*` | 伴侣上线 / 下线提醒与标题 |
| `divorce-*` | 离婚双方提示 |
| `placeholder-api-married` / `placeholder-api-unmarried` | `%marry_status%` 的输出 |
| `help` | `/marry help` 的帮助列表 |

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
| `plugins/TorosamyMarry/marry/<uuid>.yml` | 每段婚姻一个档案 |

档案字段：

| 字段 | 说明 |
| --- | --- |
| `uuid` | 婚姻标识（与文件名一致） |
| `man-name` / `woman-name` | 男方 / 女方游戏名 |
| `start-time` | 结婚时间（毫秒时间戳） |
| `end-time` | 离婚时间（毫秒时间戳，未离婚为 0） |
| `divorced` | 是否已离婚 |
| `man-logout-time` / `woman-logout-time` | 双方最后下线时间 |
| `home` | 共同的家坐标（`world`、`x`、`y`、`z`、`yaw`、`pitch`） |

说明：

- 离婚不会删除档案，只写入 `divorced: true` 与 `end-time`；启动与重载时会跳过已离婚档案。
- 已离婚档案可手动删除。
- 家所在世界在插件启动时未加载，则该家暂时不可用；在该世界加载后执行 `/marryadmin reload` 可恢复。

## 行为说明

- 每位玩家同时只能有一个对外求婚请求；若对方已经向你发过请求，则不能再向对方发起（避免交叉请求）。
- 求婚请求保存在 TorosamyCore 的请求管理器中，玩家退出会自动清理。
- `/marryadmin reload` 会重新读取档案并**清空所有在途求婚请求**，聊天栏中的旧按钮随之失效。
- 传送使用 TorosamyCore 的传送任务：倒计时期间移动会取消；除本插件的 `teleport-wait-time-bypass-permission` 外，TorosamyCore 的 `teleport-cooldown-bypass-permission`（默认 `essentials.teleport.cooldown.bypass`）同样生效。
- 玩家身份以游戏名记录，不支持改名。

## 常见问题

**Q：求婚请求多久失效？**
`config.yml` 的 `request-expired-time`，默认 120 秒；失效时会分别通知发起者与接收者。

**Q：重载后之前的求婚请求去哪了？**
`/marryadmin reload` 会调用档案重载，同时清空所有在途请求，旧的可点击按钮会失效，需要重新发送。

**Q：传送提示“传送取消！你在倒计时期间移动了”？**
传送需要原地等待 `teleport-wait-time` 秒，期间移动或切换世界都会取消；授予 `teleport-wait-time-bypass-permission` 指定的权限可跳过。

**Q：玩家无法使用指令，提示没有权限？**
插件没有在 `plugin.yml` 声明权限，默认仅 OP 可用，请用权限插件给玩家组分配对应节点。

**Q：亲吻 / 拥抱提示“伴侣不在附近”？**
双方必须在同一世界，且距离不超过 `kiss-distance` / `hug-distance`。

**Q：离婚数据在哪里？**
`plugins/TorosamyMarry/marry/<uuid>.yml`，`divorced: true` 的档案可手动查看或删除。

**Q：为什么 `%marry_status%` 不解析？**
需要安装 PlaceholderAPI（TorosamyCore 的前置）；安装后该占位符对离线玩家同样有效。

## License

[GPL-3.0 license](./LICENSE)