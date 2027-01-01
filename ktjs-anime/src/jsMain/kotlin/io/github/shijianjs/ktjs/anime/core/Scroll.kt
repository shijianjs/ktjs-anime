package io.github.shijianjs.ktjs.anime.core

import js.objects.unsafeJso
import kotlin.js.JsAny
import kotlin.js.JsName
import kotlin.js.unsafeCast

/** A plain scroll threshold value, upstream `ScrollThresholdValue = string | number`. */
external interface ScrollThresholdValue

/** Wraps a string threshold such as `"top bottom"` as a [ScrollThresholdValue]. */
fun ScrollThresholdValue(value: String): ScrollThresholdValue = value.unsafeCast<ScrollThresholdValue>()

/** Wraps a numeric threshold as a [ScrollThresholdValue]. */
fun ScrollThresholdValue(value: Double): ScrollThresholdValue = value.unsafeCast<ScrollThresholdValue>()

/** Target and container thresholds, upstream `ScrollThresholdParam`. */
external interface ScrollThresholdParam {
    /** Threshold relative to the target. */
    var target: ScrollThresholdValue?

    /** Threshold relative to the container. */
    var container: ScrollThresholdValue?
}

/** Builds a [ScrollThresholdParam]. */
fun scrollThresholdParam(build: ScrollThresholdParam.() -> Unit): ScrollThresholdParam = unsafeJso(build)

/** Computes a threshold from a [ScrollObserver], upstream `ScrollThresholdCallback`. */
typealias ScrollThresholdCallback = (ScrollObserver) -> JsAny

/** Computes the scroll axis from a [ScrollObserver], upstream `ScrollObserverAxisCallback`. */
typealias ScrollObserverAxisCallback = (ScrollObserver) -> String

/** Parameters of `onScroll`, upstream `ScrollObserverParams`. */
external interface ScrollObserverParams {
    /** Observer id. */
    var id: TimerId?

    /** Whether playback is synced to scroll, or an easing value. */
    var sync: JsAny?

    /** Scroll container(s). */
    var container: JsAny?

    /** Observed target(s). */
    var target: JsAny?

    /** Scroll axis: `"x"`, `"y"` or a callback. */
    var axis: JsAny?

    /** Threshold at which the target enters the viewport. */
    var enter: JsAny?

    /** Threshold at which the target leaves the viewport. */
    var leave: JsAny?

    /** Whether the observer repeats. */
    var repeat: JsAny?

    /** Whether to draw the debug overlay. */
    var debug: Boolean?

    /** Called on enter. */
    var onEnter: ((ScrollObserver) -> Unit)?

    /** Called on leave. */
    var onLeave: ((ScrollObserver) -> Unit)?

    /** Called on enter while scrolling forward. */
    var onEnterForward: ((ScrollObserver) -> Unit)?

    /** Called on leave while scrolling forward. */
    var onLeaveForward: ((ScrollObserver) -> Unit)?

    /** Called on enter while scrolling backward. */
    var onEnterBackward: ((ScrollObserver) -> Unit)?

    /** Called on leave while scrolling backward. */
    var onLeaveBackward: ((ScrollObserver) -> Unit)?

    /** Called on every scroll update. */
    var onUpdate: ((ScrollObserver) -> Unit)?

    /** Called on resize. */
    var onResize: ((ScrollObserver) -> Unit)?

    /** Called when the synced animation completes. */
    var onSyncComplete: ((ScrollObserver) -> Unit)?
}

/** Builds a [ScrollObserverParams] object. */
fun scrollObserverParams(build: ScrollObserverParams.() -> Unit): ScrollObserverParams = unsafeJso(build)

/** Sets the [axis] callback of [ScrollObserverParams]. */
fun ScrollObserverParams.axis(callback: ScrollObserverAxisCallback) {
    axis = callback.unsafeCast<JsAny>()
}

/**
 * Links a scroll position to an animation's playback, upstream `class ScrollObserver`.
 *
 * Created with [io.github.shijianjs.ktjs.anime.onScroll].
 */
external class ScrollObserver {
    /** Observer index. */
    var index: Double

    /** Observer id. */
    var id: JsAny

    /** Whether the observer repeats. */
    var repeat: Boolean

    /** Whether the observer watches the horizontal axis. */
    var horizontal: Boolean

    /** Whether playback is synced to scroll. */
    var sync: Boolean

    /** Easing applied to synced playback. */
    var syncEase: JsAny

    /** Smoothing factor of synced playback. */
    var syncSmooth: Double

    /** Called when the observer enters. */
    var onEnter: ((ScrollObserver) -> Unit)?

    /** Called when the observer leaves. */
    var onLeave: ((ScrollObserver) -> Unit)?

    /** Called on every scroll update. */
    var onUpdate: ((ScrollObserver) -> Unit)?

    /** Called when the observer is resized. */
    var onResize: ((ScrollObserver) -> Unit)?

    /** Whether the observer has been reverted. */
    var reverted: Boolean

    /** Whether the observer is ready. */
    var ready: Boolean

    /** Whether the observer is complete. */
    var completed: Boolean

    /** Whether the observer has begun. */
    var began: Boolean

    /** Whether the target is currently in view. */
    var isInView: Boolean

    /** Whether an edge of the target is currently in view. */
    var isEdgeInView: Boolean

    /** Offset of the observer. */
    var offset: Double

    /** Start offset of the observer. */
    var offsetStart: Double

    /** End offset of the observer. */
    var offsetEnd: Double

    /** Scroll distance of the observer. */
    var distance: Double

    /** Previous scroll progress. */
    var prevProgress: Double

    /** Current scroll progress. */
    val progress: Double

    /** Current scroll velocity. */
    val velocity: Double

    /** Whether scroll is moving backwards. */
    val backward: Boolean

    /** Current scroll position. */
    val scroll: Double

    /** Links [linked] to this observer. */
    fun link(linked: JsAny): ScrollObserver

    /** Rebuilds bounds and observer state. */
    fun refresh(): ScrollObserver

    /** Removes the debug overlay. */
    fun removeDebug(): ScrollObserver

    /** Rebuilds the debug overlay. */
    @JsName("refreshDebug")
    fun refreshDebug(): ScrollObserver

    /** Rebuilds the debug overlay from [previous]. */
    @JsName("refreshDebug")
    fun refreshDebug(previous: ScrollObserver): ScrollObserver

    /** Shows the debug overlay. */
    fun debug(): ScrollObserver

    /** Recomputes element bounds. */
    fun updateBounds()

    /** Handles a scroll event. */
    fun handleScroll()

    /** Removes the observer and its listeners. */
    fun revert(): ScrollObserver
}
