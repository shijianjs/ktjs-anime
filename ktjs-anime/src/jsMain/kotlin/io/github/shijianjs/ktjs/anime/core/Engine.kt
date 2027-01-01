package io.github.shijianjs.ktjs.anime.core

/** The global animation engine, upstream `const engine: Engine` of `animejs/engine`. */
external class Engine {
    /** Whether the engine runs its own requestAnimationFrame loop. */
    var useDefaultMainLoop: Boolean

    /** Whether the engine pauses when the document is hidden. */
    var pauseOnDocumentHidden: Boolean

    /** Default parameters inherited by all animations. */
    var defaults: DefaultsParams

    /** Whether the engine is paused. */
    var paused: Boolean

    /** Advances the engine clock to [time] (a `performance.now()` timestamp). */
    fun update(time: Double)

    /** Wakes the engine loop. */
    fun wake(): Engine

    /** Pauses the engine loop. */
    fun pause(): Engine

    /** Resumes the engine loop. */
    fun resume(): Engine

    /** Time unit of the engine: `"ms"` or `"s"`. */
    var timeUnit: String

    /** Numeric precision of the engine clock. */
    var precision: Double
}

/** Global animation settings, upstream `export namespace globals` of `animejs`. */
external interface Globals {
    /** Default parameters inherited by all animations. */
    var defaults: DefaultsParams

    /** Precision of the engine clock. */
    var precision: Double

    /** Global time scale multiplier. */
    var timeScale: Double

    /** Threshold below which tick updates are skipped. */
    var tickThreshold: Double

    /** Hooks installed by the official editor, or `null`. */
    var editor: JsAny?
}
