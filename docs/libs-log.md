## gh-kotlin-logging 模块概要设计分析

### 1. 项目概述

**gh-kotlin-logging** 是一个轻量级的 Kotlin 多平台日志框架，为 Kotlin
提供了便捷且高性能的日志门面（facade）。该项目的主要目标是简化 Kotlin 中的日志记录，减少样板代码，并提供跨平台支持。

### 2. 核心设计理念

#### 2.1 懒加载消息评估

```kotlin
logger.debug { "Some $expensive message!" }
```

- 使用 lambda 表达式实现懒加载，只有在相应日志级别启用时才评估消息
- 避免不必要的字符串拼接和对象创建，提高性能

#### 2.2 自动日志器命名

```kotlin
private val logger = KotlinLogging.logger {}
```

- 自动从调用上下文推断日志器名称
- 减少手动指定类名的样板代码

#### 2.3 多平台支持

- 支持 JVM、Android、JavaScript、WASM、Native 等多个平台
- 使用 Kotlin Multiplatform 技术实现跨平台兼容

### 3. 架构设计

#### 3.1 分层架构

```
┌─────────────────────────────────────┐
│           应用层 (Application)        │
├─────────────────────────────────────┤
│         kotlin-logging API          │
├─────────────────────────────────────┤
│        平台特定实现层 (Platform)       │
│  ┌─────────┬─────────┬─────────────┐ │
│  │   JVM   │  JS/   │   Native    │ │
│  │  (SLF4J)│ WASM   │  (Console)  │ │
│  └─────────┴─────────┴─────────────┘ │
└─────────────────────────────────────┘
```

#### 3.2 核心组件

**1. KotlinLogging 对象**

- 提供静态工厂方法创建日志器
- 支持通过函数引用和字符串名称创建日志器

**2. KLogger 接口**

- 定义统一的日志记录接口
- 支持 5 个日志级别：TRACE、DEBUG、INFO、WARN、ERROR
- 提供懒加载和结构化日志功能

**3. 平台特定实现**

- **JVM**: 基于 SLF4J，支持 Logback、Log4j 等
- **Android**: 基于 SLF4J，支持 Android 原生日志
- **JS/WASM**: 控制台输出
- **Native**: 控制台输出

### 4. 关键特性

#### 4.1 懒加载消息评估

```kotlin
// 只有在 DEBUG 级别启用时才执行昂贵的字符串拼接
logger.debug { "Processing user ${user.id} with data ${expensiveComputation()}" }
```

#### 4.2 结构化日志

```kotlin
logger.atWarn {
    message = "User authentication failed"
    cause = exception
    payload = buildMap {
        put("userId", userId)
        put("attemptCount", attemptCount)
        put("timestamp", System.currentTimeMillis())
    }
}
```

#### 4.3 异常处理

```kotlin
// Kotlin 风格的异常日志记录
logger.error(exception) { "Failed to process request: $requestId" }
```

#### 4.4 方法入口/出口日志

```kotlin
fun processData(data: String): String {
    logger.entry(data)
    val result = performProcessing(data)
    return logger.exit(result)
}
```

### 5. 多平台支持策略

#### 5.1 平台特定实现

- **JVM**: 使用 SLF4J 作为底层，支持多种日志实现
- **Android**: 基于 SLF4J，可选择 Android 原生日志
- **JavaScript/WASM**: 直接输出到控制台
- **Native**: 控制台输出，支持不同操作系统

#### 5.2 依赖管理

- 使用 `compileOnly` 依赖避免强制引入特定日志实现
- 用户可以根据需要选择底层日志实现

### 6. 性能优化

#### 6.1 编译时优化

- 使用 `expect/actual` 机制实现平台特定优化
- 避免运行时反射和动态查找

#### 6.2 运行时优化

- 懒加载消息评估避免不必要的计算
- 日志级别检查在消息评估之前进行

### 7. 版本兼容性

#### 7.1 向后兼容

- 版本 5+ 与之前版本不兼容
- 包名从 `mu` 更改为 `io.github.oshai.kotlinlogging`
- 支持新旧版本并存使用

#### 7.2 依赖管理

- 不再自动提供 SLF4J 依赖
- 用户需要显式添加 SLF4J 实现

### 8. 使用场景

#### 8.1 适用场景

- Kotlin 多平台项目
- 需要高性能日志记录的应用
- 希望减少日志相关样板代码的项目
- 需要结构化日志的应用

#### 8.2 不适用场景

- 纯 Java 项目（建议直接使用 SLF4J）
- 对日志性能要求极高的场景
- 需要复杂日志配置的项目

### 9. 技术栈

- **语言**: Kotlin 2.1.21
- **构建工具**: Gradle 8.x
- **多平台**: Kotlin Multiplatform
- **测试框架**: JUnit 5
- **代码质量**: Spotless, Dokka
- **发布**: Maven Central, Sonatype

### 10. 总结

gh-kotlin-logging 是一个设计精良的 Kotlin 多平台日志框架，它通过懒加载、自动命名、结构化日志等特性，为
Kotlin 开发者提供了简洁而强大的日志记录能力。其多平台支持和性能优化使其成为 Kotlin 生态系统中的重要组件。
