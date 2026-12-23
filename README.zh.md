<div align="center">

<img src="docs/icon.svg" width="96" height="96" alt="BestTube">

# BestTube

**by w3ritt**

高速、注重隐私的原生 YouTube 客户端，支持 **Windows、Android、Android TV、macOS、Linux 和 Web**。  
无需 Google 账号 · 无广告 · 零遥测 · 无追踪。

[English](README.md) · [Русский](README.ru.md) · **简体中文** · [Español](README.es.md)

[![Release](https://img.shields.io/github/v/release/absolutso2new-collab/BestTube?style=flat-square&label=版本)](https://github.com/absolutso2new-collab/BestTube/releases)
[![Platforms](https://img.shields.io/badge/平台-Windows%20%7C%20Android%20%7C%20macOS%20%7C%20Linux-2ea44f?style=flat-square)](https://github.com/absolutso2new-collab/BestTube/releases)
[![Telemetry](https://img.shields.io/badge/遥测-0%25-111111?style=flat-square)](#核心功能)
[![License](https://img.shields.io/github/license/absolutso2new-collab/BestTube?style=flat-square)](LICENSE)

<br>

<img src="docs/tour.gif" width="880" alt="BestTube 预览">

</div>

---

## 下载安装

| 平台 | 下载链接 | 说明 |
|---|---|---|
| **Windows (x64)** | [安装包 (.msi)](https://github.com/absolutso2new-collab/BestTube/releases/latest/download/BestTube-3.0.1.msi) · [便携版 (.zip)](https://github.com/absolutso2new-collab/BestTube/releases/latest/download/BestTube-3.0.1-win-x64-portable.zip) | Windows 10 / 11，开箱即用 |
| **Android / Android TV** | [APK](https://github.com/absolutso2new-collab/BestTube/releases/latest/download/BestTube-3.0.1.apk) | 支持 Android 8+ 与 Android TV |
| **macOS & Linux** | [所有版本](https://github.com/absolutso2new-collab/BestTube/releases) | `.dmg` (Apple Silicon / Intel)、`.deb`、`.rpm`、`.AppImage` |

---

## 核心功能

- **无需 Google 账号、无广告、零遥测：** 直接观看最高 4K 视频、Shorts 和直播，无任何后台追踪。
- **高性能 `libmpv` 播放器：** 支持 AV1 / VP9 / H.264 硬件解码，自定义分辨率与帧率，内置 SponsorBlock、DeArrow 和字幕。
- **内置音乐模式：** 专属音乐标签页、仅音频播放、10 段均衡器与同步歌词。
- **数据完全本地化：** 订阅、观看历史、播放列表与离线缓存均保存在你的本地设备中。
- **一键导入导出：** 支持导入 Google Takeout、OPML、CSV 及 BestTube JSON 备份。
- **专注模式与多配置：** 支持隐藏 Shorts 和首页推荐，支持多用户配置及可选的自托管服务器同步。

---

## 安装与使用指南

### Windows
1. 从上方表格下载 **`BestTube-3.0.1.msi`** 并双击安装。
   - *（或者下载 **`BestTube-3.0.1-win-x64-portable.zip`**，解压后直接运行 `BestTube.exe`。）*
2. 从桌面快捷方式或开始菜单启动 **BestTube**。

### Android / Android TV
1. 下载 **`BestTube-3.0.1.apk`** 到手机或电视。
2. 如系统提示，允许安装来自未知来源的应用，然后点击 **安装**。

### 首次启动设置
1. **选择界面语言：** 首次打开时选择简体中文（支持 17+ 种语言）。
2. **自定义外观：** 进入 **设置 → 显示与主题**（支持 OLED 纯黑、深色、浅色、毛玻璃等）。
3. **导入或建立订阅：** 选择感兴趣的主题、订阅频道，或在 **设置 → 你的数据 → 导入** 中导入 Google Takeout / OPML / CSV。
4. **画质与音频（可选）：** 在 **设置 → 画质** 中设置默认分辨率（最高 4K）、视频编码（`自动` / `AV1` / `VP9` / `H.264`）与音质。

---

## 可选：自托管服务器 (Self-Hosted)

桌面端和移动端均**无需服务器**即可独立运行。仅在需要网页端访问或多设备共享媒体库时才需部署服务器。

### 使用 Python 运行
```bash
git clone https://github.com/absolutso2new-collab/BestTube.git
cd BestTube
python server/besttube_server.py
```

### 使用 Docker Compose 运行
```bash
git clone https://github.com/absolutso2new-collab/BestTube.git
cd BestTube
cp .env.example .env
docker compose up -d
```

---

## 许可证

AGPL-3.0。由 **w3ritt** 开发与维护。  
BestTube 为独立开源软件，与 YouTube 或 Google 无任何关联。
