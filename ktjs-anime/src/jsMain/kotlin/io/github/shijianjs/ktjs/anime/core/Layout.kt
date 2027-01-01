package io.github.shijianjs.ktjs.anime.core

import js.objects.unsafeJso
import kotlin.js.JsAny
import kotlin.js.JsName

/** Timings of a layout state, upstream `LayoutAnimationTimingsParams`. */
external interface LayoutAnimationTimingsParams {
    /** Delay before the state animation starts. */
    var delay: TweenParamValue?

    /** Duration of the state animation. */
    var duration: TweenParamValue?

    /** Easing of the state animation. */
    var ease: EasingParam?
}

/** Properties and timings of a layout state, upstream `LayoutStateParams`. */
external interface LayoutStateParams : LayoutAnimationTimingsParams

/** Builds a [LayoutStateParams] object. */
fun layoutStateParams(build: LayoutStateParams.() -> Unit): LayoutStateParams = unsafeJso(build)

/** Specific animation parameters of an auto layout, upstream `LayoutSpecificAnimationParams`. */
external interface LayoutSpecificAnimationParams : LayoutAnimationTimingsParams {
    /** Playback easing of the generated timeline. */
    var playbackEase: EasingParam?

    /** State of swapped children. */
    var swapAt: LayoutStateParams?

    /** State of entering children. */
    var enterFrom: LayoutStateParams?

    /** State of leaving children. */
    var leaveTo: LayoutStateParams?

}

/** Parameters of [AutoLayout.animate] and [AutoLayout.update], upstream `LayoutAnimationParams`. */
external interface LayoutAnimationParams : LayoutSpecificAnimationParams, TimerParams {
    /** Called on every render of the layout timeline. */
    var onRender: ((Timeline) -> Unit)?

}

/** Sets an animated property of [LayoutStateParams]. */
fun LayoutStateParams.property(name: String, value: JsAny) {
    putProperty(this, name, value)
}

/** Sets an animated property of [LayoutAnimationParams]. */
fun LayoutAnimationParams.property(name: String, value: JsAny) {
    putProperty(this, name, value)
}

/** Builds a [LayoutAnimationParams] object. */
fun layoutAnimationParams(build: LayoutAnimationParams.() -> Unit): LayoutAnimationParams = unsafeJso(build)

/** Options of [AutoLayout], upstream `AutoLayoutParams`. */
external interface AutoLayoutParams : LayoutAnimationParams {
    /** Children to observe; defaults to the descendants of the root. */
    var children: JsAny?

    /** Property names to record and animate. */
    var properties: Array<String>?
}

/** Builds an [AutoLayoutParams] object. */
fun autoLayoutParams(build: AutoLayoutParams.() -> Unit): AutoLayoutParams = unsafeJso(build)

/**
 * Animates children when their DOM layout changes, upstream `class AutoLayout`.
 *
 * Created with [io.github.shijianjs.ktjs.anime.createLayout].
 */
external class AutoLayout {
    /** Parameters of the layout. */
    var params: AutoLayoutParams

    /** Root element of the layout. */
    var root: JsAny

    /** Layout id. */
    var id: JsAny

    /** Whether coordinates are absolute. */
    var absoluteCoords: Boolean

    /** State of swapped children. */
    var swapAtParams: LayoutStateParams

    /** State of entering children. */
    var enterFromParams: LayoutStateParams

    /** State of leaving children. */
    var leaveToParams: LayoutStateParams

    /** Timeline driving the layout animation. */
    var timeline: Timeline

    /** Children currently animating. */
    var animating: Array<JsAny>

    /** Reverts the layout and its timeline. */
    fun revert(): AutoLayout

    /** Records the current layout state. */
    fun record(): AutoLayout

    /** Animates from the recorded state to the current state. */
    @JsName("animate")
    fun animate(): Timeline

    /** Animates from the recorded state with [params]. */
    @JsName("animate")
    fun animate(params: LayoutAnimationParams): Timeline

    /** Applies [callback] to the DOM and animates the resulting layout change. */
    @JsName("update")
    fun update(callback: (AutoLayout) -> Unit): Timeline

    /** Applies [callback] and animates with [params]. */
    @JsName("update")
    fun update(callback: (AutoLayout) -> Unit, params: LayoutAnimationParams): Timeline
}
