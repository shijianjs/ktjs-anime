package io.github.shijianjs.ktjs.anime

import io.github.shijianjs.ktjs.anime.core.EasingParam
import io.github.shijianjs.ktjs.anime.core.Keyframes
import io.github.shijianjs.ktjs.anime.core.StaggerJitter
import io.github.shijianjs.ktjs.anime.core.StaggerSeed
import io.github.shijianjs.ktjs.anime.core.StaggerUse
import io.github.shijianjs.ktjs.anime.core.Target
import io.github.shijianjs.ktjs.anime.core.TargetsParam
import io.github.shijianjs.ktjs.anime.core.TweenParamValue
import io.github.shijianjs.ktjs.anime.core.animatableParams
import io.github.shijianjs.ktjs.anime.core.autoLayoutParams
import io.github.shijianjs.ktjs.anime.core.durationKeyframe
import io.github.shijianjs.ktjs.anime.core.durationKeyframes
import io.github.shijianjs.ktjs.anime.core.draggableParams
import io.github.shijianjs.ktjs.anime.core.percentageKeyframes
import io.github.shijianjs.ktjs.anime.core.invoke
import io.github.shijianjs.ktjs.anime.core.property
import io.github.shijianjs.ktjs.anime.utils.invoke
import io.github.shijianjs.ktjs.anime.core.scopeParams
import io.github.shijianjs.ktjs.anime.core.scrollObserverParams
import io.github.shijianjs.ktjs.anime.core.setParams
import io.github.shijianjs.ktjs.anime.core.staggerParams
import io.github.shijianjs.ktjs.anime.easings.inOutElastic
import io.github.shijianjs.ktjs.anime.text.textSplitterParams
import io.github.shijianjs.ktjs.anime.waapi.waapiAnimationParams
import io.github.shijianjs.ktjs.anime.core.keyframe
import io.github.shijianjs.ktjs.anime.waapi.property
import io.github.shijianjs.ktjs.anime.core.TweakRegister
import kotlin.js.JsAny
import kotlin.js.js
import kotlin.js.unsafeCast
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertNotNull
import kotlin.test.assertTrue
import web.dom.document
import web.html.HTMLElement

/** Exercises the anime.js 5 modules added beyond the core `animate` / `Timeline` / `Timer` API. */
class AnimeAdvancedTest {
    private fun box(id: String): HTMLElement {
        val element = document.createElement("div")
        element.setAttribute("id", id)
        document.body.appendChild(element)
        return element
    }

    @Test
    fun createAnimatableGeneratesTypedPropertySetters() {
        val target: JsAny = js("({ x: 0 })")
        val animatable = createAnimatable(
            TargetsParam(Target(target)),
            animatableParams {
                property("x", TweenParamValue(0.0).unsafeCast<JsAny>())
                duration = TweenParamValue(100.0)
                ease = EasingParam("linear")
            },
        )
        val setter = animatable.property("x")
        assertNotNull(setter)
        setter(100.0)
        val animation = animatable.animations["x"]
        assertNotNull(animation)
        animation.pause()
        animation.progress = 0.5
        assertEquals(50.0, animeUtils.get(TargetsParam(Target(target)), "x", false))
        animatable.revert()
    }

    @Test
    fun createDraggableUpdatesPositionAndReverts() {
        val element = box("draggable")
        val draggable = createDraggable(
            TargetsParam(Target(element)),
            draggableParams { x = true; y = false },
        )
        draggable.setX(42.0, true)
        assertEquals(42.0, draggable.x)
        assertTrue(draggable.enabled)
        draggable.disable()
        assertTrue(!draggable.enabled)
        draggable.enable()
        draggable.revert()
    }

    @Test
    fun createScopeExecutesAndReverts() {
        val scope = createScope(scopeParams {})
        var called = 0
        scope.add { called += 1; null }
        assertEquals(1, called)
        scope.refresh()
        assertEquals(2, called)
        scope.execute { assertEquals(scope, it) }
        scope.revert()
    }

    @Test
    fun waapiAnimatePausesSeeksAndReverts() {
        val element = box("waapi")
        val animation = waapiAnimate(
            TargetsParam(Target(element)),
            waapiAnimationParams {
                property("opacity", 0.5.unsafeCast<JsAny>())
                duration = 400.0
                autoplay = false
            },
        )
        assertEquals(400.0, animation.duration)
        animation.pause()
        animation.seek(200.0)
        assertEquals(0.5, animation.progress)
        animation.revert()
    }

