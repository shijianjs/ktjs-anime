# API Coverage

## 来源与范围

- 来源：`animejs` 5.1.0（npm），声明取自发布包 `build/js/node_modules/animejs/dist/modules/index.d.ts`
  及其子模块（`timer`、`animation`、`timeline`、`animatable`、`draggable`、`scope`、`events`、
  `engine`、`easings`、`layout`、`utils`、`svg`、`text`、`waapi`、`types`），并以运行时
  `Object.keys(import('animejs'))` 核对导出清单
- 核对日期：2027-01-01
- 范围：`animejs` 5.1.0 主入口的全部公开导出（具名导出 `animate`、`createTimeline`、
  `createTimer`、`createAnimatable`、`createDraggable`、`createScope`、`onScroll`、`createLayout`、
  `stagger`、`utils`、`easings`、`svg`、`text`、`waapi`、`engine`、`globals`、`version` 等），
  以及 `types` 里的公开类型。按功能组统计，一组算一项。
- 不纳入统计：`adapters/three` 的内部文件（`instance.d.ts`、`resolvers.d.ts` 等），它们不在
  `index.d.ts` 的导出入口，并且依赖单独的 `three` 包。

## 统计

| 状态 | 数量 |
|---|---:|
| 总计 | 23 |
| 已完成 | 22 |
| 明确不做 | 1 |
| 待完成 | 0 |

已完成组（实现见源码）：

1. `animate` + `JSAnimation`（`An.kt`、`core/Animation.kt`）
2. `createTimeline` + `Timeline`（`core/Timeline.kt`）
3. `createTimer` + `Timer`（`core/Timer.kt`）
4. `stagger` + `StaggerParams`（`Anime.kt`、`core/Timer.kt`）
5. `anime.utils`（数字、随机、目标与时间辅助，含 `snap` 数组分支与 `get`/`set` 重载）
6. `anime.easings`（工厂函数、`parseEaseString` / `parseEase` / `easeTypes` 与完整的 `eases` 集合）
7. 公开类型建模（`TargetsParam`、`Target`、`EasingParam`、`TimelinePosition`、`TweenParamValue`、
   `TimerId`、`StaggerFrom`、`StaggerGrid`、`StaggerValue` 等，`core/Types.kt`）
8. `createAnimatable` + `Animatable` / `AnimatableObject` / `AnimatableProperty`（`core/Animatable.kt`）
9. `createDraggable` + `Draggable` / `DraggableParams`（`core/Draggable.kt`）
10. `createScope` + `Scope` / `ScopeParams`（`core/Scope.kt`）
11. `anime.svg`（`createDrawable`、`createMotionPath`、`morphTo`，`svg/Svg.kt`）
12. `anime.text`（`splitText` / `split` / `TextSplitter`、`scrambleText`，`text/Text.kt`）
13. `anime.waapi`（`waapi.animate` / `convertEase`、`WAAPIAnimation`，`waapi/Waapi.kt`）
14. `onScroll` + `ScrollObserver` / `ScrollObserverParams` / `scrollContainers`（`core/Scroll.kt`）
15. `createLayout` + `AutoLayout` / `engine` / `globals` / `version`（`core/Layout.kt`、`core/Engine.kt`）
16. 百分比关键帧与时长关键帧（`PercentageKeyframes`、`DurationKeyframes`、`Keyframes`、
    `SetParams`、`TweenPropValue`、`FunctionValue`、`TweakRegister`，`core/Keyframes.kt`）
17. `utils.snap` 数组分支、`utils.get`/`set` 的重载收窄（`utils/Utils.kt`）
18. `Timeline.add` / `set` / `call` / `sync` 的 `TweakRegister` 与 `StaggerFunction` 分支（`core/Timeline.kt`）
19. `stagger` 的 `use` / `jitter` / `seed` 联合类型（`core/Timer.kt`）
20. `eases` 剩余缓动（`outIn*` 系列、`inOut*` 系列、`quart`/`quint` 等，含默认参数辅助，`easings/Easings.kt`）
21. 测试覆盖 `seek`、`alternate`、`revert` 与全部新增模块的运行时语义（`AnimeAdvancedTest.kt`）
22. 上游 5.1.0 声明对齐：npm 最新版与 `package.json` 一致，主入口导出全部建模

## 明确不做

| 名称 | 排除理由 |
|---|---|
| `adapters/three` | 不在 `animejs` 主入口导出，依赖独立的 `three` npm 包；本项目只封装 MIT 授权的 `animejs` 5 动画核心 |

## 验证依据

| 命令 | 结果 |
|---|---|
| `./gradlew :ktjs-anime:compileKotlinJs` | 通过 |
| `./gradlew :ktjs-anime:jsBrowserTest` | 18 个用例全部通过（Chromium：`AnimeTest` 8 + `AnimeAdvancedTest` 10） |
| `./gradlew :demo:e2eTest` | 通过（Playwright，含语言切换、Vaadin 下拉框） |
| `./gradlew :docs:docusaurusBuild` | en 与 zh-Hans 均成功 |
