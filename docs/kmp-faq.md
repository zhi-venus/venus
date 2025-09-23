### 1. iOS 启用 cocoapods时，如果打开的是‘iosApp.xcodeproj,提示找不到 Pods_iosApp.framework。

〉1. CocoaPods 的工作原理： CocoaPods 会生成一个 .xcworkspace 文件。这个 workspace 包含了： 您的原始项目 (iosApp.xcodeproj)、 Pods 项目 (Pods.xcodeproj)、 所有依赖关系的配置

〉2. 为什么直接打开 .xcodeproj 会失败，当您直接打开 iosApp.xcodeproj 时：Xcode 只加载了您的原始项目，没有加载 Pods 项目，因此找不到 Pods_iosApp.framework，链接器无法找到 CocoaPods 生成的框架

〉3. 为什么打开 .xcworkspace 会成功
当您打开 iosApp.xcworkspace 时：Xcode 加载了完整的 workspace，包含了您的项目 + Pods 项目，所有依赖关系都正确配置Pods_iosApp.framework 可以被正确找到和链接。


### 2. iOS 命令行运行

```sh
# 生成框架：
cd /Users/zzf/Work/venus && ./gradlew :apps:aido:app:generateDummyFramework
# 生成pods：
cd /Users/zzf/Work/venus/apps/aido/iosApp && pod install


# 构建应用
cd /Users/zzf/Work/venus/apps/aido/iosApp
xcodebuild -workspace iosApp.xcworkspace -scheme iosApp -destination 'platform=iOS Simulator,name=iPhone 16,OS=18.3.1' build

# 安装到模拟器
xcrun simctl install "iPhone 16" "/Users/zzf/Library/Developer/Xcode/DerivedData/iosApp-focdhnavrclasucxpgcdlvilwbgg/Build/Products/Debug-iphonesimulator/iosApp.app"

# 启动应用
xcrun simctl launch "iPhone 16" com.zhi.venus.aido
```