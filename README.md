# Venus - Kotlin 多平台项目

```LOGO
     ██╗   ██╗███████╗███╗   ██╗██╗   ██╗███████╗
     ██║   ██║██╔════╝████╗  ██║██║   ██║██╔════╝
     ██║   ██║█████╗  ██╔██╗ ██║██║   ██║███████╗
     ╚██╗ ██╔╝██╔══╝  ██║╚██╗██║██║   ██║╚════██║
      ╚████╔╝ ███████╗██║ ╚████║╚██████╔╝███████║
       ╚═══╝  ╚══════╝╚═╝  ╚═══╝ ╚═════╝ ╚══════╝

                   Powered by @Zhi
```

这是一个针对 Android、iOS、Web、桌面端（JVM）和服务器的 Kotlin 多平台项目。

## 项目结构

* **[/composeApp](./composeApp/src)** 包含将在您的 Compose Multiplatform 应用程序中共享的代码。
  它包含几个子文件夹：
  - **[commonMain](./composeApp/src/commonMain/kotlin)** 包含所有目标平台通用的代码。
  - 其他文件夹包含仅针对文件夹名称中指示的平台编译的 Kotlin 代码。
    例如，如果您想在 Kotlin 应用的 iOS 部分使用 Apple 的 CoreCrypto，
    [iosMain](./composeApp/src/iosMain/kotlin) 文件夹将是放置此类调用的正确位置。
    同样，如果您想编辑桌面端（JVM）特定部分，[jvmMain](./composeApp/src/jvmMain/kotlin)
    文件夹是合适的位置。

* **[/iosApp](./iosApp/iosApp)** 包含 iOS 应用程序。即使您使用 Compose Multiplatform 共享 UI，
  您仍然需要为 iOS 应用提供这个入口点。这也是您应该为项目添加 SwiftUI 代码的地方。

* **[/server](./server/src/main/kotlin)** 用于 Ktor 服务器应用程序。

* **[/shared](./shared/src)** 包含将在项目所有目标平台之间共享的代码。
  最重要的子文件夹是 [commonMain](./shared/src/commonMain/kotlin)。如果愿意，您也可以在这里向平台特定的文件夹添加代码。

## 构建逻辑

**[/build-logic](./build-logic)** 定义了项目特定的约定插件，用于保持通用模块配置的单一真实来源。

这种方法主要基于：
- [Square 博客：管理大象](https://developer.squareup.com/blog/herding-elephants/)
- [惯用 Gradle](https://github.com/jjohannes/idiomatic-gradle)

通过在 `build-logic` 中设置约定插件，我们可以避免重复的构建脚本设置和混乱的 `subproject` 配置，
同时避免 `buildSrc` 目录的陷阱。
