package demo.page.animation

import io.github.shijianjs.ktjs.anime.animate
import io.github.shijianjs.ktjs.anime.animationParams
import io.github.shijianjs.ktjs.anime.core.EasingParam
import io.github.shijianjs.ktjs.anime.core.TargetsParam
import io.github.shijianjs.ktjs.anime.core.TimelinePosition
import io.github.shijianjs.ktjs.anime.core.TweenParamValue
import io.github.shijianjs.ktjs.anime.core.property
import io.github.shijianjs.ktjs.anime.core.tweenKeyValue
import io.github.shijianjs.ktjs.anime.createTimeline
import io.github.shijianjs.ktjs.anime.timelineParams
import io.github.shijianjs.ktjs.demo.page.DemoPage
import io.github.shijianjs.ktjs.demo.page.Row
import io.github.shijianjs.ktjs.demo.page.SectionBlock
import io.github.shijianjs.ktjs.dom.element.inlineStyle
import io.github.shijianjs.ktjs.dom.element.invoke
import io.github.shijianjs.ktjs.dom.i18n.Langs
import io.github.shijianjs.ktjs.dom.i18n.Translations
import io.github.shijianjs.ktjs.dom.i18n.invoke
import io.github.shijianjs.ktjs.vaadin.VaadinTagName
import io.github.shijianjs.ktjs.vaadin.select.SelectElement
import io.github.shijianjs.ktjs.vaadin.select.SelectEvents
import io.github.shijianjs.ktjs.vaadin.select.SelectItemData
import io.github.shijianjs.ktjs.vaadin.select.SelectVariants
import io.github.shijianjs.ktjs.vaadin.themablemixin.addTheme
import js.objects.unsafeJso
import web.cssom.number
import web.dom.clickEvent
import web.events.addEventHandler
import web.events.addHandler

/**
 * The animation page: both examples on one page, because they are one story — the timeline builds
 * children, the tween takes one value from a picker.
 *
 * The nodes are fields and the animations are built once; a language switch only rewrites text, so a
 * running or finished animation keeps its position while the copy changes.
 */
internal class AnimationPage : DemoPage() {

    private val boxes: List<Box> = (1..5).map { index -> Box.NAME { show(index) } }

    private val timelineStage: Stage = Stage.NAME().apply { boxes.forEach { append(it) } }

    private val easingStage: Stage = Stage.NAME()

    private val dotElement: Dot = Dot.NAME()

    private val timelinePlay = VaadinTagName.button()

    private val timelineReset = VaadinTagName.button()

    private val easingPlay = VaadinTagName.button()

    private val easingSelect: SelectElement = VaadinTagName.select {
        value = EASINGS.first()
        items = EASINGS.map { name ->
            unsafeJso<SelectItemData> {
                label = name
                value = name
            }
        }.toTypedArray()
    }.addTheme(SelectVariants.small, SelectVariants.labelAside)

    /** The staggered timeline; built once, restarted by the Play button. */
    private val timeline = createTimeline(timelineParams { autoplay = false }).apply {
        boxes.forEachIndexed { index, each ->
            add(
                TargetsParam(each.target()),
                animationParams {
                    property(
                        "translateY",
                        tweenKeyValue {
                            from = TweenParamValue(-120.0)
                            to = TweenParamValue(0.0)
                        },
                    )
                    property("opacity", 1.0)
                    duration = TweenParamValue(500.0)
                    ease = EasingParam("outBack")
                },
                TimelinePosition(index.toDouble() * 150.0),
            )
        }
    }

    init {
        animationTexts.bind(timelinePlay) { textContent = it.play }
        animationTexts.bind(timelineReset) { textContent = it.reset }
        animationTexts.bind(easingPlay) { textContent = it.play }
        animationTexts.bind(easingSelect) { label = it.easingLabel }

        val timelineSection = SectionBlock.NAME { show() }
        animationTexts.bind(timelineSection.heading) { textContent = it.timelineHeading }
        animationTexts.bind(timelineSection.hint) { textContent = it.timelineHint }
        timelineSection.body.append(Row.NAME { add(timelinePlay, timelineReset) }, timelineStage)

        val easingSection = SectionBlock.NAME { show() }
        animationTexts.bind(easingSection.heading) { textContent = it.easingHeading }
        animationTexts.bind(easingSection.hint) { textContent = it.easingHint }
        easingSection.body.append(Row.NAME { add(easingSelect, easingPlay) }, easingStage)

        attachDot()

        body.append(timelineSection.root, easingSection.root)

        timelinePlay.clickEvent.addHandler {
            resetBoxes()
            timeline.restart()
        }
        timelineReset.clickEvent.addHandler {
            timeline.pause()
            resetBoxes()
        }
        easingPlay.clickEvent.addHandler { playDot() }
        // The Vaadin select's value is exactly the `ease` name anime takes.
        easingSelect.addEventHandler(SelectEvents.valueChanged) { playDot() }
        animationTexts {
            val copy = it
            setTitle(copy.title)
            setSummary(copy.summary)
        }
    }

    /** The dot sits on the stage from the first paint; playing only restarts its position. */
    private fun attachDot() {
        easingStage.append(dotElement)
    }

    private fun resetBoxes() {
        boxes.forEach { each ->
            each.style.removeProperty("transform")
            each.inlineStyle.opacity = number(1.0)
        }
    }

    private fun playDot() {
        dotElement.style.removeProperty("transform")
        animate(
            TargetsParam(dotElement.target()),
            animationParams {
                property("translateX", 400.0)
                duration = TweenParamValue(1400.0)
                ease = EasingParam(easingSelect.value)
            },
        )
    }

    companion object : AnimationPageDefaultReference() {

        private val animationEnglish: AnimationTexts = AnimationTexts(
            i18nLang = Langs.EN,
            title = "Animation",
            summary = "Two real anime.js animations created through the Kotlin/JS wrapper: a timeline with " +
                "staggered children, and one tween whose easing comes from the picker.",
            timelineHeading = "Timeline with a stagger",
            timelineHint = "Each box starts 150 ms after the previous one, on a timeline built once at start-up.",
            easingHeading = "Single tween, easing from the picker",
            easingHint = "Choosing an easing plays the same tween again with the chosen curve.",
            play = "Play",
            reset = "Reset",
            easingLabel = "Easing",
        )
        private val animationChinese: AnimationTexts = AnimationTexts(
            i18nLang = Langs.ZH_HANS,
            title = "动画",
            summary = "两条通过 Kotlin/JS wrapper 创建的真实 anime.js 动画：一条带错开子项的时间线，" +
                "以及一条缓动取自下拉框的补间。",
            timelineHeading = "带错开的时间线",
            timelineHint = "每个方块比前一个晚 150 毫秒入场，时间线在启动时构建一次。",
            easingHeading = "单条补间，缓动取自下拉框",
            easingHint = "换一个缓动会按所选曲线重新播放同一条补间。",
            play = "播放",
            reset = "重置",
            easingLabel = "缓动",
        )
        private val animationTexts: Translations<AnimationTexts> = Translations(animationEnglish, animationChinese)
        /** The easing names the demo offers; all of them ship with `animejs`. */
        private val EASINGS: List<String> = listOf("outQuad", "outCubic", "outExpo", "outBounce", "outElastic")
    }
}
