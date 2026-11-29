HumTone Studio Android 工程（v1.1）

说明
- 这是可由 Android Studio 打开的 Android WebView 工程，不是已编译的 APK。
- 已内置 HumTone Studio 网页文件和新版图标。
- 已配置 JavaScript、DOM 本地存储和 Android 麦克风权限请求。
- 本地资源通过 HTTPS 风格的 WebViewAssetLoader 域名加载，以满足 getUserMedia 的安全上下文要求。

生成 APK
1. Windows 安装 Android Studio（建议最新版稳定版）。
2. 解压本工程 ZIP。
3. Android Studio -> Open，选择解压后的 HumToneStudio_Android_Project 文件夹。
4. 等待 Gradle Sync 完成；按提示安装 Android SDK Platform 35 / Build Tools。
5. 菜单 Build -> Build Bundle(s) / APK(s) -> Build APK(s)。
6. 编译成功后，点通知中的 locate，或到 app/build/outputs/apk/debug/app-debug.apk 找到 APK。

安装到手机
- 将 app-debug.apk 传到 Android 手机并打开安装。
- 首次使用哼唱录音时允许麦克风权限。

重要限制
- 本工程复用当前网页版本，不会自动改善原有的音高识别准确率或乐器音色。
- APK 的本地保存依赖 Android WebView 数据；卸载应用或清除应用数据可能导致项目丢失，建议定期导出工程 JSON。
- 首次 Gradle 构建需要网络下载 Android Gradle Plugin / AndroidX 依赖。
- 这里提供的是 Android Studio 工程源文件；当前制作环境没有 Android SDK/Gradle，未在此处产出可直接安装的 APK。
