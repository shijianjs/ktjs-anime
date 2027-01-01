package io.github.shijianjs.ktjs.anime.core

import js.objects.unsafeJso
import js.reflect.Reflect
import kotlin.js.JsAny
import kotlin.js.unsafeCast

/** Registers a tweenable property with [type] and [defaultValue], upstream `TweakRegister`. */
external interface TweakRegister {
    /** Name of the property or ease to register. */
    var type: String

    /** Default value used when the target does not define the property. */
    var defaultValue: JsAny?
}

/** Builds a [TweakRegister] for a custom property. */
fun TweakRegister(type: String, defaultValue: JsAny): TweakRegister = unsafeJso {
    this.type = type
    this.defaultValue = defaultValue
}

/** Wraps a number as a [TweakRegister] placeholder for position arguments. */
fun TweakRegister(type: String, defaultValue: Double): TweakRegister =
    TweakRegister(type, defaultValue.unsafeCast<JsAny>())

/** A function computing a tween value per target, upstream `FunctionValue`. */
typealias FunctionValue = (Target?, Double?, Array<Target>?, JsAny?) -> JsAny

/** Modifies a numeric tween value before it is applied, upstream `TweenModifier`. */
typealias TweenModifier = (Double) -> JsAny

/** A value or a `[from, to]` pair, upstream `TweenPropValue`. */
external interface TweenPropValue

/** Wraps a single value as a [TweenPropValue]. */
fun TweenPropValue(value: TweenParamValue): TweenPropValue = value.unsafeCast<TweenPropValue>()

/** Wraps a `[from, to]` pair as a [TweenPropValue]. */
fun TweenPropValue(from: TweenParamValue, to: TweenParamValue): TweenPropValue =
    arrayOf(from, to).unsafeCast<TweenPropValue>()

/** Per-property options of a tween or keyframe, upstream `TweenParamsOptions`. */
external interface TweenParamsOptions {
    /** Whether callbacks are muted. */
    var muted: Boolean?

    /** Duration of the tween in milliseconds, or a per-target function. */
    var duration: TweenParamValue?

    /** Delay of the tween in milliseconds, or a per-target function. */
    var delay: TweenParamValue?

    /** Easing of the tween. */
    var ease: EasingParam?

    /** Modifies each value before it is applied. */
    var modifier: TweenModifier?

    /** Composition mode: `"none"`, `"replace"` or `"blend"`. */
    var composition: String?
}

/** Options of a percentage keyframe, upstream `PercentageKeyframeOptions`. */
external interface PercentageKeyframeOptions {
    /** Easing applied to this keyframe. */
    var ease: EasingParam?
}

/** One percentage keyframe, upstream `PercentageKeyframeParams`. */
external interface PercentageKeyframeParams

/** Sets the animated property [name] of a percentage keyframe to [value]. */
fun PercentageKeyframeParams.property(name: String, value: TweenParamValue) {
    putProperty(this, name, value.unsafeCast<JsAny>())
}

/** Sets the easing of a percentage keyframe. */
var PercentageKeyframeParams.keyframeEase: EasingParam?
    get() = Reflect.get(this, "ease").unsafeCast<EasingParam?>()
    set(value) { putProperty(this, "ease", value.unsafeCast<JsAny>()) }

/** Percentage keyframes, upstream `PercentageKeyframes = Record<string, PercentageKeyframeParams & { ease? }>`. */
external interface PercentageKeyframes

/** Sets the `percentage` keyframe (for example `"50%"`) to [build]. */
fun percentageKeyframes(build: PercentageKeyframes.() -> Unit): PercentageKeyframes = unsafeJso(build)

/** Adds a keyframe at [percentage] to [PercentageKeyframes]. */
fun PercentageKeyframes.keyframe(percentage: String, build: PercentageKeyframeParams.() -> Unit) {
    val frame = unsafeJso<PercentageKeyframeParams>(build)
    putProperty(this, percentage, frame.unsafeCast<JsAny>())
}

/** One entry of a duration-based keyframe list, upstream `DurationKeyframes[number]`. */
external interface DurationKeyframeParams : TweenParamsOptions

