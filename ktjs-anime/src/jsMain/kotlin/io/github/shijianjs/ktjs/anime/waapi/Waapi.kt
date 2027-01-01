package io.github.shijianjs.ktjs.anime.waapi

import io.github.shijianjs.ktjs.anime.core.EasingParam
import io.github.shijianjs.ktjs.anime.core.ScrollObserver
import io.github.shijianjs.ktjs.anime.core.TargetsParam
import io.github.shijianjs.ktjs.anime.core.putProperty
import js.objects.unsafeJso
import kotlin.js.JsAny
import kotlin.js.JsName
import kotlin.js.Promise
import kotlin.js.unsafeCast
import web.dom.Element
import web.animations.Animation

/** Options of one WAAPI tween, upstream `WAAPITweenOptions`. */
external interface WAAPITweenOptions {
    /** End value, or a keyframe array. */
    var to: JsAny?

    /** Start value, or a keyframe array. */
    var from: JsAny?

    /** Duration in milliseconds. */
    var duration: JsAny?

    /** Delay in milliseconds. */
    var delay: JsAny?

    /** CSS easing string. */
    var ease: JsAny?

    /** Composite operation. */
    var composition: String?
}

/** Builds a [WAAPITweenOptions] object. */
fun waapiTweenOptions(build: WAAPITweenOptions.() -> Unit): WAAPITweenOptions = unsafeJso(build)

/** Options of a WAAPI animation, upstream `WAAPIAnimationOptions`. */
external interface WAAPIAnimationOptions {
    /** Number of loops, or `true` for infinite. */
    var loop: JsAny?

    /** Whether playback starts reversed. */
    var `Reversed`: Boolean?

    /** Whether playback alternates direction on loops. */
    var `Alternate`: Boolean?

    /** Whether playback starts automatically, optionally tied to a [ScrollObserver]. */
    var autoplay: JsAny?

    /** Playback speed multiplier. */
    var playbackRate: Double?

    /** Duration in milliseconds. */
    var duration: JsAny?

    /** Delay in milliseconds. */
    var delay: JsAny?

    /** Easing of the animation. */
    var ease: JsAny?

    /** Composite operation. */
    var composition: String?

    /** Whether the final styles persist. */
    var persist: Boolean?

    /** Called when the animation completes. */
    var onComplete: ((WAAPIAnimation) -> Unit)?
}

/** Parameters of `waapi.animate`, upstream `WAAPIAnimationParams`. */
external interface WAAPIAnimationParams : WAAPIAnimationOptions

/** Builds a [WAAPIAnimationParams] object. */
fun waapiAnimationParams(build: WAAPIAnimationParams.() -> Unit): WAAPIAnimationParams = unsafeJso(build)

/** Sets an animated CSS property of [WAAPIAnimationParams] to a plain value. */
fun WAAPIAnimationParams.property(name: String, value: JsAny) {
    putProperty(this, name, value)
}

/** Sets an animated CSS property of [WAAPIAnimationParams] to a [WAAPITweenOptions] object. */
fun WAAPIAnimationParams.property(name: String, options: WAAPITweenOptions) {
    putProperty(this, name, options.unsafeCast<JsAny>())
}

/**
 * An animation driven by the browser's WAAPI, upstream `class WAAPIAnimation`.
 *
 * Created with [io.github.shijianjs.ktjs.anime.waapiAnimate].
 */
external class WAAPIAnimation {
    /** DOM targets of the animation. */
    var targets: Array<Element>

    /** Underlying browser Animation objects. */
    var animations: Array<Animation>

    /** Control animation aggregating the individual animations. */
    var controlAnimation: Animation

    /** Called when the animation completes. */
    var onComplete: ((WAAPIAnimation) -> Unit)?

    /** Whether the animation has completed. */
    var completed: Boolean

    /** Whether the animation is paused. */
    var paused: Boolean

    /** Whether playback is reversed. */
    var reversed: Boolean

    /** Whether final styles persist. */
    var persist: Boolean

    /** Playback speed multiplier. */
    var speed: Double

    /** Total duration in milliseconds. */
    val duration: Double

    /** Current playhead in milliseconds. */
    var currentTime: Double

    /** Playback progress in the `0..1` range. */
    var progress: Double

    /** Runs [callback] for each browser Animation, or applies a string command. */
    @JsName("forEach")
    fun forEach(callback: (Animation) -> JsAny): WAAPIAnimation

    /** Applies a string command to each browser Animation. */
    @JsName("forEach")
    fun forEach(command: String): WAAPIAnimation

    /** Resumes playback. */
    fun resume(): WAAPIAnimation

    /** Pauses playback. */
    fun pause(): WAAPIAnimation

    /** Reverses playback direction. */
    fun alternate(): WAAPIAnimation

    /** Plays the animation. */
    fun play(): WAAPIAnimation

    /** Reverses and plays the animation. */
    fun reverse(): WAAPIAnimation

    /** Seeks to [time] in milliseconds. */
    @JsName("seek")
    fun seek(time: Double): WAAPIAnimation

    /** Seeks to [time], optionally muting callbacks. */
    @JsName("seek")
    fun seek(time: Double, muteCallbacks: Boolean): WAAPIAnimation

    /** Restarts the animation. */
    fun restart(): WAAPIAnimation

    /** Commits the computed styles to the targets. */
    fun commitStyles(): WAAPIAnimation

    /** Completes the animation immediately. */
    fun complete(): WAAPIAnimation

    /** Cancels the animation. */
    fun cancel(): WAAPIAnimation

    /** Reverts the animation and its styles. */
    fun revert(): WAAPIAnimation

    /** Promise that settles when the animation completes. */
    fun then(callback: ((WAAPIAnimation) -> Unit)?): Promise<WAAPIAnimation>
}

/** `anime.waapi`: the WAAPI entry point, upstream `export namespace waapi` in `waapi.js`. */
external interface WaapiNamespace {
    /** Animates [targets] with the browser's WAAPI. */
    fun animate(targets: TargetsParam, params: WAAPIAnimationParams): WAAPIAnimation

    /** Converts an easing function into a CSS `linear()` timing function string. */
    @JsName("convertEase")
    fun convertEase(fn: (Double) -> Double): String

    /** Converts an easing function with [samples] samples into a CSS `linear()` string. */
    @JsName("convertEase")
    fun convertEase(fn: (Double) -> Double, samples: Double): String
}

/** Converts an [EasingParam] function into a CSS `linear()` timing function. */
fun WaapiNamespace.convertEase(ease: EasingParam, samples: Double = 100.0): String =
    convertEase(ease.unsafeCast<(Double) -> Double>(), samples)
