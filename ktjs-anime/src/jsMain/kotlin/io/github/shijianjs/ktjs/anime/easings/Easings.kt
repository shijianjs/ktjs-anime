package io.github.shijianjs.ktjs.anime.easings

import io.github.shijianjs.ktjs.anime.core.EasingParam
import io.github.shijianjs.ktjs.anime.core.JSAnimation
import js.objects.Record
import js.objects.unsafeJso
import kotlin.js.JsName

/** Parameters of a [Spring], upstream `SpringParams`. */
external interface SpringParams {
    /** Mass, defaults to `1`. */
    var mass: Double?

    /** Stiffness, defaults to `100`. */
    var stiffness: Double?

    /** Damping, defaults to `10`. */
    var damping: Double?

    /** Initial velocity, defaults to `0`. */
    var velocity: Double?

    /** Initial bounce, defaults to `0`. */
    var bounce: Double?

    /** Perceived duration, defaults to `0`. */
    var duration: Double?

    /** Called when the spring current time reaches the perceived duration. */
    var onComplete: ((JSAnimation) -> Unit)?
}

/** Builds a [SpringParams] object. */
fun springParams(build: SpringParams.() -> Unit): SpringParams = unsafeJso(build)

/**
 * A spring easing, upstream `class Spring`.
 *
 * A spring is a stateful easing: every animation using it drives the same solver.
 */
external class Spring {
    /** Called when the spring reaches its perceived duration. */
    var onComplete: ((JSAnimation) -> Unit)?

    /** Easing function produced by the solver. */
    val ease: (Double) -> Double

    /** Solves the spring position at [time] in milliseconds. */
    fun solve(time: Double): Double

    /** Mass of the spring. */
    var mass: Double

    /** Stiffness of the spring. */
    var stiffness: Double

    /** Damping of the spring. */
    var damping: Double

    /** Initial velocity of the spring. */
    var velocity: Double

    /** Initial bounce of the spring. */
    var bounce: Double

    /** Perceived duration of the spring. */
    var duration: Double
}

/** The easing factories of `anime.easings`. */
external interface Easings {
    /** Builds a spring easing with default parameters. */
    fun spring(): Spring

    /** Builds a spring easing from [parameters]. */
    fun spring(parameters: SpringParams): Spring

    /** Builds a cubic-bezier easing with the default control points. */
    fun cubicBezier(): (Double) -> Double

    /** Builds a cubic-bezier easing from the four control point coordinates. */
    fun cubicBezier(mX1: Double, mY1: Double, mX2: Double, mY2: Double): (Double) -> Double

    /** Builds a steps easing with two steps starting at the end. */
    fun steps(): (Double) -> Double

    /** Builds a steps easing with [steps] steps. */
    fun steps(steps: Double): (Double) -> Double

    /** Builds a steps easing with [steps] steps, optionally starting at the first step. */
    fun steps(steps: Double, fromStart: Boolean): (Double) -> Double

    /** Builds a linear easing from the given points. */
    fun linear(point: Double, vararg points: Double): (Double) -> Double

    /** Builds an irregular easing with the default sample count. */
    fun irregular(): (Double) -> Double

    /** Builds an irregular easing from [length] samples with [randomness]. */
    fun irregular(length: Double, randomness: Double): (Double) -> Double

    /** Parses an easing name such as `"outBack(2)"` into an easing function. */
    fun parseEaseString(string: String): (Double) -> Double

    /** Parses any [EasingParam] into an easing function. */
    fun parseEase(ease: EasingParam): (Double) -> Double

    /** Easing modifiers keyed by name, upstream `easeTypes`. */
    val easeTypes: Record<String, (Double) -> Double>

    /** The built-in easing functions, upstream `eases`. */
    val eases: EaseFunctions
}

