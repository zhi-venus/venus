package com.zhi.venus.log

/**
 * Venus 日志接口，定义所有日志级别的方法
 *
 * 支持的日志级别（按优先级从低到高）：
 * - TRACE (2) - 最详细的日志信息，用于深度调试
 * - DEBUG (3) - 调试信息，开发阶段的主要工具
 * - INFO (4) - 信息性消息，记录重要事件和状态变化
 * - WARN (5) - 警告信息，记录潜在问题
 * - ERROR (6) - 错误信息，记录严重问题
 */
interface Logger {
    /**
     * TRACE - Most detailed and trivial log information.
     * Used for recording detailed program execution flow, variable value changes,
     * and very low-level debugging information.
     *
     * Usage scenarios: Deep tracking of code execution paths during development,
     * troubleshooting extremely subtle issues. Usually contains a large amount of information.
     *
     * Note: This level of logging should ALWAYS be disabled in release builds
     * to avoid performance overhead and prevent sensitive information leakage.
     */
    fun isTraceEnabled(): Boolean
    fun trace(
        marker: Any? = null,
        throwable: Throwable? = null,
        message: () -> Any?
    )

    /**
     * DEBUG - Debug information. Used for recording information that helps
     * understand program state and diagnose issues, but less trivial than VERBOSE.
     *
     * Usage scenarios: Main tool for development and debugging.
     * Used to record execution of key steps, method parameters, return values, loop states, etc.
     *
     * Note: Should be disabled in release builds.
     */
    fun isDebugEnabled(): Boolean
    fun debug(
        marker: Any? = null,
        throwable: Throwable? = null,
        message: () -> Any?
    )

    /**
     * INFO - Informational messages. Used to record important events, state changes,
     * or milestones during application runtime.
     * These messages usually indicate the program is running as expected.
     *
     * Usage scenarios: Record application lifecycle events
     * (such as Activity/Fragment creation/destruction), service start/stop,
     * user actions (such as button clicks), start/end of key business processes, etc.
     *
     * Note: Can be retained in release builds, but should be used carefully
     * to avoid recording too much information or sensitive data.
     */
    fun isInfoEnabled(): Boolean
    fun info(
        marker: Any? = null,
        throwable: Throwable? = null,
        message: () -> Any?
    )

    /**
     * WARN- Warning information. Indicates that potential problems or abnormal situations
     * have occurred, but the application can still continue to run.
     * These problems, while not affecting main functionality temporarily,
     * may indicate future errors or require attention.
     *
     * Usage scenarios: Record non-critical path exception handling (such as network request timeout
     * but retry successful), use of potentially deprecated APIs, configuration values outside
     * expected range but using default values, resource shortage warnings (such as low memory warnings), etc.
     *
     * Note: Should be retained in release builds to monitor potential issues.
     */
    fun isWarnEnabled(): Boolean
    fun warn(
        marker: Any? = null,
        throwable: Throwable? = null,
        message: () -> Any?
    )

    /**
     * ERROR - Error information. Indicates that relatively serious problems have occurred,
     * causing some functionality of the application to fail. Usually involves caught exceptions (Exception).
     *
     * Usage scenarios: Record critical business process failures
     * (such as login failure, payment failure, critical data loading failure),
     * caught unexpected exceptions, errors that cause functionality to be unavailable, etc.
     *
     * Note: MUST be retained in release builds as the main source for monitoring online errors.
     */
    fun isErrorEnabled(): Boolean
    fun error(
        marker: Any? = null,
        throwable: Throwable? = null,
        message: () -> Any?
    )
}
