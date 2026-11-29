HumTone Studio APK 云端编译指南

你不需要在自己的电脑安装 Android Studio。GitHub Actions 会在云端自动编译 APK。

一、上传工程
1. 登录 https://github.com
2. 点击右上角 + -> New repository
3. 仓库名称填写 HumToneStudio-Android
4. 选择 Public 或 Private 均可（建议 Private），点击 Create repository
5. 在新仓库页面选择 Add file -> Upload files
6. 解压本 ZIP，把解压后文件夹里面的所有内容（包括 .github 文件夹）拖到上传页面
   注意：要上传文件夹里的内容，不要只上传外层 ZIP。
7. 点击 Commit changes。

二、开始编译
1. 打开仓库顶部的 Actions 标签。
2. 如果出现提示，点击 I understand my workflows, go ahead and enable them。
3. 左侧选择 Build HumTone Studio APK。
4. 如果没有自动开始，点击 Run workflow -> Run workflow。
5. 等待任务变成绿色勾号（通常需要几分钟）。

三、下载 APK
1. 点开成功的工作流运行记录。
2. 页面下方 Artifacts 区域点击 HumTone-Studio-debug-apk。
3. 下载 ZIP 并解压，里面的 app-debug.apk 就是安装包。
4. 将 APK 传到 Android 手机，打开后按系统提示允许安装。

说明
- 这是 debug APK，适合个人测试和侧载安装，不是 Google Play 发布签名版本。
- GitHub Actions 工作流会在 main 分支 push 或手动运行时编译。
- 工程使用 Android Gradle Plugin 8.7.3、Gradle 8.9、Java 17。
- 不要把 GitHub 密码、访问令牌或其他密钥发给任何人；本流程不需要你提供密码给 ChatGPT。
