# CarryOn 插件版

这是一个近似 CarryOn 模组的插件版实现喵
可以让玩家在插件服务器里体验搬东西的乐趣w

---

### 功能

* **搬运方块**：箱子、熔炉、工作台、告示牌、刷怪笼和传送门等方块都能搬。搬运后箱子里装的东西、告示牌上写的字、刷怪笼的数据全都会保留。
* **动物堆叠**：搬着一只生物的时候，右键其他生物，就能把它们叠在一起。
* **搬运玩家**：蹲下右键其他玩家可以抱起，被抱着的玩家按蹲即可脱离。
* **拴住玩家**：拿着拴绳右键其他玩家，就能把他拴住拉着走。
* **固定栅栏**：拴住玩家后，拿着拴绳右键栅栏，就能把这个玩家固定在栅栏上，再右键一次就能把绳子拿回手里。
* **安全性**：兼容 CoreProtect 插件，搬走方块、放下方块都有记录，同时也会触发原版的破坏和放置事件，尊重领地插件的限制。

---

### 运行环境

* **服务器版本**：Paper 1.21.x（开发时主要针对 Paper 1.21.4）。
* **Java 版本**：Java 21。
* **构建工具**：Maven。
* **可选插件**： ProtocolLib（装了之后拴玩家才能看到绳子）、CoreProtect（记录搬运日志）。

> **注意**：ProtocolLib 不强制装。如果不装，拴人的时候看不到那根绳子，但是实际的拉扯和限制效果还有。

---

### 指令

| 指令 | 所需权限 | 用途 |
| --- | --- | --- |
| `/carryon reload` | `carryon.command`<br>`carryon.reload` | 重新加载配置文件 |
| `/carryon clear [玩家名]` | `carryon.command`<br>`carryon.admin` | 强制清除自己或别人的搬运状态 |

---

### 权限分配

| 权限名字 | 默认给谁 | 详细说明 |
| --- | --- | --- |
| `carryon.command` | 无 | 允许使用 `/carryon` 这个主指令 |
| `carryon.use` | 所有人 | 允许使用最基础的搬运功能 |
| `carryon.playercarry` | 所有人 | 允许搬起其他玩家 |
| `carryon.playerleash` | 所有人 | 允许用拴绳拴住其他玩家 |
| `carryon.playerleash.others` | 管理员 | 允许插手或者修改别人牵着的玩家拴绳 |
| `carryon.reload` | 管理员 | 允许重载插件配置 |
| `carryon.admin` | 无 | 允许强制清除别人的搬运状态 |

---

### 配置项人话翻译

配置文件在 `plugins/CarryOn/config.yml`：

| 配置项 | 默认值 | 解释 |
| --- | --- | --- |
| `pickup-distance` | `2.0` | 站在多远的地方可以把东西搬起来 |
| `player-carry.enabled` | `true` | 让不让搬玩家 |
| `player-carry.shift-to-dismount` | `true` | 被搬着的玩家按蹲能不能自己掉下来 |
| `player-leash.enabled` | `true` | 让不让用拴绳拴玩家 |
| `player-leash.max-distance` | `8.0` | 拴人的时候，绳子最长能拉多远 |
| `player-leash.pull-strength` | `0.35` | 绳子拉扯玩家的时候力道有多大 |
| `player-leash.allow-fence-anchor` | `true` | 让不让把玩家绑在栅栏上 |
| `blacklisted-worlds` | `example_world` | 哪些世界不开启搬运 |
| `mob-stacking.enabled` | `true` | 让不让把动物叠起来 |
| `mob-stacking.max-stack-size` | `5` | 叠生物最多能叠几层（`-1` 即无限） |
| `allowed-entities` | `ALL` | 允许搬运的生物名单（`ALL` 代表全部生物） |
| `allowed-blocks` | 内置一些常用方块 | 允许搬运的方块名单 |
| `sounds` | 内置默认值 | 搬起来和放下一瞬间的音效 |
| `messages` | 内置默认值 | 插件提示的文本消息 |
