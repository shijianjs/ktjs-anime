package io.github.shijianjs.ktjs.anime.svg

import io.github.shijianjs.ktjs.anime.core.FunctionValue
import io.github.shijianjs.ktjs.anime.core.TargetsParam
import kotlin.js.JsName
import web.svg.SVGGeometryElement
import kotlin.js.unsafeCast

/** An SVG geometry element with the `draw` attribute anime.js adds, upstream `DrawableSVGGeometry`. */
external interface DrawableSVGGeometry {
    /** The `"start end"` draw range attribute. */
    var draw: String

    /** Sets an attribute on the underlying SVG element. */
    fun setAttribute(name: String, value: String)
}

/** Returns the underlying SVG geometry element of a [DrawableSVGGeometry]. */
fun DrawableSVGGeometry.element(): SVGGeometryElement = this.unsafeCast<SVGGeometryElement>()

/** The translate/rotate functions produced by `createMotionPath`, upstream `MotionPath`. */
external interface MotionPath {
    /** Horizontal translation along the path. */
    val translateX: FunctionValue

    /** Vertical translation along the path. */
    val translateY: FunctionValue

    /** Rotation along the path. */
    val rotate: FunctionValue
}

/** `anime.svg`: SVG path helpers, upstream `export * as svg from "./svg/index.js"`. */
external interface SvgNamespace {
    /** Turns SVG geometry elements into drawable ranges. */
    @JsName("createDrawable")
    fun createDrawable(selector: TargetsParam): Array<DrawableSVGGeometry>?

    /** Turns SVG geometry elements into drawable ranges in `[start, end]`. */
    @JsName("createDrawable")
    fun createDrawable(selector: TargetsParam, start: Double, end: Double): Array<DrawableSVGGeometry>?

    /** Builds translate/rotate functions following [path]. */
    @JsName("createMotionPath")
    fun createMotionPath(path: TargetsParam): MotionPath

    /** Builds translate/rotate functions following [path] with an [offset]. */
    @JsName("createMotionPath")
    fun createMotionPath(path: TargetsParam, offset: Double): MotionPath

    /** Builds a `morphTo` function value from [path2]. */
    @JsName("morphTo")
    fun morphTo(path2: TargetsParam): FunctionValue

    /** Builds a `morphTo` function value with [precision] decimals. */
    @JsName("morphTo")
    fun morphTo(path2: TargetsParam, precision: Double): FunctionValue
}

/** Wraps an SVG geometry element as a [TargetsParam]. */
fun TargetsParam(element: SVGGeometryElement): TargetsParam = element.unsafeCast<TargetsParam>()
