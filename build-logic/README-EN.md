# build-logic

The `build-logic` module defines project-specific convention plugins, designed to provide a unified configuration source for common module configurations.

## Design Philosophy

This architectural approach is based on the following best practices:

- [Square Blog: Herding Elephants](https://developer.squareup.com/blog/herding-elephants/)
- [Idiomatic Gradle](https://github.com/jjohannes/idiomatic-gradle)

## Core Benefits

By centralizing convention plugins in `build-logic`, we can:

- Eliminate duplicate build script configurations
- Remove messy `subproject` configurations
- Avoid the pitfalls of the `buildSrc` directory

## Architecture Overview

`build-logic` employs an `included build` pattern, configured in the root [`settings.gradle.kts`](../settings.gradle.kts).

The module consists of:

- **`convention` module**: Defines a set of convention plugins for all regular modules to use
- **Shared logic**: Contains Kotlin files for logic sharing between plugins, particularly useful for configuring Android components (libraries vs applications)

## References

> This project's build logic design is referenced from: [Github-Android-nowinandroid-build-logic](https://github.com/android/nowinandroid/tree/main/build-logic)