/** Builds a [DurationKeyframeParams] object. */
fun durationKeyframe(build: DurationKeyframeParams.() -> Unit): DurationKeyframeParams = unsafeJso(build)

/** Sets the animated property [name] of a duration keyframe. */
fun DurationKeyframeParams.property(name: String, value: TweenParamValue) {
    putProperty(this, name, value.unsafeCast<JsAny>())
}

/** Duration-based keyframes, upstream `DurationKeyframes`. */
typealias DurationKeyframes = Array<DurationKeyframeParams>

/** Builds a [DurationKeyframes] array from [frames]. */
fun durationKeyframes(vararg frames: DurationKeyframeParams): DurationKeyframes = arrayOf(*frames)

/** Keyframes of an animation, upstream `PercentageKeyframes | DurationKeyframes`. */
external interface Keyframes

/** Wraps percentage keyframes as [Keyframes]. */
fun Keyframes(frames: PercentageKeyframes): Keyframes = frames.unsafeCast<Keyframes>()

/** Wraps duration keyframes as [Keyframes]. */
fun Keyframes(frames: DurationKeyframes): Keyframes = frames.unsafeCast<Keyframes>()

/** Metadata accepted by `utils.set` alongside a value, upstream `SetValueMetadata`. */
external interface SetValueMetadata {
    /** Minimum value of a widget. */
    var min: Double?

    /** Maximum value of a widget. */
    var max: Double?

    /** Step of a widget. */
    var step: Double?

    /** Options of a widget. */
    var options: Array<JsAny>?
}

/** Builds [SetValueMetadata]. */
fun setValueMetadata(build: SetValueMetadata.() -> Unit): SetValueMetadata = unsafeJso(build)

/** Parameters accepted by `utils.set` and `Timeline.set`, upstream `SetParams`. */
external interface SetParams : TimerParams {
    /** Easing of the whole set. */
    var ease: EasingParam?

    /** Keyframes to apply. */
    var keyframes: JsAny?
}

/** Builds a [SetParams] object. */
fun setParams(build: SetParams.() -> Unit): SetParams = unsafeJso(build)

/** Sets the animated property [name] of [SetParams] to [value]. */
fun SetParams.property(name: String, value: TweenParamValue) {
    putProperty(this, name, value.unsafeCast<JsAny>())
}

/** Sets the animated property [name] of [SetParams] to a [TweenKeyValue]. */
fun SetParams.property(name: String, value: TweenKeyValue) {
    putProperty(this, name, value.unsafeCast<JsAny>())
}

/** Sets the animated property [name] of [SetParams] to widget [metadata]. */
fun SetParams.property(name: String, metadata: SetValueMetadata) {
    putProperty(this, name, metadata.unsafeCast<JsAny>())
}

/** Identity and mute flags of a timeline call or sync, upstream `TimelineMarkerParams`. */
external interface TimelineMarkerParams {
    /** Marker id. */
    var id: JsAny?

    /** Whether callbacks are muted. */
    var muted: Boolean?
}

/** Parameters of a timeline `call`, upstream `TimelineCallParams`. */
external interface TimelineCallParams : TimelineMarkerParams {
    /** Callback to run at the timeline position. */
    var callback: (Timeline) -> Unit
}

/** Builds a [TimelineCallParams] object. */
fun timelineCallParams(build: TimelineCallParams.() -> Unit): TimelineCallParams = unsafeJso(build)

/** Target(s) that a timeline can synchronise, upstream `TimelineSyncTarget`. */
external interface TimelineSyncTarget

/** Wraps a timer or animation as a [TimelineSyncTarget]. */
fun TimelineSyncTarget(timer: Timer): TimelineSyncTarget = timer.unsafeCast<TimelineSyncTarget>()

/** Parameters of a timeline `sync`, upstream `TimelineSyncParams`. */
external interface TimelineSyncParams : TimelineMarkerParams {
    /** Target or targets to sync. */
    var target: JsAny?
}

/** Builds a [TimelineSyncParams] object. */
fun timelineSyncParams(build: TimelineSyncParams.() -> Unit): TimelineSyncParams = unsafeJso(build)
