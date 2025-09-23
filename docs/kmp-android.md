# androidTarget v.s. androidLibrary


在 Kotlin Multiplatform (KMP) 中，`androidTarget()` 和 `androidLibrary()` 是两个不同的 Android 目标配置，它们有重要的区别：

## androidTarget() vs androidLibrary()

### 1. androidTarget()
- **用途**：用于创建 Android **应用**目标
- **输出**：生成 Android APK 或 AAB 文件
- **特点**：
  - 包含 Android 应用的所有功能
  - 可以独立运行
  - 包含 AndroidManifest.xml
  - 支持应用级别的配置

### 2. androidLibrary()
- **用途**：用于创建 Android **库**目标
- **输出**：生成 Android AAR 库文件
- **特点**：
  - 作为库被其他 Android 项目依赖
  - 不能独立运行
  - 不包含 AndroidManifest.xml
  - 主要用于代码共享

## 在您的项目中的使用

让我查看您当前的配置：


[1 tool called]

## 在您的项目中的选择

对于您的 `logger` 库项目，使用 `androidLibrary()` 是**正确的选择**，因为：

### 为什么选择 androidLibrary()：

1. **这是一个库项目**：`logger` 是一个日志库，会被其他项目依赖
2. **不需要独立运行**：库不需要生成 APK
3. **代码共享**：主要目的是提供跨平台的日志功能
4. **AAR 输出**：其他 Android 项目可以依赖这个 AAR 文件

### 如果使用 androidTarget() 会怎样：

```kotlin
// 如果使用 androidTarget() - 不推荐用于库项目
androidTarget {
    // 会尝试创建 Android 应用
    // 需要 AndroidManifest.xml
    // 输出 APK 而不是 AAR
}
```

## 总结

| 特性 | androidTarget() | androidLibrary() |
|------|----------------|------------------|
| **用途** | Android 应用 | Android 库 |
| **输出** | APK/AAB | AAR |
| **独立运行** | ✅ 可以 | ❌ 不可以 |
| **被其他项目依赖** | ❌ 不推荐 | ✅ 推荐 |
| **AndroidManifest.xml** | ✅ 需要 | ❌ 不需要 |
| **您的 logger 项目** | ❌ 不适合 | ✅ 适合 |

**结论**：您的 `logger` 项目使用 `androidLibrary()` 是完全正确的选择！