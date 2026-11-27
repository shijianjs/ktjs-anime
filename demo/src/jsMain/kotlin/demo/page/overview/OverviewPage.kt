package demo.page.overview

import demo.API_URL
import demo.DOCS_URL
import demo.SOURCE_URL
import io.github.shijianjs.ktjs.demo.page.DemoPage
import io.github.shijianjs.ktjs.demo.page.Row
import io.github.shijianjs.ktjs.demo.page.SectionBlock
import io.github.shijianjs.ktjs.demo.page.ink
import io.github.shijianjs.ktjs.demo.page.opensInNewTab
import io.github.shijianjs.ktjs.dom.element.invoke
import io.github.shijianjs.ktjs.dom.element.unaryPlus
import io.github.shijianjs.ktjs.dom.i18n.Langs
import io.github.shijianjs.ktjs.dom.i18n.Translations
import io.github.shijianjs.ktjs.dom.i18n.invoke
import web.html.HtmlTagName

/**
 * Landing page: what the library wraps, how it is consumed, where the reference lives.
 *
 * The sections are plain blocks, not components: they have nothing to swap at run time, so a component
 * per section would only add indirection.
 */
internal class OverviewPage : DemoPage() {

    init {
        addLink(overviewTexts.bind(HtmlTagName.a { textContent = ""; href = DOCS_URL; opensInNewTab() }) { textContent = it.docsLink })
        addLink(overviewTexts.bind(HtmlTagName.a { textContent = ""; href = API_URL; opensInNewTab() }) { textContent = it.apiLink })
        addLink(overviewTexts.bind(HtmlTagName.a { textContent = ""; href = SOURCE_URL; opensInNewTab() }) { textContent = it.sourceLink })

        val purpose = SectionBlock.NAME { show() }
        overviewTexts.bind(purpose.heading) { textContent = it.purposeHeading }

        val bullets = HtmlTagName.ul {
            List(4) { index -> overviewTexts.bind(+HtmlTagName.li()) { textContent = it.bullets.getOrNull(index).orEmpty() } }
        }
        purpose.body.append(overviewTexts.bind(HtmlTagName.p()) { textContent = it.body }, bullets)

        val coordinates = SectionBlock.NAME { show() }
        overviewTexts.bind(coordinates.heading) { textContent = it.coordinatesHeading }
        overviewTexts.bind(coordinates.hint) { textContent = it.coordinatesNote }
        coordinates.body.append(
            Row.NAME { add(HtmlTagName.code { ink(); textContent = "implementation(\"io.github.shijianjs:ktjs-anime:4.5.0-kt.1\")" }) },
            Row.NAME { add(overviewTexts.bind(HtmlTagName.a { textContent = ""; href = SOURCE_URL; opensInNewTab() }) { textContent = it.sourceLink }) },
        )

        val next = SectionBlock.NAME { show() }
        overviewTexts.bind(next.heading) { textContent = it.nextHeading }
        next.body.append(overviewTexts.bind(HtmlTagName.p()) { textContent = it.nextBody })

        body.append(purpose.root, coordinates.root, next.root)
        overviewTexts {
            val copy = it
            setTitle(copy.title)
            setSummary(copy.summary)
        }
    }

    companion object : OverviewPageDefaultReference() {

        private val overviewEnglish: OverviewTexts = OverviewTexts(
            i18nLang = Langs.EN,
            title = "Overview",
            summary = "A Kotlin/JS wrapper for anime.js: typed targets, tween parameters, timelines and " +
                "easings, with no `JsAny` in the public API.",
            docsLink = "Documentation",
            sourceLink = "Source repository",
            apiLink = "API reference",
            purposeHeading = "What it wraps",
            body = "anime.js takes plain objects: `{ targets, translateX, duration, ease }`. In Kotlin those " +
                "objects would be `JsAny` literals; this wrapper models the same options as declarations, so " +
                "a misspelled property or a wrong value type fails at compile time instead of at runtime.",
            bullets = listOf(
                "Target / TargetsParam — a DOM node or a selector, typed.",
                "animationParams { } and timelineParams { } — the option objects of `animate` and `createTimeline`.",
                "EasingParam, TweenParamValue — the value types anime accepts for `ease` and `duration`.",
                "TimelinePosition — where a child animation starts on the timeline.",
            ),
            coordinatesHeading = "Coordinates",
            coordinatesNote = "The demo next to this site is built with the library itself, so every page doubles as an integration test.",
            installLabel = "Gradle coordinate",
            nextHeading = "Reading order",
            nextBody = "The overview, then the animation page: a staggered timeline and a single tween whose easing comes from a picker.",
        )
        private val overviewChinese: OverviewTexts = OverviewTexts(
            i18nLang = Langs.ZH_HANS,
            title = "概览",
            summary = "anime.js 的 Kotlin/JS 封装：类型化的目标、补间参数、时间线与缓动，公开 API 里没有 `JsAny`。",
            docsLink = "使用文档",
            sourceLink = "源码仓库",
            apiLink = "API 文档",
            purposeHeading = "它封装了什么",
            body = "anime.js 收的是普通对象：`{ targets, translateX, duration, ease }`。在 Kotlin 里这些对象只能写成 " +
                "`JsAny` 字面量；这个封装把同一套选项变成声明，属性拼错或类型不对在编译期就报错，而不是运行时才失效。",
            bullets = listOf(
                "Target / TargetsParam —— DOM 节点或选择器，带类型。",
                "animationParams { } 与 timelineParams { } —— `animate` 与 `createTimeline` 的选项对象。",
                "EasingParam、TweenParamValue —— anime 接受的 `ease` 与 `duration` 取值类型。",
                "TimelinePosition —— 子动画在时间线上的起点。",
            ),
            coordinatesHeading = "坐标",
            coordinatesNote = "这个站点旁边的 demo 本身就用这个库搭建，每页同时充当它的集成测试。",
            installLabel = "Gradle 坐标",
            nextHeading = "建议顺序",
            nextBody = "先看概览，再看动画页：一条带错开的时间线，和一条缓动取自下拉框的补间。",
        )
        private val overviewTexts: Translations<OverviewTexts> = Translations(overviewEnglish, overviewChinese)
    }
}
