package io.github.shijianjs.ktjs.anime

import io.github.shijianjs.ktjs.anime.core.AnimatableObject
import io.github.shijianjs.ktjs.anime.core.AnimatableParams
import io.github.shijianjs.ktjs.anime.core.AnimationParams
import io.github.shijianjs.ktjs.anime.core.AutoLayout
import io.github.shijianjs.ktjs.anime.core.AutoLayoutParams
import io.github.shijianjs.ktjs.anime.core.Draggable
import io.github.shijianjs.ktjs.anime.core.DraggableParams
import io.github.shijianjs.ktjs.anime.core.Engine
import io.github.shijianjs.ktjs.anime.core.Globals
import io.github.shijianjs.ktjs.anime.core.JSAnimation
import io.github.shijianjs.ktjs.anime.core.Scope
import io.github.shijianjs.ktjs.anime.core.ScopeParams
import io.github.shijianjs.ktjs.anime.core.ScrollObserver
import io.github.shijianjs.ktjs.anime.core.ScrollObserverParams
import io.github.shijianjs.ktjs.anime.core.StaggerFunction
import io.github.shijianjs.ktjs.anime.core.StaggerParams
import io.github.shijianjs.ktjs.anime.core.StaggerValue
import io.github.shijianjs.ktjs.anime.core.TargetsParam
import io.github.shijianjs.ktjs.anime.core.Timer
import io.github.shijianjs.ktjs.anime.core.TimerParams
import io.github.shijianjs.ktjs.anime.core.Timeline
import io.github.shijianjs.ktjs.anime.core.TimelineParams
import io.github.shijianjs.ktjs.anime.easings.Easings
import io.github.shijianjs.ktjs.anime.svg.SvgNamespace
import io.github.shijianjs.ktjs.anime.text.TextNamespace
import io.github.shijianjs.ktjs.anime.utils.AnimeUtils
import io.github.shijianjs.ktjs.anime.waapi.WaapiNamespace
import js.objects.unsafeJso
import kotlin.js.JsAny
import kotlin.js.JsModule
import kotlin.js.JsName
import kotlin.js.unsafeCast

/*
 * The `animejs` module namespace.
 *
 * anime.js 5 is an ES module with named exports and no default export. Kotlin/JS turns an
 * `@JsModule` + `@JsName` *function declaration* into a default import, which webpack rejects
 * ("export 'default' was not found"), while an `@JsModule` external *object* becomes a namespace
 * import (`import * as animejs from 'animejs'`). Every entry point is therefore a member of this
 * object.
 *
 * Upstream treats a missing parameter object as `{}` (`constructor(parameters = {})`), so an explicit
 * `null` must never be forwarded: destructuring `null` throws. The empty overloads are separate
 * members bound to the same JavaScript function with zero arguments.
 */
@JsModule("animejs")
external object AnimeNamespace {
    /** Creates an animation running [parameters] on [targets]. */
    fun animate(targets: TargetsParam, parameters: AnimationParams): JSAnimation

    /** Creates a timeline configured by [parameters]. */
    @JsName("createTimeline")
    fun createTimeline(parameters: TimelineParams): Timeline

    /** Creates an empty timeline. */
    @JsName("createTimeline")
    fun createTimelineEmpty(): Timeline

    /** Creates a timer configured by [parameters]. */
    @JsName("createTimer")
    fun createTimer(parameters: TimerParams): Timer

    /** Creates an empty timer. */
    @JsName("createTimer")
    fun createTimerEmpty(): Timer

    /** Creates an animatable property wrapper over [targets]. */
    fun createAnimatable(targets: TargetsParam, parameters: AnimatableParams): AnimatableObject

    /** Creates a draggable controller configured by [parameters]. */
    @JsName("createDraggable")
    fun createDraggable(targets: TargetsParam, parameters: DraggableParams): Draggable

    /** Creates a draggable controller with default parameters. */
    @JsName("createDraggable")
    fun createDraggable(targets: TargetsParam): Draggable

    /** Creates a scope configured by [parameters]. */
    @JsName("createScope")
    fun createScope(parameters: ScopeParams): Scope

    /** Creates an empty scope. */
    @JsName("createScope")
    fun createScopeEmpty(): Scope

    /** Creates a scroll observer configured by [parameters]. */
    @JsName("onScroll")
    fun onScroll(parameters: ScrollObserverParams): ScrollObserver

    /** Creates a default scroll observer. */
    @JsName("onScroll")
    fun onScrollEmpty(): ScrollObserver

    /** Creates an auto layout for [root] with [params]. */
    @JsName("createLayout")
    fun createLayout(root: JsAny, params: AutoLayoutParams): AutoLayout

    /** Creates an auto layout for [root] with default parameters. */
    @JsName("createLayout")
    fun createLayout(root: JsAny): AutoLayout

    /** Stagger helper spreading [value] across the targets. */
    fun stagger(value: StaggerValue, params: StaggerParams): StaggerFunction

    /** `anime.utils`: number, target and time helpers. */
    val utils: AnimeUtils

    /** `anime.easings`: easing factories and the built-in eases. */
    val easings: Easings

    /** `anime.svg`: drawable, motion path and morph helpers. */
    val svg: SvgNamespace

    /** `anime.text`: splitText and scrambleText helpers. */
    val text: TextNamespace

    /** `anime.waapi`: native Web Animations API entry point. */
    val waapi: WaapiNamespace

    /** The global animation engine. */
    val engine: Engine

    /** Global animation settings. */
    val globals: Globals

    /** The upstream anime.js version string. */
    val version: String

    /** Active scroll containers. */
    val scrollContainers: JsAny
}

