package io.github.shijianjs.ktjs.anime.utils

import io.github.shijianjs.ktjs.anime.core.AnimationParams
import io.github.shijianjs.ktjs.anime.core.JSAnimation
import io.github.shijianjs.ktjs.anime.core.SetParams
import io.github.shijianjs.ktjs.anime.core.Target
import io.github.shijianjs.ktjs.anime.core.TargetsParam
import io.github.shijianjs.ktjs.anime.core.Timer
import io.github.shijianjs.ktjs.anime.core.putProperty
import js.objects.unsafeJso
import kotlin.js.JsAny
import kotlin.js.JsName
import kotlin.js.unsafeCast

/** Parameters of the object form of `utils.random`, upstream `RandomParams`. */
external interface RandomParams {
    /** Minimum value. */
    var min: Double?

    /** Maximum value. */
    var max: Double?

    /** Number of decimals. */
    var decimals: Double?

    /** Seed of the deterministic generator, or `false` for unseeded. */
    var seed: JsAny?

    /** When true, returns a generator invoked once per target. */
    var perTarget: Boolean?
}

/** Builds a [RandomParams] object. */
fun randomParams(build: RandomParams.() -> Unit): RandomParams = unsafeJso(build)

/** A two-argument numeric RNG, upstream `RandomFunction`. */
typealias RandomFunction = (Double, Double) -> Double

/** A seeded random generator returned by `utils.createSeededRandom`. */
external interface SeededRandom

/** Generates a number between `min` and `max` with [decimalLength] decimals. */
operator fun SeededRandom.invoke(min: Double, max: Double, decimalLength: Double): Double =
    callSeeded(this, arrayOf(min.unsafeCast<JsAny>(), max.unsafeCast<JsAny>(), decimalLength.unsafeCast<JsAny>()))
        .unsafeCast<Double>()

/** Generates a number between `min` and `max`. */
operator fun SeededRandom.invoke(min: Double, max: Double): Double =
    callSeeded(this, arrayOf(min.unsafeCast<JsAny>(), max.unsafeCast<JsAny>())).unsafeCast<Double>()

/** Generates a number in the default `[0, 1]` range. */
operator fun SeededRandom.invoke(): Double = callSeeded(this, emptyArray()).unsafeCast<Double>()

private val callSeeded: (SeededRandom, Array<JsAny>) -> JsAny = js("(fn, args) => fn(...args)")

