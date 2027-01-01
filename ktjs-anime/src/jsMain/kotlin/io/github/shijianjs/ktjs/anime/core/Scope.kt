package io.github.shijianjs.ktjs.anime.core

import js.objects.Record
import js.objects.unsafeJso
import kotlin.js.JsAny
import kotlin.js.JsName
import kotlin.js.unsafeCast

/** Cleanup callback returned by a scope constructor, upstream `ScopeCleanupCallback`. */
typealias ScopeCleanupCallback = (Scope?) -> JsAny

/** Constructor callback registered on a scope, upstream `ScopeConstructorCallback`. */
typealias ScopeConstructorCallback = (Scope?) -> ScopeCleanupCallback?

/** A method registered on a scope, upstream `ScopeMethod`. */
typealias ScopeMethod = (JsAny) -> JsAny

/** A callback invoked with a [Scope], upstream `ScopedCallback`. */
typealias ScopedCallback<T> = (Scope) -> T

/** Parameters of `createScope`, upstream `ScopeParams`. */
external interface ScopeParams {
    /** Root element, selector or framework ref that limits the scope. */
    var root: JsAny?

    /** Default parameters inherited by animations created inside the scope. */
    var defaults: DefaultsParams?

    /** Named media queries, `Record<string, string>`. */
    var mediaQueries: Record<String, String>?
}

/** Builds a [ScopeParams] object. */
fun scopeParams(build: ScopeParams.() -> Unit): ScopeParams = unsafeJso(build)

/** A React-style ref accepted by [ScopeParams.root]. */
external interface ReactRef {
    /** The referenced element, when mounted. */
    var current: JsAny?
}

/** An Angular-style ref accepted by [ScopeParams.root]. */
external interface AngularRef {
    /** The referenced element. */
    var nativeElement: JsAny?
}

/** Wraps a [ReactRef] as a scope root. */
fun ScopeRoot(ref: ReactRef): JsAny = ref.unsafeCast<JsAny>()

/** Wraps an [AngularRef] as a scope root. */
fun ScopeRoot(ref: AngularRef): JsAny = ref.unsafeCast<JsAny>()

/**
 * A reactive scope for animations and DOM queries, upstream `class Scope`.
 *
 * Created with [io.github.shijianjs.ktjs.anime.createScope].
 */
external class Scope {
    /** Default parameters inherited by animations created inside the scope. */
    var defaults: DefaultsParams

    /** Root element or document that limits the scope. */
    var root: JsAny

    /** Constructors re-run on refresh. */
    var constructors: Array<ScopeConstructorCallback>

    /** Cleanup callbacks of [constructors]. */
    var revertConstructors: Array<ScopeCleanupCallback>

    /** Revertible objects registered in the scope. */
    var revertibles: Array<JsAny>

    /** Constructors that only run once. */
    var constructorsOnce: Array<ScopeConstructorCallback>

    /** Cleanup callbacks of [constructorsOnce]. */
    var revertConstructorsOnce: Array<ScopeCleanupCallback>

    /** Revertible objects registered once. */
    var revertiblesOnce: Array<JsAny>

    /** Whether the scope only runs constructors once. */
    var once: Boolean

    /** Current index inside a once run. */
    var onceIndex: Double

    /** Named methods registered on the scope. */
    var methods: Record<String, ScopeMethod>

    /** Matches of the named media queries. */
    var matches: Record<String, Boolean>

    /** Media query lists of the named media queries. */
    var mediaQueryLists: Record<String, JsAny>

    /** Arbitrary user data carried by the scope. */
    var data: Record<String, JsAny>

    /** Registers a revertible object with the scope. */
    fun register(revertible: JsAny)

    /** Runs [cb] with this scope as the current scope. */
    fun <T> execute(cb: ScopedCallback<T>): T

    /** Re-runs the scope's constructors and refreshes registered revertibles. */
    fun refresh(): Scope

    /** Registers a named method on the scope. */
    @JsName("add")
    fun add(name: String, method: ScopeMethod): Scope

    /** Registers a constructor callback on the scope. */
    @JsName("add")
    fun add(constructor: ScopeConstructorCallback): Scope

    /** Registers a constructor callback that only runs once. */
    fun addOnce(constructor: ScopeConstructorCallback): Scope

    /** Creates a timer or animation whose playhead is kept by the scope. */
    fun keepTime(cb: ScopeMethod): Timer

    /** Handles media query and DOM events. */
    fun handleEvent(e: JsAny)

    /** Reverts every registered object and cleanup callback. */
    fun revert()
}
