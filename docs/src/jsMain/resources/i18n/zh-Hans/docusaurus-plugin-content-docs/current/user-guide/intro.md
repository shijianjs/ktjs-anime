---
slug: /intro
sidebar_position: 1
title: 简介
---

# 简介

`ktjs-anime` 是 [anime.js](https://github.com/juliangarnier/anime) 生态里 `animejs` 5.1.0 的 Kotlin/JS wrapper：上游
`.d.ts` 里的每个类型和成员都落成可被编译器检查的 `external` 声明，不靠 `dynamic` 兜底。

封装范围是 `animejs` 5 的完整公开入口：`animate()`、`createTimeline()`、`createTimer()`、`createAnimatable()`、`createDraggable()`、`createScope()`、`createLayout()`、`onScroll()`、`stagger()`，`JSAnimation` / `Timeline` / `Timer` / `Animatable` / `Draggable` / `Scope` / `ScrollObserver` / `AutoLayout` / `TextSplitter` / `WAAPIAnimation` 类，以及 `utils`、`easings`、`svg`、`text`、`waapi`、`engine`、`globals` 命名空间。

```mermaid
flowchart LR
    NPM["animejs 5.1.0，一个 npm 包"] --> API["animate / createTimeline / createTimer / stagger"]
    NPM --> CLASS["JSAnimation / Timeline / Timer"]
    NPM --> UTILS["anime.utils"]
    NPM --> EAS["anime.easings 与 eases"]
    NPM --> MORE["createAnimatable / createDraggable / createScope<br/>onScroll / createLayout / svg / text / waapi / engine"]
    API --> K["io.github.shijianjs.ktjs.anime<br/>含 core / utils / easings / svg / text / waapi 子包"]
    CLASS --> K
    UTILS --> K
    EAS --> K
    MORE --> K
```

## 封装了哪些包

| 模块 | Gradle 坐标 | 上游 |
| --- | --- | --- |
| `ktjs-anime` | `io.github.shijianjs:ktjs-anime` | `animejs` 5.1.0（单个 npm 包） |

一个 npm 包对应一个 Kotlin 包（`io.github.shijianjs.ktjs.anime`）及其子包，而不是每个上游子目录一个 Gradle 模块。

## 许可证

wrapper 自身是 MIT。上游 `animejs` 的许可证与 wrapper 不同，商用前请读
[许可证说明](license.md)。

## 接下来

- [快速开始](getting-started.md) — 加依赖、写第一个调用。
- [API 概览](api-overview.md) — 包结构、类型映射约定、常用写法。
- [演示页](demo.md) — 浏览器里直接看效果。