    @Test
    fun scrollObserverAndEngineAreAvailable() {
        val element = box("scroll")
        val observer = onScroll(
            scrollObserverParams {
                target = TargetsParam(Target(element))
                debug = false
            },
        )
        assertTrue(!observer.reverted)
        observer.revert()
        assertTrue(observer.reverted)

        val precision = animeEngine.precision
        animeEngine.precision = 2.0
        assertEquals(2.0, animeEngine.precision)
        animeEngine.precision = precision
        assertNotNull(animeGlobals.defaults)
        assertTrue(animeVersion.isNotEmpty())
    }

    @Test
    fun svgTextAndLayoutHelpersRun() {
        val svg = document.createElementNS("http://www.w3.org/2000/svg", "svg")
        val path = document.createElementNS("http://www.w3.org/2000/svg", "path")
        path.setAttribute("d", "M 0 0 L 100 0")
        svg.append(path)
        document.body.appendChild(svg)

        val drawables = animeSvg.createDrawable(TargetsParam(path as web.svg.SVGGeometryElement))
        assertNotNull(drawables)
        assertTrue(drawables.isNotEmpty())
        assertNotNull(animeSvg.createMotionPath(TargetsParam(path as web.svg.SVGGeometryElement)))
        assertNotNull(animeSvg.morphTo(TargetsParam(path as web.svg.SVGGeometryElement)))

        val paragraph = box("split")
        paragraph.textContent = "Hello world"
        val splitter = animeText.splitText(paragraph, textSplitterParams { words = true; chars = true })
        assertTrue(splitter.words.isNotEmpty())
        splitter.revert()
        assertNotNull(animeText.scrambleText())

        val layout = createLayout(TargetsParam(Target(paragraph)).unsafeCast<JsAny>(), autoLayoutParams {})
        layout.record()
        layout.revert()
    }

    @Test
    fun percentageAndDurationKeyframesDriveTheValues() {
        val element = box("keyframes")
        val percentage = animate(
            TargetsParam(Target(element)),
            animationParams {
                keyframes = Keyframes(
                    percentageKeyframes {
                        keyframe("0%") { property("opacity", TweenParamValue(0.0)) }
                        keyframe("100%") { property("opacity", TweenParamValue(1.0)) }
                    },
                )
                duration = TweenParamValue(400.0)
                ease = EasingParam("linear")
            },
        )
        percentage.pause()
        percentage.progress = 0.5
        assertEquals(0.5, element.style.getPropertyValue("opacity").toDouble(), 0.05)
        percentage.revert()

        val frames = durationKeyframes(durationKeyframe { property("opacity", TweenParamValue(0.25)) })
        assertEquals(1, frames.size)
    }

    @Test
    fun staggerOptionsAndTweakRegisterAreTyped() {
        val fn = stagger(
            100.0,
            staggerParams {
                use = StaggerUse { _, index, _ -> index }
                jitter = StaggerJitter(5.0, 10.0)
                seed = StaggerSeed(42.0)
            },
        )
        assertNotNull(fn)
        val register = TweakRegister("custom", 0.0)
        assertEquals("custom", register.type)
    }

    @Test
    fun remainingEasesAndUtilsOverloadsWork() {
        val eases = animeEasings.eases
        assertEquals(0.0, eases.inOutElastic()(0.0), 0.0001)
        assertEquals(1.0, eases.inOutElastic()(1.0), 0.0001)
        assertTrue(eases.outInQuad(0.25) != eases.inOutQuad(0.25))
        assertEquals(1.0, animeEasings.parseEaseString("outBack(2)")(1.0), 0.0001)

        assertEquals(10.0, animeUtils.snap(12.0, arrayOf(0.0, 10.0, 20.0)))
        val target: JsAny = js("({ x: 7 })")
        animeUtils.set(TargetsParam(Target(target)), setParams { property("x", TweenParamValue(20.0)) })
        assertEquals(20.0, animeUtils.get(TargetsParam(Target(target)), "x", false))
        val rnd = animeUtils.createSeededRandom(1.0)
        assertTrue(rnd() in 0.0..1.0)
    }

    @Test
    fun seekAlternateAndRevertHaveTheExpectedTimingSemantics() {
        val element = box("seek")
        val animation = animate(
            TargetsParam(Target(element)),
            animationParams {
                property("translateX", 100.0)
                duration = TweenParamValue(1000.0)
                ease = EasingParam("linear")
                autoplay = false
            },
        )
        animation.pause()
        animation.seek(500.0)
        assertTrue(
            element.style.getPropertyValue("transform").contains("50"),
            "seek(500) moves the element halfway: ${element.style.getPropertyValue("transform")}",
        )
        animation.alternate()
        assertTrue(animation.backwards)
        animation.revert()
        assertEquals("", element.style.getPropertyValue("transform"))
    }
}