/** `anime.utils`: the number, target, random and time helpers of anime.js 5. */
external interface AnimeUtils {
    /** Clamps [value] between [min] and [max]. */
    @JsName("clamp")
    fun clamp(value: Double, min: Double, max: Double): Double

    /** Rounds [value] to [decimalLength] decimals. */
    @JsName("round")
    fun round(value: Double, decimalLength: Double): Double

    /** Snaps [value] to the closest multiple of [increment]. */
    @JsName("snap")
    fun snap(value: Double, increment: Double): Double

    /** Snaps [value] to the closest value in [increments]. */
    @JsName("snap")
    fun snap(value: Double, increments: Array<Double>): Double

    /** Wraps [value] inside the `[min, max]` range. */
    @JsName("wrap")
    fun wrap(value: Double, min: Double, max: Double): Double

    /** Linearly interpolates between [start] and [end] by [factor]. */
    @JsName("lerp")
    fun lerp(start: Double, end: Double, factor: Double): Double

    /** Damps [start] towards [end] with [deltaTime] milliseconds and [factor]. */
    @JsName("damp")
    fun damp(start: Double, end: Double, deltaTime: Double, factor: Double): Double

    /** Maps [value] from `[inLow, inHigh]` to `[outLow, outHigh]`. */
    @JsName("mapRange")
    fun mapRange(
        value: Double,
        inLow: Double,
        inHigh: Double,
        outLow: Double,
        outHigh: Double,
    ): Double

    /** Converts [degrees] to radians. */
    @JsName("degToRad")
    fun degToRad(degrees: Double): Double

    /** Converts [radians] to degrees. */
    @JsName("radToDeg")
    fun radToDeg(radians: Double): Double

    /** Formats [value] padded to [decimalLength] decimals. */
    @JsName("roundPad")
    fun roundPad(value: JsAny, decimalLength: Double): String

    /** Pads [value] at the start up to [totalLength] with [padString]. */
    @JsName("padStart")
    fun padStart(value: Double, totalLength: Double, padString: String): String

    /** Pads [value] at the end up to [totalLength] with [padString]. */
    @JsName("padEnd")
    fun padEnd(value: Double, totalLength: Double, padString: String): String

    /** Random number between [min] and [max], rounded to [decimalLength] decimals. */
    @JsName("random")
    fun random(min: Double, max: Double, decimalLength: Double): Double

    /** Random number or per-target generator described by [params]. */
    @JsName("random")
    fun random(params: RandomParams): JsAny

    /** Creates a reproducible [SeededRandom]. */
    @JsName("createSeededRandom")
    fun createSeededRandom(seed: Double): SeededRandom

    /** Picks a random item of [items]. */
    @JsName("randomPick")
    fun randomPick(items: JsAny, rnd: RandomFunction?): JsAny

    /** Picks a random character of [items]. */
    @JsName("randomPick")
    fun randomPick(items: String): String

    /** Shuffles [items], optionally with a seeded random generator [rng]. */
    @JsName("shuffle")
    fun shuffle(items: Array<JsAny>, rng: RandomFunction?): Array<JsAny>

    /** Shuffles [items] with the default random generator. */
    @JsName("shuffle")
    fun shuffle(items: Array<JsAny>): Array<JsAny>

    /** Parses a CSS color string into an RGBA array. */
    fun parseColor(value: String): Array<Double>

    /** Reads the current property of the first target of [targets]. */
    @JsName("get")
    fun get(targets: JsAny, propertyName: String): JsAny

    /** Reads the current property of [targets] as a string with a [unit] such as `"px"`. */
    @JsName("get")
    fun get(targets: JsAny, propertyName: String, unit: String): String

    /** Reads the current numeric property of [targets] without its unit. */
    @JsName("get")
    fun get(targets: JsAny, propertyName: String, numeric: Boolean): Double

    /** Sets [parameters] on [targets] without animating them. */
    @JsName("set")
    fun set(targets: TargetsParam, parameters: AnimationParams): JSAnimation

    /** Sets [parameters] on [targets] without animating them. */
    @JsName("set")
    fun set(targets: TargetsParam, parameters: SetParams): JSAnimation

    /** Removes the tweens of [targets]. */
    @JsName("remove")
    fun remove(targets: TargetsParam): Array<Target>

    /** Removes the tweens of [targets] belonging to [renderable]. */
    @JsName("remove")
    fun remove(targets: TargetsParam, renderable: JsAny): Array<Target>

    /** Removes the tweens of [propertyName] from [targets]. */
    @JsName("remove")
    fun remove(targets: TargetsParam, renderable: JsAny, propertyName: String): Array<Target>

    /** Cleans inline styles left behind by removed animations. */
    fun cleanInlineStyles()

    /** Registers custom targets, upstream `utils.$`. */
    @JsName("$")
    fun registerTargets(targets: JsAny): JsAny

    /** Iterates over the children of [targets]. */
    fun forEachChildren(targets: JsAny, callback: (JsAny) -> Unit)

    /** Adds a child node to [parent]. */
    fun addChild(parent: JsAny, child: JsAny)

    /** Removes a child node from [parent]. */
    fun removeChild(parent: JsAny, child: JsAny)

    /** Wraps a constructor so its animations are kept by the engine clock, upstream `keepTime`. */
    fun <T : JsAny> keepTime(constructor: () -> T): () -> T

    /** Creates a timer synchronised with the animation engine clock. */
    fun sync(callback: (Timer) -> Unit): Timer
}

/** Creates a seeded random generator with the default seed. */
fun AnimeUtils.createSeededRandom(): SeededRandom = createSeededRandom(0.0)

/** Sets an animated property of [SetParams] to a value with widget metadata. */
fun SetParams.metadata(name: String, value: JsAny) {
    putProperty(this, name, value)
}

/** Wraps a plain object as a [TargetsParam]. */
fun TargetsParam(values: JsAny): TargetsParam = values.unsafeCast<TargetsParam>()
