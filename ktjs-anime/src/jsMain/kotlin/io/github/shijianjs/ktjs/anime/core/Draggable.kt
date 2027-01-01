package io.github.shijianjs.ktjs.anime.core

import js.objects.unsafeJso
import kotlin.js.JsAny
import kotlin.js.JsName
import kotlin.js.unsafeCast

/** Axis configuration of a draggable, upstream `DraggableAxisParam`. */
external interface DraggableAxisParam {
    /** Property the drag is mapped to, for example `"translateX"`. */
    var mapTo: String?

    /** Modifies the dragged value. */
    var modifier: TweenModifier?

    /** Composition mode of the dragged value. */
    var composition: String?

    /** Snap points, `number | number[] | ((draggable) => number | number[])`. */
    var snap: JsAny?
}

/** Builds a [DraggableAxisParam]. */
fun draggableAxisParam(build: DraggableAxisParam.() -> Unit): DraggableAxisParam = unsafeJso(build)

/** Cursor styles of a draggable, upstream `DraggableCursorParams`. */
external interface DraggableCursorParams {
    /** Cursor shown on hover. */
    var onHover: String?

    /** Cursor shown while dragging. */
    var onGrab: String?
}

/** Builds [DraggableCursorParams]. */
fun draggableCursorParams(build: DraggableCursorParams.() -> Unit): DraggableCursorParams = unsafeJso(build)

/** Mouse and touch drag thresholds, upstream `DraggableDragThresholdParams`. */
external interface DraggableDragThresholdParams {
    /** Threshold in pixels for mouse drags. */
    var mouse: Double?

    /** Threshold in pixels for touch drags. */
    var touch: Double?
}

/** Builds [DraggableDragThresholdParams]. */
fun draggableDragThresholdParams(build: DraggableDragThresholdParams.() -> Unit): DraggableDragThresholdParams =
    unsafeJso(build)

/** Parameters of `createDraggable`, upstream `DraggableParams`. */
external interface DraggableParams {
    /** Element that initiates the drag. */
    var trigger: JsAny?

    /** Container bounds or a function returning them. */
    var container: JsAny?

    /** Horizontal drag options, or `false` to disable. */
    var x: JsAny?

    /** Vertical drag options, or `false` to disable. */
    var y: JsAny?

    /** Modifies the dragged value. */
    var modifier: TweenModifier?

    /** Snap points, `number | number[] | ((draggable) => number | number[])`. */
    var snap: JsAny?

    /** Padding inside the container, `number | number[] | ((draggable) => ...)`. */
    var containerPadding: JsAny?

    /** Friction while inside the container. */
    var containerFriction: JsAny?

    /** Friction after leaving the container. */
    var releaseContainerFriction: JsAny?

    /** Drag speed multiplier. */
    var dragSpeed: JsAny?

    /** Minimum drag distance before a drag starts. */
    var dragThreshold: JsAny?

    /** Auto-scroll speed near edges. */
    var scrollSpeed: JsAny?

    /** Distance from edges that triggers auto-scroll. */
    var scrollThreshold: JsAny?

    /** Minimum release velocity. */
    var minVelocity: JsAny?

    /** Maximum release velocity. */
    var maxVelocity: JsAny?

    /** Multiplier applied to pointer velocity. */
    var velocityMultiplier: JsAny?

    /** Mass of the release spring. */
    var releaseMass: Double?

    /** Stiffness of the release spring. */
    var releaseStiffness: Double?

    /** Damping of the release spring. */
    var releaseDamping: Double?

    /** Easing used on release. */
    var releaseEase: EasingParam?

    /** Whether to change the cursor on hover/grab. */
    var cursor: JsAny?

    /** Called when the target is grabbed. */
    var onGrab: ((Draggable) -> Unit)?

    /** Called on every drag move. */
    var onDrag: ((Draggable) -> Unit)?

    /** Called when the pointer is released. */
    var onRelease: ((Draggable) -> Unit)?

    /** Called when the position updates. */
    var onUpdate: ((Draggable) -> Unit)?

    /** Called when the release motion settles. */
    var onSettle: ((Draggable) -> Unit)?

    /** Called when the target snaps to a point. */
    var onSnap: ((Draggable) -> Unit)?

    /** Called when the container resizes. */
    var onResize: ((Draggable) -> Unit)?

    /** Called after the container resize has been handled. */
    var onAfterResize: ((Draggable) -> Unit)?
}

