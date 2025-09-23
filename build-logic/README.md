# 构建逻辑

`build-logic` 模块定义了项目特定的约定插件，旨在为通用模块配置提供统一的配置源。

## 设计理念

该架构设计主要基于以下最佳实践：

- [Square 博客：管理大象](https://developer.squareup.com/blog/herding-elephants/)
- [惯用 Gradle](https://github.com/jjohannes/idiomatic-gradle)

## 核心优势

通过在 `build-logic` 中集中管理约定插件，我们能够：

- 避免重复的构建脚本配置
- 消除混乱的 `subproject` 配置
- 规避 `buildSrc` 目录的潜在问题

## 架构说明

`build-logic` 采用 `included build` 模式，在根目录的 [`settings.gradle.kts`](../settings.gradle.kts) 中进行配置。

该模块包含：

- **`convention` 模块**：定义了一组约定插件，供所有普通模块使用
- **共享逻辑**：包含用于插件间逻辑共享的 Kotlin 文件，特别适用于 Android 组件（库与应用程序）的配置管理

## 参考资料

> 1. [Github-Android-nowinandroid-build-logic](https://github.com/android/nowinandroid/tree/main/build-logic)
> 2. [Understanding the Difference Between build-logic and buildSrc in Gradle](https://medium.com/@m.ahmed.taha251/understanding-the-difference-between-build-logic-and-buildsrc-in-gradle-78262a433c5e)
> 3. [Gradle-Structuring-Builds-Sharing Build Logic using buildSrc](https://docs.gradle.org/current/userguide/sharing_build_logic_between_subprojects.html)
