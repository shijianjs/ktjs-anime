# TODO

## ktjs-anime 上游 API 对齐

把上游 `animejs` 5.1.0-kt.1 的类型声明逐个落成 Kotlin/JS 声明，并让 demo、文档、
测试与之一致。

- 总计：23
- 已完成：22
- 明确不做：1
- 待完成：0

详细清单：[coverage.md](docs/development/coverage.md)
技术决策：[technical-decisions.md](docs/development/technical-decisions.md)

### 当前待办

无。上游 `animejs` 5.1.0 的公开导出已与 npm 5.1.0 对齐并全部建模；唯一排除项是
`animejs/adapters/three`，理由见 coverage.md。

### 已明确不做

- `adapters/three`：不属于 `animejs` 主入口的公开导出，依赖独立的 `three` npm 包；
  本项目只封装 MIT 授权的 `animejs` 5 动画核心及其公开入口。

### 注意事项

- 只封装 MIT 授权的 `animejs` 5 动画核心；未覆盖的导出项列在 coverage.md，不假装完成。
- 可选参数用重载而非 `null`：anime.js 的参数对象默认是 `{}`。
- 可调用的 JS 函数对象（如 `AnimatableProperty`、`SeededRandom`）用 external interface +
  `invoke` 扩展调用，避免 Kotlin 生成 `.invoke()` 成员访问。
- 有意放宽的类型逐条记在 `technical-decisions.md`，不得悄悄退回 `JsAny`。
