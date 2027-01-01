---
sidebar_position: 3
title: API overview
---

# API overview

## Package layout

| Package | Contents |
| --- | --- |
| `io.github.shijianjs.ktjs.anime` | `AnimeNamespace`, `animate`, `createTimeline`, `createTimer`, `createAnimatable`, `createDraggable`, `createScope`, `onScroll`, `createLayout`, `waapiAnimate`, `stagger`, `animeUtils` / `animeEasings` / `animeSvg` / `animeText` / `animeWaapi` / `animeEngine` / `animeVersion` and the `unsafeJso` params builders |
| `…anime.core` | `Timer`, `JSAnimation`, `Timeline`, `Animatable`, `Draggable`, `Scope`, `ScrollObserver`, `AutoLayout`, `Engine`, `Globals`, their parameter interfaces and builders, keyframes (`PercentageKeyframes`, `DurationKeyframes`, `Keyframes`, `TweakRegister`), union types (`TargetsParam`, `EasingParam`, `TimelinePosition`, `TweenParamValue`, `StaggerUse`, `StaggerJitter`, `StaggerSeed`) and the `property` / `tweenKeyValue` helpers |
| `…anime.utils` | `anime.utils`: number, random, target and time helpers, including `snap` with its array branch, typed `get` / `set` overloads, `createSeededRandom` and `parseColor` |
| `…anime.easings` | `anime.easings` (`spring`, `cubicBezier`, `steps`, `linear`, `irregular`, `parseEaseString`, `parseEase`) and the complete `eases` set including `outIn*` / `inOut*` families |
| `…anime.svg` | `anime.svg`: `createDrawable`, `createMotionPath`, `morphTo`, `MotionPath`, `DrawableSVGGeometry` |
| `…anime.text` | `anime.text`: `TextSplitter`, `splitText`, `split`, `scrambleText`, `ScrambleTextParams`, `TextSplitterParams` |
| `…anime.waapi` | `anime.waapi`: `WAAPIAnimation`, `waapi.animate`, `convertEase`, `WAAPIAnimationParams`, `WAAPITweenOptions` |

```mermaid
flowchart LR
    ROOT["io.github.shijianjs.ktjs.anime<br/>animate / createTimeline / createTimer / createAnimatable /<br/>createDraggable / createScope / onScroll / createLayout / stagger"] --> CORE["…anime.core<br/>Timer / JSAnimation / Timeline / Animatable / Draggable /<br/>Scope / ScrollObserver / AutoLayout / Engine, keyframes, unions"]
    CORE --> UTILS["…anime.utils<br/>clamp / snap / lerp / mapRange / random / get / set / sync …"]
    CORE --> EAS["…anime.easings<br/>spring / cubicBezier / steps / linear / irregular, eases, parseEaseString"]
    CORE --> SVG["…anime.svg / text / waapi<br/>SVG paths, splitText / scrambleText, WAAPI animations"]
```

## Conventions this wrapper follows

- A union type is one opaque interface plus one factory per branch: `TargetsParam("#app")`,
  `TargetsParam(Target(element))`, `TargetsParam(arrayOf(…))`, `EasingParam("outQuad")`,
  `TimelinePosition(500.0)` / `TimelinePosition("+=200")`, `TweenParamValue(800.0)`,
  `Keyframes(percentageKeyframes { … })`, `StaggerUse { _, i, _ -> i }`, `StaggerJitter(5.0, 10.0)`,
  `StaggerSeed(42.0)`.
- Parameter objects are `unsafeJso` builders. Animated property names are index-signature keys, so
  they go through `property(name, value)` instead of a Kotlin field.
- Optional upstream parameters are separate overloads rather than `null`: anime.js destructures its
  parameter object with `= {}`, and an explicit `null` throws. `createTimeline()` and
  `createTimer()` therefore bind the same JavaScript function with zero arguments.
- Members that upstream declares as accessor pairs are plain `var`s — in JavaScript a getter/setter
  pair *is* one property.
- `external` classes cannot redeclare a parent member with a narrower return type unless the parent
  member is `open`; `stretch`, `revert` and `then` are declared `open` on `Timer` so `JSAnimation`
  and `Timeline` can return themselves.
- Callable JS function objects (`AnimatableProperty`, `SeededRandom`) are external interfaces with
  `operator fun invoke(...)` **extension** functions that call the function object itself, not a
  `.invoke` member.

## What is deliberately typed loosely

| Member | Kotlin type | Why |
| --- | --- | --- |
| `AnimationParams.modifier` / `StaggerParams.modifier` / `DefaultsParams.modifier` | `TweenModifier = (Double) -> JsAny` | upstream returns `number \| string` |
| `TimerParams.loop` / `autoplay`, `DefaultsParams.autoplay` | `JsAny` | upstream mixes `boolean \| number` with `ScrollObserver` |
| `DraggableParams.container` / `snap` / `cursor` / `dragThreshold` | `JsAny` | value, array, params object or callback; `draggableParams` has typed helpers for the object branches |
| `ScrollObserverParams.enter` / `leave` / `axis` | `JsAny` | threshold, params object or callback; `scrollThresholdParam` / `ScrollThresholdValue` / `axis(...)` are typed |
| `utils.randomPick` / `shuffle` / `get` | `JsAny` / `Array<JsAny>` | upstream is generic over the item type and DOM/JS target kinds |

Each of these is recorded in `docs/development/technical-decisions.md`.
