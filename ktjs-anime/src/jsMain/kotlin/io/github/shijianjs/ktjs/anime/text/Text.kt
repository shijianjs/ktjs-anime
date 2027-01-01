package io.github.shijianjs.ktjs.anime.text

import io.github.shijianjs.ktjs.anime.core.EasingParam
import io.github.shijianjs.ktjs.anime.core.FunctionValue
import js.objects.unsafeJso
import kotlin.js.JsAny
import kotlin.js.JsName

/** Template of a split line, word or character, upstream `SplitTemplateParams`. */
external interface SplitTemplateParams {
    /** Class added to each wrapper element; `false` disables wrapping. */
    var `class`: JsAny?

    /** Overflow of the wrapper element. */
    var wrap: String?

    /** Whether and where to clone the element for the split effect. */
    var clone: JsAny?
}

/** Builds a [SplitTemplateParams] object. */
fun splitTemplateParams(build: SplitTemplateParams.() -> Unit): SplitTemplateParams = unsafeJso(build)

/** A template function receiving the split node, upstream `SplitFunctionValue`. */
typealias SplitFunctionValue = (JsAny?) -> JsAny

/** Parameters of `splitText`, upstream `TextSplitterParams`. */
external interface TextSplitterParams {
    /** Lines template, `boolean | string | SplitTemplateParams | SplitFunctionValue`. */
    var lines: JsAny?

    /** Words template, `boolean | string | SplitTemplateParams | SplitFunctionValue`. */
    var words: JsAny?

    /** Characters template, `boolean | string | SplitTemplateParams | SplitFunctionValue`. */
    var chars: JsAny?

    /** Whether to mark the original text as an accessible label. */
    var accessible: Boolean?

    /** Whether to include whitespace in the split segments. */
    var includeSpaces: Boolean?

    /** Whether to draw the debug overlay. */
    var debug: Boolean?
}

/** Builds a [TextSplitterParams] object. */
fun textSplitterParams(build: TextSplitterParams.() -> Unit): TextSplitterParams = unsafeJso(build)

/** Splits a DOM element into lines, words and characters, upstream `class TextSplitter`. */
external class TextSplitter {
    /** Whether the debug overlay is shown. */
    var debug: Boolean

    /** Whether whitespace is included in the split segments. */
    var includeSpaces: Boolean

    /** Whether the original text is exposed as an accessible label. */
    var accessible: Boolean

    /** Whether only lines are split. */
    var linesOnly: Boolean

    /** Template used for lines. */
    var lineTemplate: JsAny

    /** Template used for words. */
    var wordTemplate: JsAny

    /** Template used for characters. */
    var charTemplate: JsAny

    /** The split target element. */
    var `$target`: JsAny

    /** Current HTML of the target. */
    var html: String

    /** Split line elements. */
    var lines: Array<JsAny>

    /** Split word elements. */
    var words: Array<JsAny>

    /** Split character elements. */
    var chars: Array<JsAny>

    /** Whether the splitter is ready. */
    var ready: Boolean

    /** Measured width of the target. */
    var width: Double

    /** Registers an effect run on every split; the effect may return a cleanup function. */
    fun addEffect(effect: (JsAny) -> JsAny): TextSplitter

    /** Reverts the DOM and removes registered effects. */
    fun revert(): TextSplitter

    /** Splits the target node, optionally clearing the cached measurement. */
    @JsName("split")
    fun split(): TextSplitter

    /** Splits the target node, optionally clearing the cached measurement. */
    @JsName("split")
    fun split(clearCache: Boolean): TextSplitter

    /** Recomputes the split on resize. */
    fun refresh()
}

/** Parameters of `scrambleText`, upstream `ScrambleTextParams`. */
external interface ScrambleTextParams {
    /** Text to transition to, or a per-target function. */
    var text: JsAny?

    /** Characters used for the scramble, or a named set / range. */
    var chars: JsAny?

    /** Easing applied to the scramble animation. */
    var ease: EasingParam?

    /** Where the reveal wave starts. */
    var from: JsAny?

    /** Whether the reveal order is reversed. */
    var reversed: Boolean?

    /** Character displayed at the leading edge of the reveal wave. */
    var cursor: JsAny?

    /** Random timing offsets added to each character. */
    var perturbation: Double?

    /** Seed for reproducible scramble sequences. */
    var seed: Double?

    /** Starting appearance of the old text. */
    var override: JsAny?

    /** Characters per second entering the active zone. */
    var revealRate: Double?

    /** Time in milliseconds each character spends scrambling. */
    var settleDuration: Double?

    /** Cycles per second of scramble characters. */
    var settleRate: Double?

    /** Overrides the computed duration in milliseconds. */
    var duration: JsAny?

    /** Delay before the reveal wave starts. */
    var revealDelay: JsAny?

    /** Delay before the whole scramble animation starts. */
    var delay: JsAny?

    /** Called whenever a character changes, with the current text and eased progress. */
    var onChange: ((String, Double) -> Unit)?
}

/** Builds a [ScrambleTextParams] object. */
fun scrambleTextParams(build: ScrambleTextParams.() -> Unit): ScrambleTextParams = unsafeJso(build)

/** One scramble tween produced by `scrambleText`, upstream `ScrambleTextTween`. */
external interface ScrambleTextTween {
    /** Start time of the tween. */
    val from: Double

    /** End time of the tween. */
    val to: Double

    /** Duration of the tween. */
    val duration: Double

    /** Delay of the tween. */
    val delay: Double?

    /** Easing name of the tween. */
    val ease: String

    /** Produces the scrambled text for a numeric value. */
    val modifier: (Double) -> String
}

/** `anime.text`: text splitting and scramble helpers, upstream `export * as text from "./text/index.js"`. */
external interface TextNamespace {
    /** Splits [target] into words and lines. */
    @JsName("splitText")
    fun splitText(target: JsAny): TextSplitter

    /** Splits [target] with [parameters]. */
    @JsName("splitText")
    fun splitText(target: JsAny, parameters: TextSplitterParams): TextSplitter

    /** Alias of [splitText]. */
    @JsName("split")
    fun split(target: JsAny, parameters: TextSplitterParams?): TextSplitter

    /** Builds a per-target scramble function value. */
    @JsName("scrambleText")
    fun scrambleText(): FunctionValue

    /** Builds a per-target scramble function value with [parameters]. */
    @JsName("scrambleText")
    fun scrambleText(parameters: ScrambleTextParams): FunctionValue
}
