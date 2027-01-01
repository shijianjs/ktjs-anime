package io.github.shijianjs.ktjs.anime.core

import js.objects.Record
import js.objects.unsafeJso
import js.reflect.Reflect
import kotlin.js.JsAny
import kotlin.js.JsName
import kotlin.js.unsafeCast

/** Per-property options of an [Animatable] object, upstream `AnimatablePropertyParamsOptions`. */
external interface AnimatablePropertyParamsOptions {
    /** Unit appended to numeric values, for example `"px"` or `"%"`. */
    var unit: String?

    /** Default duration of each setter call in milliseconds. */
    var duration: TweenParamValue?

    /** Default easing of each setter call. */
    var ease: EasingParam?

    /** Modifies each value before it is applied. */
    var modifier: TweenModifier?

    /** Composition mode: `"none"`, `"replace"` or `"blend"`. */
    var composition: String?
}

/** Parameters of `createAnimatable`, upstream `AnimatableParams`. */
external interface AnimatableParams : AnimatablePropertyParamsOptions {
    /** Called on every render of the generated setter animation. */
    var onRender: ((JSAnimation) -> Unit)?

    /** Called once when the generated setter animation starts. */
    var onBegin: ((JSAnimation) -> Unit)?

    /** Called on every frame update of the generated setter animation. */
    var onUpdate: ((JSAnimation) -> Unit)?
}

/** Builds an [AnimatableParams] object. */
fun animatableParams(build: AnimatableParams.() -> Unit): AnimatableParams = unsafeJso(build)

/** Sets an animated property default of [AnimatableParams]. */
fun AnimatableParams.property(name: String, value: JsAny) {
    putProperty(this, name, value)
}

/** A generated setter/getter function of an [AnimatableObject], upstream `AnimatableProperty`. */
external interface AnimatableProperty

/** Reads the current value (a number or an array of numbers). */
fun AnimatableProperty.get(): JsAny = callProperty(this, emptyArray())

/** Animates the property to [to] using the default duration and ease. */
operator fun AnimatableProperty.invoke(to: Double): AnimatableObject =
    callProperty(this, arrayOf(to.unsafeCast<JsAny>())).unsafeCast<AnimatableObject>()

/** Animates the property to [to] over [duration] milliseconds. */
operator fun AnimatableProperty.invoke(to: Double, duration: Double): AnimatableObject =
    callProperty(this, arrayOf(to.unsafeCast<JsAny>(), duration.unsafeCast<JsAny>())).unsafeCast<AnimatableObject>()

/** Animates the property to [to] over [duration] milliseconds with [ease]. */
operator fun AnimatableProperty.invoke(to: Double, duration: Double, ease: EasingParam): AnimatableObject =
    callProperty(this, arrayOf(to.unsafeCast<JsAny>(), duration.unsafeCast<JsAny>(), ease.unsafeCast<JsAny>()))
        .unsafeCast<AnimatableObject>()

/** Animates a multi-component property to [to]. */
operator fun AnimatableProperty.invoke(to: Array<Double>): AnimatableObject =
    callProperty(this, arrayOf(to.unsafeCast<JsAny>())).unsafeCast<AnimatableObject>()

/** Animates a multi-component property to [to] over [duration] milliseconds. */
operator fun AnimatableProperty.invoke(to: Array<Double>, duration: Double): AnimatableObject =
    callProperty(this, arrayOf(to.unsafeCast<JsAny>(), duration.unsafeCast<JsAny>())).unsafeCast<AnimatableObject>()

/** Animates a multi-component property to [to] over [duration] milliseconds with [ease]. */
operator fun AnimatableProperty.invoke(to: Array<Double>, duration: Double, ease: EasingParam): AnimatableObject =
    callProperty(this, arrayOf(to.unsafeCast<JsAny>(), duration.unsafeCast<JsAny>(), ease.unsafeCast<JsAny>()))
        .unsafeCast<AnimatableObject>()

private val callProperty: (AnimatableProperty, Array<JsAny>) -> JsAny =
    js("(fn, args) => fn(...args)")

/**
 * An animatable wrapper over one or more targets, upstream `class Animatable`.
 *
 * Created by [io.github.shijianjs.ktjs.anime.createAnimatable]; every property named in the
 * parameters becomes a setter/getter function on the returned [AnimatableObject].
 */
external open class Animatable {
    /** The targets this animatable drives. */
    val targets: Array<JsAny>

    /** One animation per generated property. */
    val animations: Record<String, JSAnimation>

    /** The animation that drives callbacks, when any were configured. */
    val callbacks: JSAnimation?

    /** Cancels all generated animations and reverts the values they changed. */
    open fun revert(): Animatable
}

/** An [Animatable] with generated property accessors, upstream `AnimatableObject`. */
external class AnimatableObject : Animatable {
    /** Cancels all generated animations and reverts the values they changed. */
    override fun revert(): AnimatableObject
}

/** Returns the generated property accessor [name] of an [AnimatableObject]. */
fun AnimatableObject.property(name: String): AnimatableProperty =
    Reflect.get(this, name).unsafeCast<AnimatableProperty>()