/** The complete built-in easing set, upstream `EasesFunctions`. */
external interface EaseFunctions {
    /** Linear easing. */
    val linear: (Double) -> Double

    /** No easing, the value jumps to its end value. */
    val none: (Double) -> Double

    /** Power easing factory, upstream `in(power)`. */
    @JsName("in")
    val inPower: (Double) -> (Double) -> Double

    /** Power easing factory, upstream `out(power)`. */
    val outPower: (Double) -> (Double) -> Double

    /** Power easing factory, upstream `inOut(power)`. */
    val inOutPower: (Double) -> (Double) -> Double

    /** Power easing factory, upstream `outIn(power)`. */
    @JsName("outIn")
    val outInPower: (Double) -> (Double) -> Double

    /** Quadratic ease in. */
    val inQuad: (Double) -> Double

    /** Quadratic ease out. */
    val outQuad: (Double) -> Double

    /** Quadratic ease in and out. */
    val inOutQuad: (Double) -> Double

    /** Quadratic ease out and in. */
    val outInQuad: (Double) -> Double

    /** Cubic ease in. */
    val inCubic: (Double) -> Double

    /** Cubic ease out. */
    val outCubic: (Double) -> Double

    /** Cubic ease in and out. */
    val inOutCubic: (Double) -> Double

    /** Cubic ease out and in. */
    val outInCubic: (Double) -> Double

    /** Quartic ease in. */
    val inQuart: (Double) -> Double

    /** Quartic ease out. */
    val outQuart: (Double) -> Double

    /** Quartic ease in and out. */
    val inOutQuart: (Double) -> Double

    /** Quartic ease out and in. */
    val outInQuart: (Double) -> Double

    /** Quintic ease in. */
    val inQuint: (Double) -> Double

    /** Quintic ease out. */
    val outQuint: (Double) -> Double

    /** Quintic ease in and out. */
    val inOutQuint: (Double) -> Double

    /** Quintic ease out and in. */
    val outInQuint: (Double) -> Double

    /** Sine ease in. */
    val inSine: (Double) -> Double

    /** Sine ease out. */
    val outSine: (Double) -> Double

    /** Sine ease in and out. */
    val inOutSine: (Double) -> Double

    /** Sine ease out and in. */
    val outInSine: (Double) -> Double

    /** Circular ease in. */
    val inCirc: (Double) -> Double

    /** Circular ease out. */
    val outCirc: (Double) -> Double

    /** Circular ease in and out. */
    val inOutCirc: (Double) -> Double

    /** Circular ease out and in. */
    val outInCirc: (Double) -> Double

    /** Exponential ease in. */
    val inExpo: (Double) -> Double

    /** Exponential ease out. */
    val outExpo: (Double) -> Double

    /** Exponential ease in and out. */
    val inOutExpo: (Double) -> Double

    /** Exponential ease out and in. */
    val outInExpo: (Double) -> Double

    /** Bounce ease in. */
    val inBounce: (Double) -> Double

    /** Bounce ease out. */
    val outBounce: (Double) -> Double

    /** Bounce ease in and out. */
    val inOutBounce: (Double) -> Double

    /** Bounce ease out and in. */
    val outInBounce: (Double) -> Double

    /** Back ease in with `overshoot`. */
    val inBack: (Double) -> (Double) -> Double

    /** Back ease out with `overshoot`. */
    val outBack: (Double) -> (Double) -> Double

    /** Back ease in and out with `overshoot`. */
    val inOutBack: (Double) -> (Double) -> Double

    /** Back ease out and in with `overshoot`. */
    val outInBack: (Double) -> (Double) -> Double

    /** Elastic ease in with `[amplitude, period]`. */
    val inElastic: (Double, Double) -> (Double) -> Double

    /** Elastic ease out with `[amplitude, period]`. */
    val outElastic: (Double, Double) -> (Double) -> Double

    /** Elastic ease in and out with `[amplitude, period]`. */
    val inOutElastic: (Double, Double) -> (Double) -> Double

    /** Elastic ease out and in with `[amplitude, period]`. */
    val outInElastic: (Double, Double) -> (Double) -> Double
}

/** Back ease in with upstream default overshoot `1.7`. */
fun EaseFunctions.inBack(): (Double) -> Double = inBack(1.7)

/** Back ease out with upstream default overshoot `1.7`. */
fun EaseFunctions.outBack(): (Double) -> Double = outBack(1.7)

/** Back ease in and out with upstream default overshoot `1.7`. */
fun EaseFunctions.inOutBack(): (Double) -> Double = inOutBack(1.7)

/** Back ease out and in with upstream default overshoot `1.7`. */
fun EaseFunctions.outInBack(): (Double) -> Double = outInBack(1.7)

/** Elastic ease in with upstream defaults `amplitude = 1`, `period = 0.3`. */
fun EaseFunctions.inElastic(): (Double) -> Double = inElastic(1.0, 0.3)

/** Elastic ease out with upstream defaults `amplitude = 1`, `period = 0.3`. */
fun EaseFunctions.outElastic(): (Double) -> Double = outElastic(1.0, 0.3)

/** Elastic ease in and out with upstream defaults `amplitude = 1`, `period = 0.3`. */
fun EaseFunctions.inOutElastic(): (Double) -> Double = inOutElastic(1.0, 0.3)

/** Elastic ease out and in with upstream defaults `amplitude = 1`, `period = 0.3`. */
fun EaseFunctions.outInElastic(): (Double) -> Double = outInElastic(1.0, 0.3)

/** Wraps an easing name such as `"outQuad"` as an [EasingParam]. */
fun easeName(name: String): EasingParam = io.github.shijianjs.ktjs.anime.core.EasingParam(name)
