# 折叠屏状态说明

Jetpack WindowManager 支持以下折叠屏状态：

- **FLAT**：设备完全展开，屏幕是平的，没有折叠或弯曲。
- **HALF_OPENED**：设备处于半折叠状态，铰链有一定角度，屏幕分为两个部分。
- **（部分设备）FULLY_CLOSED**：设备完全折叠，屏幕关闭或背对背。（主流 API 未直接定义）

本项目在悬浮窗演示页面中，动态检测并展示当前折叠屏状态，并根据状态自动调整悬浮窗位置。
# Jetpack WindowManager Demo

本项目演示了 Jetpack WindowManager 在折叠屏、分屏/多窗口、自由窗口等场景下的典型用法。

## 主要功能

- **折叠屏支持**：检测设备是否为折叠屏，获取折叠状态和铰链信息，动态调整布局。
- **分屏/多窗口检测**：判断应用是否处于分屏或多窗口模式，适配多任务环境。
	- 分屏模式是指用户可以在同一屏幕上同时运行两个或多个应用，应用窗口会被系统分割。
	- 多窗口模式（如自由窗口/浮窗）是指应用可以以窗口形式自由缩放和拖动。
	- 通过 WindowManager 可检测当前 Activity 是否处于分屏或多窗口状态，并根据实际窗口大小和位置动态调整 UI，保证在多任务环境下也有良好体验。
- **自由窗口适配**：获取窗口尺寸和位置，支持窗口缩放和拖动。
- **窗口布局变化监听**：实时监听窗口布局变化，响应屏幕旋转、分屏切换等。
- **响应式布局**：根据窗口状态自动调整 UI。
- **悬浮窗适配折叠屏**：演示悬浮窗在折叠屏设备上的适配。

## 主要页面说明

- `FoldScreenCaseActivity`：折叠屏场景演示，展示折叠状态和铰链信息。
- `MultiWindowCaseActivity`：分屏/多窗口场景演示，检测分屏模式。
- `FreeFormCaseActivity`：自由窗口场景演示，展示窗口尺寸。
- `FloatingWindowActivity`：悬浮窗适配折叠屏演示。
- `ResponsiveLayoutActivity`：响应式布局演示，根据窗口状态调整布局。

## Jetpack WindowManager 简介

Jetpack WindowManager 是 Google 推出的 Android Jetpack 组件，
用于帮助开发者适配新型设备（如折叠屏、分屏、自由窗口等），
统一不同厂商的窗口管理接口，简化多设备适配。

### 官方文档
- [Android Developers: WindowManager](https://developer.android.com/jetpack/androidx/releases/window)
- [折叠屏开发指南](https://developer.android.com/guide/topics/ui/foldables)

## 如何运行

1. 克隆本项目到本地。
2. 使用 Android Studio 打开并同步 Gradle。
3. 运行到支持折叠屏/分屏/自由窗口的设备或模拟器。
4. 在主页面点击不同按钮，体验各场景演示。

---
如需更多场景或定制功能，欢迎交流！
