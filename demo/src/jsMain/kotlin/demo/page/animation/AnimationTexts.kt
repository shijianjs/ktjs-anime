package demo.page.animation

import io.github.shijianjs.ktjs.dom.element.invoke
import io.github.shijianjs.ktjs.dom.i18n.Lang
import io.github.shijianjs.ktjs.dom.i18n.Localized

/** Every string this page shows, in one language. */
internal class AnimationTexts(
    override val i18nLang: Lang,
    val title: String,
    val summary: String,
    val timelineHeading: String,
    val timelineHint: String,
    val easingHeading: String,
    val easingHint: String,
    val play: String,
    val reset: String,
    val easingLabel: String,
) : Localized