/** Builds a [DraggableParams] object. */
fun draggableParams(build: DraggableParams.() -> Unit): DraggableParams = unsafeJso(build)

/** Enables a boolean axis option for [DraggableParams]. */
fun DraggableParams.axis(name: String, enabled: Boolean) {
    putProperty(this, name, enabled.unsafeCast<JsAny>())
}

/** Sets a configured axis option for [DraggableParams]. */
fun DraggableParams.axis(name: String, config: DraggableAxisParam) {
    putProperty(this, name, config.unsafeCast<JsAny>())
}

/**
 * A pointer drag controller, upstream `class Draggable`.
 *
 * Created with [io.github.shijianjs.ktjs.anime.createDraggable].
 */
external class Draggable {
    /** Current horizontal position in pixels. */
    var x: Double

    /** Current vertical position in pixels. */
    var y: Double

    /** Current pointer velocity. */
    val velocity: Double

    /** Horizontal progress inside the container. */
    var progressX: Double

    /** Vertical progress inside the container. */
    var progressY: Double

    /** Whether the pointer is currently down. */
    var grabbed: Boolean

    /** Whether the target has been dragged. */
    var dragged: Boolean

    /** Whether the pointer has been released but the motion is still settling. */
    var released: Boolean

    /** Whether dragging is enabled. */
    var enabled: Boolean

    /** Whether the instance has been initialised. */
    var initialized: Boolean

    /** The parameters this draggable was created with. */
    var parameters: DraggableParams

    /** Computes velocity from the last two pointer deltas. */
    fun computeVelocity(dx: Double, dy: Double): Double

    /** Sets the horizontal position, optionally muting [DraggableParams.onUpdate]. */
    @JsName("setX")
    fun setX(x: Double): Draggable

    /** Sets the horizontal position, optionally muting [DraggableParams.onUpdate]. */
    @JsName("setX")
    fun setX(x: Double, muteUpdateCallback: Boolean): Draggable

    /** Sets the vertical position. */
    @JsName("setY")
    fun setY(y: Double): Draggable

    /** Sets the vertical position, optionally muting [DraggableParams.onUpdate]. */
    @JsName("setY")
    fun setY(y: Double, muteUpdateCallback: Boolean): Draggable

    /** Refreshes scroll coordinates. */
    fun updateScrollCoords()

    /** Recomputes element bounds. */
    fun updateBoundingValues()

    /** Recomputes bounds and snapping. */
    fun refresh()

    /** Runs one update pass. */
    fun update()

    /** Stops the release motion. */
    fun stop(): Draggable

    /** Scrolls the target into view. */
    @JsName("scrollInView")
    fun scrollInView(): Draggable

    /** Scrolls the target into view over [duration] milliseconds. */
    @JsName("scrollInView")
    fun scrollInView(duration: Double): Draggable

    /** Scrolls the target into view with [gap] and [ease]. */
    @JsName("scrollInView")
    fun scrollInView(duration: Double, gap: Double, ease: EasingParam): Draggable

    /** Animates the target into view. */
    @JsName("animateInView")
    fun animateInView(): Draggable

    /** Animates the target into view over [duration] milliseconds. */
    @JsName("animateInView")
    fun animateInView(duration: Double): Draggable

    /** Animates the target into view with [gap] and [ease]. */
    @JsName("animateInView")
    fun animateInView(duration: Double, gap: Double, ease: EasingParam): Draggable

    /** Resets position and state. */
    fun reset(): Draggable

    /** Enables dragging. */
    fun enable(): Draggable

    /** Disables dragging. */
    fun disable(): Draggable

    /** Removes the draggable and reverts its styles. */
    fun revert(): Draggable
}
