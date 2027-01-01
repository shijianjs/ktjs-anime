---
slug: /intro
sidebar_position: 1
title: Introduction
---

# Introduction

`ktjs-anime` is a Kotlin/JS wrapper for [`animejs`](https://github.com/juliangarnier/anime) from [anime.js](https://github.com/juliangarnier/anime) 5.1.0: every type and member of
the upstream `.d.ts` files becomes an `external` declaration the compiler checks, with no
`dynamic` fallback.

The wrapped surface is the complete public entry point of `animejs` 5: `animate()`, `createTimeline()`, `createTimer()`, `createAnimatable()`, `createDraggable()`, `createScope()`, `createLayout()`, `onScroll()`, `stagger()`, the `JSAnimation` / `Timeline` / `Timer` / `Animatable` / `Draggable` / `Scope` / `ScrollObserver` / `AutoLayout` / `TextSplitter` / `WAAPIAnimation` classes, and the `utils`, `easings`, `svg`, `text`, `waapi`, `engine` and `globals` namespaces.

```mermaid
flowchart LR
    NPM["animejs 5.1.0, one npm package"] --> API["animate / createTimeline / createTimer / stagger"]
    NPM --> CLASS["JSAnimation / Timeline / Timer"]
    NPM --> UTILS["anime.utils"]
    NPM --> EAS["anime.easings and eases"]
    API --> K["io.github.shijianjs.ktjs.anime<br/>with core / utils / easings / svg / text / waapi sub-packages"]
    CLASS --> K
    UTILS --> K
    EAS --> K
    MORE --> K
```

## What is wrapped

| Module | Gradle artifact | Upstream |
| --- | --- | --- |
| `ktjs-anime` | `io.github.shijianjs:ktjs-anime` | `animejs` 5.1.0 (one npm package) |

One npm package means one Kotlin package (`io.github.shijianjs.ktjs.anime`) with sub-packages, not one Gradle module per upstream sub-directory.

## License

The wrapper itself is MIT. The upstream `animejs` license differs from it — read the
[license notes](license.md) before shipping it commercially.

## Where to go next

- [Getting started](getting-started.md) — add the dependency, make the first call.
- [API overview](api-overview.md) — package layout, type mapping conventions, common patterns.
- [Demo](demo.md) — see it running in the browser.
