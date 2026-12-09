# MCZJUInfernalMobs-API

炒鸡怪（InfernalMobs）**对外 API 独立项目**：只包含对外契约（接口 / 事件 / 枚举 / 门面），**不含插件本体实现**。

- Maven 坐标为 `com.github.mczju-ops:MCZJUInfernalMobs-API:1.5.8`。
- 依赖方式：`provided`（编译期引用，运行时由 InfernalMobs 插件本体通过 `ServicesManager` 提供实现）
- 环境：Paper API `26.2.build` 或更高版本、JDK 25

包含内容：
- `com.infernalmobs.api.InfernalMobsApi` —— 服务接口
- `com.infernalmobs.api.InfernalMobHandle` —— 门面（等级 / 词条 / 显示名 / 禁用词条状态）
- `com.infernalmobs.api.InfernalAffix` —— 词条枚举
- `com.infernalmobs.api.event.*` —— 生成 / 装配 / 触发 / 掉落 / 击杀事件
- `com.infernalmobs.skill.SkillType` —— 技能类型枚举（事件契约）

新增能力：
- `InfernalMobLootRollEvent`：在死亡等级池抽取前修改抽取次数（0～100）。
- `InfernalMobUltimateLootRollEvent`（1.5.7 新增）：在终极战利品结算前修改自然掉率（0～1）。最终掉率同时用于自然判定与本次保底积分累计。运行时需要带有该事件的炒鸡插件，`apiVersion()` 为 4。
- `InfernalMobUltimateLootDropEvent`（1.5.8 新增）在终极战利品实际落地后同步触发，提供击杀者、怪物、规则 ID、物品 ID、件数和保底补发标记。运行时需要包含此事件的炒鸡插件。
- `isAffixSuppressed(LivingEntity entity, String skillId)`
- `setAffixSuppressed(LivingEntity entity, String skillId, boolean suppressed)`
- `InfernalMobHandle#isAffixSuppressed(String)` / `setAffixSuppressed(...)`
- `rollLevelLootItems(int)` / `rollLevelLootRewards(int)`：按等级执行一次外部掉落抽取
- `getKillStats(UUID)` / `getAllPlayerKillStats()`：读取单个玩家或全部玩家的击杀统计快照
- `getMobKillStats()` / `getMobKillStats(int)`（1.5.6 新增）：读取全服所有等级合计或指定等级的实体类型击杀数；返回不可变的 `Map<String, Long>` 快照，支持异步查询，包含受保护小动物。需要至少支持 `apiVersion() = 3` 的插件本体。
- `getUltimateLootStatuses(UUID)`：读取玩家当前有效的终极战利品规则、保底阈值、累计积分、理论保障数量、累计获得数量和待补发数量
- `getAllPlayerUltimateLootStats()`：批量读取全部玩家的终极战利品累计获得数，返回玩家 UUID、最近名称与按规则 ID 保存的件数。包含自然掉落、保底补发和已停用规则的历史记录；返回不可变内存快照，支持异步读取，供收集排行榜汇总。

词条事件契约：
- `InfernalAffixAttemptEvent`：非 `STAT` 词条即将进行条件与概率判定；取消后不判定、不进入新冷却。
- `InfernalAffixTriggeredEvent`：运行期词条已通过判定且即将生效；取消效果仍视为成功触发，本体仍保留冷却或一次性机会等成本。
- `InfernalAffixEquippedEvent`：装配型词条的初始或常驻效果即将应用；取消只阻止本次装配效果，不删除词条。
- 技能最终效果参数由专用 Triggered 或 Equipped 事件以类型化字段暴露，不再通过通用字符串参数袋修改。
- `InfernalMobSulfurLaunchEvent`：sulfur 喷发时针对每名玩家的顶起事件，可单独取消或修改竖直速度。
- `InfernalMobFireworkDamageEvent`：firework 爆炸时针对每名受害者的伤害事件，可单独取消或修改基础伤害。
- `InfernalMobGhastlyDamageEvent`：ghastly 火球直接命中或爆炸时的逐受害者伤害事件。
- `InfernalMobNecromancerDamageEvent`：necromancer 凋灵之首直接命中或爆炸时的逐受害者伤害事件。
- `InfernalMobStormDamageEvent`：storm 真实闪电命中时的逐受害者伤害事件。

对接文档见主插件仓库 `docs/api.md`，并包含关于词条禁用状态的示例。

JitPack 发布方式：
- 将当前提交推送到 GitHub
- 在 GitHub 上创建并推送 tag（如 `1.0.0`）
- JitPack 会自动检测并构建：`com.github.mczju-ops:MCZJUInfernalMobs-API:1.0.0`
