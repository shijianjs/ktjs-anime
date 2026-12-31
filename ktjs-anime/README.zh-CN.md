# ktjs-anime (module)

[`animejs`](https://www.npmjs.com/package/animejs) 5.1.0 的 Kotlin/JS wrapper。

一个 npm 包对应一个 Gradle 模块、一个 Kotlin 包
（`io.github.shijianjs.ktjs.anime`），含 `core`、`utils` 与 `easings` 子包。

## 安装

```kotlin
dependencies {
    implementation("io.github.shijianjs:ktjs-anime:5.1.0-kt.1")
}
```

## 用法

```kotlin
import io.github.shijianjs.ktjs.anime.animate
import io.github.shijianjs.ktjs.anime.animationParams
import io.github.shijianjs.ktjs.anime.core.EasingParam
import io.github.shijianjs.ktjs.anime.core.Target
import io.github.shijianjs.ktjs.anime.core.TargetsParam
import io.github.shijianjs.ktjs.anime.core.TweenParamValue
import io.github.shijianjs.ktjs.anime.core.property

fun slideIn(element: web.dom.Element) {
    animate(
        TargetsParam(Target(element)),
        animationParams {
            property("translateX", 240.0)
            duration = TweenParamValue(800.0)
            ease = EasingParam("outQuad")
        },
    )
}
```

- 被动画的属性在上游是索引签名键，所以用 `property(name, value)` 设置。
- 所有固定选项都是同一个参数对象上的带类型字段。
- `createTimeline()` / `createTimer()` 是真正的零参数重载：anime.js 用 `= {}` 解构参数对象，
  转发 `null` 会抛错。

## 构建与测试

```bash
./gradlew :ktjs-anime:jsBrowserTest
```

新增或升级 npm 依赖后，用官方源刷新共享锁文件（锁文件已入库，CI 没有镜像）：

```bash
./gradlew --stop
$env:npm_config_registry='https://registry.npmjs.org'
./gradlew kotlinUpgradePackageLock
```

## 许可证

MIT，与上游 `animejs` 包相同（Copyright (c) 2017 Julian Garnier）。
