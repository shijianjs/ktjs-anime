---
sidebar_position: 3
title: API 概览
---

# API 概览

## 包结构

| 包 | 内容 |
| --- | --- |
| `io.github.shijianjs.ktjs.anime` | `AnimeNamespace`、`animate`、`createTimeline`、`createTimer`、`createAnimatable`、`createDraggable`、`createScope`、`onScroll`、`createLayout`、`waapiAnimate`、`stagger`、`animeUtils` / `animeEasings` / `animeSvg` / `animeText` / `animeWaapi` / `animeEngine` / `animeVersion` 与参数构造器 |
| `…anime.core` | `Timer`、`JSAnimation`、`Timeline`、`Animatable`、`Draggable`、`Scope`、`ScrollObserver`、`AutoLayout`、`Engine`、`Globals`，参数接口与构造器、关键帧（`PercentageKeyframes`、`DurationKeyframes`、`Keyframes`、`TweakRegister`）、联合类型（`TargetsParam`、`EasingParam`、`TimelinePosition`、`TweenParamValue`、`StaggerUse`、`StaggerJitter`、`StaggerSeed`）与 `property` / `tweenKeyValue` |
| `…anime.utils` | `anime.utils`：数字、随机、目标与时间工具，含 `snap` 数组分支、类型化的 `get` / `set` 重载、`createSeededRandom`、`parseColor` |
| `…anime.easings` | `anime.easings`（`spring`、`cubicBezier`、`steps`、`linear`、`irregular`、`parseEaseString`、`parseEase`）与完整 `eases` 集合（含 `outIn*` / `inOut*` 系列） |
| `…anime.svg` | `anime.svg`：`createDrawable`、`createMotionPath`、`morphTo`、`MotionPath`、`DrawableSVGGeometry` |
| `…anime.text` | `anime.text`：`TextSplitter`、`splitText`、`split`、`scrambleText`、`ScrambleTextParams`、`TextSplitterParams` |
| `…anime.waapi` | `anime.waapi`：`WAAPIAnimation`、`waapi.animate`、`convertEase`、`WAAPIAnimationParams`、`WAAPITweenOptions` |

```mermaid
flowchart LR
    ROOT["io.github.shijianjs.ktjs.anime<br/>animate / createTimeline / createTimer / createAnimatable /<br/>createDraggable / createScope / onScroll / createLayout / stagger"] --> CORE["…anime.core<br/>Timer / JSAnimation / Timeline / Animatable / Draggable /<br/>Scope / ScrollObserver / AutoLayout / Engine、关键帧与联合类型"]
    CORE --> UTILS["…anime.utils<br/>clamp / snap / lerp / mapRange / random / get / set / sync …"]
    CORE --> EAS["…anime.easings<br/>spring / cubicBezier / steps / linear / irregular、eases、parseEaseString"]
    CORE --> SVG["…anime.svg / text / waapi<br/>SVG 路径、splitText / scrambleText、WAAPI 动画"]
```

## 本 wrapper 的约定

- 联合类型 = 一个不透明接口 + 每个分支一个同名工厂：`TargetsParam("#app")`、
  `TargetsParam(Target(element))`、`TargetsParam(arrayOf(…))`、`EasingParam("outQuad")`、
  `TimelinePosition(500.0)` / `TimelinePosition("+=200")`、`TweenParamValue(800.0)`、
  `Keyframes(percentageKeyframes { … })`、`StaggerUse { _, i, _ -> i }`、`StaggerJitter(5.0, 10.0)`、
  `StaggerSeed(42.0)`。
- 参数对象用 `unsafeJso` 构造器。被动画的属性名属于索引签名，所以走 `property(name, value)`，
  而不是 Kotlin 字段。
- 上游的「可选参数」用重载而不是 `null`：anime.js 用 `= {}` 解构参数对象，传 `null` 会抛错。
  因此 `createTimeline()` / `createTimer()` 以零参数调用同一个 JavaScript 函数。
- 上游写成 getter/setter 对的成员在这里就是普通 `var` —— JavaScript 里一对访问器本来就是一个属性。
- `external` 类不能把父类成员收窄重声明（除非父类成员是 `open`）；`stretch`、`revert`、`then`
  在 `Timer` 上声明为 `open`，让 `JSAnimation` 与 `Timeline` 能返回自身类型。
- 可调用的 JS 函数对象（`AnimatableProperty`、`SeededRandom`）用 external interface +
  `operator fun invoke(...)` **扩展**直接调用函数本身，而不是访问 `.invoke` 成员。

## 有意放宽的类型

| 成员 | Kotlin 类型 | 原因 |
| --- | --- | --- |
| `AnimationParams.modifier` / `StaggerParams.modifier` / `DefaultsParams.modifier` | `TweenModifier = (Double) -> JsAny` | 上游返回 `number \| string` |
| `TimerParams.loop` / `autoplay`、`DefaultsParams.autoplay` | `JsAny` | 上游把字面量联合与 `ScrollObserver` 混在同一字段 |
| `DraggableParams.container` / `snap` / `cursor` / `dragThreshold` | `JsAny` | 值、数组、参数对象或回调；对象分支有类型化辅助函数 |
| `ScrollObserverParams.enter` / `leave` / `axis` | `JsAny` | 阈值、参数对象或回调；`scrollThresholdParam` / `ScrollThresholdValue` / `axis(...)` 已类型化 |
| `utils.randomPick` / `shuffle` / `get` | `JsAny` / `Array<JsAny>` | 上游对元素类型和 DOM/JS 目标类型是泛型的 |

每一条都记在 `docs/development/technical-decisions.md`。