/** `anime.utils`: number, target and time helpers. */
val animeUtils: AnimeUtils get() = AnimeNamespace.utils

/** `anime.easings`: easing factories and the built-in eases. */
val animeEasings: Easings get() = AnimeNamespace.easings

/** `anime.svg`: drawable, motion path and morph helpers. */
val animeSvg: SvgNamespace get() = AnimeNamespace.svg

/** `anime.text`: splitText and scrambleText helpers. */
val animeText: TextNamespace get() = AnimeNamespace.text

/** `anime.waapi`: native Web Animations API entry point. */
val animeWaapi: WaapiNamespace get() = AnimeNamespace.waapi

/** The global animation engine. */
val animeEngine: Engine get() = AnimeNamespace.engine

/** Global animation settings. */
val animeGlobals: Globals get() = AnimeNamespace.globals

/** The upstream anime.js version string. */
val animeVersion: String get() = AnimeNamespace.version

/** Creates an animation running [parameters] on [targets]. */
fun animate(targets: TargetsParam, parameters: AnimationParams): JSAnimation =
    AnimeNamespace.animate(targets, parameters)

/** Creates an empty timeline. */
fun createTimeline(): Timeline = AnimeNamespace.createTimelineEmpty()

/** Creates a timeline configured by [parameters]. */
fun createTimeline(parameters: TimelineParams): Timeline = AnimeNamespace.createTimeline(parameters)

/** Creates an empty timer. */
fun createTimer(): Timer = AnimeNamespace.createTimerEmpty()

/** Creates a timer configured by [parameters]. */
fun createTimer(parameters: TimerParams): Timer = AnimeNamespace.createTimer(parameters)

/** Creates an animatable property wrapper over [targets]. */
fun createAnimatable(targets: TargetsParam, parameters: AnimatableParams = animatableParams {}): AnimatableObject =
    AnimeNamespace.createAnimatable(targets, parameters)

/** Creates a draggable controller configured by [parameters]. */
fun createDraggable(targets: TargetsParam, parameters: DraggableParams): Draggable =
    AnimeNamespace.createDraggable(targets, parameters)

/** Creates a draggable controller with default parameters. */
fun createDraggable(targets: TargetsParam): Draggable = AnimeNamespace.createDraggable(targets)

/** Creates a scope configured by [parameters]. */
fun createScope(parameters: ScopeParams): Scope = AnimeNamespace.createScope(parameters)

/** Creates an empty scope. */
fun createScope(): Scope = AnimeNamespace.createScopeEmpty()

/** Creates a scroll observer configured by [parameters]. */
fun onScroll(parameters: ScrollObserverParams): ScrollObserver = AnimeNamespace.onScroll(parameters)

/** Creates a default scroll observer. */
fun onScroll(): ScrollObserver = AnimeNamespace.onScrollEmpty()

/** Creates an auto layout for [root]. */
fun createLayout(root: JsAny, params: AutoLayoutParams): AutoLayout = AnimeNamespace.createLayout(root, params)

/** Creates an auto layout for [root] with default parameters. */
fun createLayout(root: JsAny): AutoLayout = AnimeNamespace.createLayout(root)

/** Animates [targets] with the browser's WAAPI. */
fun waapiAnimate(targets: TargetsParam, params: io.github.shijianjs.ktjs.anime.waapi.WAAPIAnimationParams) =
    AnimeNamespace.waapi.animate(targets, params)

/** Stagger helper spreading [value] across the targets. */
fun stagger(value: Double, params: StaggerParams = staggerParams {}): StaggerFunction =
    AnimeNamespace.stagger(StaggerValue(value), params)

/** Stagger helper for string values. */
fun stagger(value: String, params: StaggerParams = staggerParams {}): StaggerFunction =
    AnimeNamespace.stagger(StaggerValue(value), params)

/** Stagger helper for `[from, to]` range values. */
fun stagger(value: List<Double>, params: StaggerParams = staggerParams {}): StaggerFunction =
    AnimeNamespace.stagger(StaggerValue(value), params)

/** Stagger helper for `[from, to]` string range values. */
fun stagger(value: List<String>, params: StaggerParams = staggerParams {}): StaggerFunction =
    AnimeNamespace.stagger(StaggerValue(value), params)

/** Builds an [AnimationParams] object. */
fun animationParams(build: AnimationParams.() -> Unit): AnimationParams = unsafeJso(build)

/** Builds a [TimelineParams] object. */
fun timelineParams(build: TimelineParams.() -> Unit): TimelineParams = unsafeJso(build)

/** Builds a [TimerParams] object. */
fun timerParams(build: TimerParams.() -> Unit): TimerParams = unsafeJso(build)

/** Builds a [StaggerParams] object. */
fun staggerParams(build: StaggerParams.() -> Unit): StaggerParams = unsafeJso(build)

/** Builds an [AnimatableParams] object. */
fun animatableParams(build: AnimatableParams.() -> Unit): AnimatableParams = unsafeJso(build)
