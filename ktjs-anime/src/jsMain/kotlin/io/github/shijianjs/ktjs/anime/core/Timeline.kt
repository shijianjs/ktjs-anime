package io.github.shijianjs.ktjs.anime.core

import kotlin.js.JsAny
import kotlin.js.JsName
import kotlin.js.Promise

/**
 * An anime.js timeline, upstream `class Timeline extends Timer`.
 *
 * Instances are created with [io.github.shijianjs.ktjs.anime.createTimeline].
 */
external class Timeline : Timer {
    /** Named positions of the timeline. */
    val labels: TimelineLabels

    /** Default parameters inherited by every animation added to the timeline. */
    var defaults: DefaultsParams?

    /** Whether the children are composed together instead of played one after the other. */
    var composition: Boolean?

    /** Called on every render of the timeline. */
    var onRender: ((Timeline) -> Unit)?

    /** Adds an animation for [targets] at the end of the timeline. */
    @JsName("add")
    fun add(targets: TargetsParam, parameters: AnimationParams): Timeline

    /** Adds an animation for [targets] at [position]. */
    @JsName("add")
    fun add(targets: TargetsParam, parameters: AnimationParams, position: TimelinePosition): Timeline

    /** Adds an animation for [targets] at positions computed by a stagger function. */
    @JsName("add")
    fun add(targets: TargetsParam, parameters: AnimationParams, position: StaggerFunction): Timeline

    /** Adds an animation for [targets] at a position registered by [TweakRegister]. */
    @JsName("add")
    fun add(targets: TargetsParam, parameters: AnimationParams, position: TweakRegister): Timeline

    /** Adds a child timer configured by [parameters]. */
    @JsName("add")
    fun add(parameters: TimerParams): Timeline

    /** Adds a child timer configured by [parameters] at [position]. */
    @JsName("add")
    fun add(parameters: TimerParams, position: TimelinePosition): Timeline

    /** Synchronises [synced] with the timeline at the end. */
    @JsName("sync")
    fun sync(synced: TimelineSyncTarget): Timeline

    /** Synchronises [synced] with the timeline at [position]. */
    @JsName("sync")
    fun sync(synced: TimelineSyncTarget, position: TimelinePosition): Timeline

    /** Synchronises several targets with the timeline at [position]. */
    @JsName("sync")
    fun sync(synced: Array<TimelineSyncTarget>, position: TimelinePosition?): Timeline

    /** Synchronises a [TimelineSyncParams] object with the timeline. */
    @JsName("sync")
    fun sync(synced: TimelineSyncParams, position: TimelinePosition?): Timeline

    /** Sets [targets] to the values of [parameters] at the end, without animating. */
    @JsName("set")
    fun set(targets: TargetsParam, parameters: SetParams): Timeline

    /** Sets [targets] to the values of [parameters] at [position], without animating. */
    @JsName("set")
    fun set(targets: TargetsParam, parameters: SetParams, position: TimelinePosition): Timeline

    /** Sets [targets] at positions computed by a stagger function. */
    @JsName("set")
    fun set(targets: TargetsParam, parameters: SetParams, position: StaggerFunction): Timeline

    /** Sets [targets] at a position registered by [TweakRegister]. */
    @JsName("set")
    fun set(targets: TargetsParam, parameters: SetParams, position: TweakRegister): Timeline

    /** Calls [callback] at the end of the timeline. */
    @JsName("call")
    fun call(callback: (Timeline) -> Unit): Timeline

    /** Calls [callback] at [position]. */
    @JsName("call")
    fun call(callback: (Timeline) -> Unit, position: TimelinePosition): Timeline

    /** Calls a [TimelineCallParams] object at [position]. */
    @JsName("call")
    fun call(callback: TimelineCallParams, position: TimelinePosition?): Timeline

    /** Records a label named [labelName] at the end of the timeline. */
    @JsName("label")
    fun label(labelName: String): Timeline

    /** Records a label named [labelName] at [position]. */
    @JsName("label")
    fun label(labelName: String, position: TimelinePosition): Timeline

    /** Removes every tween of [targets]. */
    @JsName("remove")
    fun remove(targets: TargetsParam): Timeline

    /** Removes every tween of [targets], optionally only the ones of [propertyName]. */
    @JsName("remove")
    fun remove(targets: TargetsParam, propertyName: String): Timeline

    /** Rescales the timeline to [newDuration] milliseconds. */
    override fun stretch(newDuration: Double): Timeline

    /** Recomputes every child of the timeline. */
    fun refresh(): Timeline

    /** Resets the timeline, optionally with a soft reset. */
    @JsName("reset")
    fun reset(softReset: Boolean): Timeline

    /** Cancels the timeline and reverts every value it changed. */
    override fun revert(): Timeline

    /** Reverts the values, optionally without rendering the timeline at 0. */
    @JsName("revert")
    fun revert(render: Boolean): Timeline

    /** Promise that settles when the timeline completes. */
    fun then(callback: ((Timeline) -> Unit)?): Promise<Timeline>
}

/** Parameters of [Timeline], upstream `TimelineParams = TimerOptions & TimelineOptions & callbacks`. */
external interface TimelineParams : TimerParams {
    /** Default parameters inherited by the animations added to the timeline. */
    var defaults: DefaultsParams?

    /** Easing applied to the playback of the timeline. */
    var playbackEase: EasingParam?

    /** Whether the children are composed together. */
    var composition: Boolean?

    /** Called on every render of the timeline. */
    var onRender: ((Timeline) -> Unit)?
}

/**
 * Default parameters shared by animations, upstream `DefaultsParams`.
 *
 * Only the documented options are typed; the animated properties themselves are not part of this
 * object.
 */
external interface DefaultsParams {
    /** Timer id. */
    var id: TimerId?

    /** Default keyframes. */
    var keyframes: Keyframes?

    /** Easing used by animations that do not set one. */
    var ease: EasingParam?

    /** Duration used by animations that do not set one. */
    var duration: TweenParamValue?

    /** Delay used by animations that do not set one. */
    var delay: TweenParamValue?

    /** Loop count used by animations that do not set one. */
    var loop: JsAny?

    /** Loop delay used by animations that do not set one. */
    var loopDelay: Double?

    /** Playback rate used by animations that do not set one. */
    var playbackRate: Double?

    /** Frame rate cap used by animations that do not set one. */
    var frameRate: Double?

    /** Whether animations start reversed by default. */
    var reversed: Boolean?

    /** Whether animations alternate direction on every loop by default. */
    var alternate: Boolean?

    /** Whether animations persist their values by default. */
    var persist: Boolean?

    /** Whether callbacks are muted by default. */
    var muted: Boolean?

    /** Autoplay flag or scroll observer. */
    var autoplay: JsAny?

    /** Composition mode used by animations that do not set one. */
    var composition: String?

    /** Modifier used by animations that do not set one. */
    var modifier: TweenModifier?
}
