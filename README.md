<div align="center">

<img src="docs/icon.svg" width="96" height="96" alt="BestTube">

# BestTube

**by w3ritt**

Fast, privacy-first YouTube client for **Windows, Android, Android TV, macOS, Linux & Web**.  
No Google account. No ads. No telemetry. No tracking.

**English** · [Русский](README.ru.md) · [简体中文](README.zh.md) · [Español](README.es.md)

[![Release](https://img.shields.io/github/v/release/absolutso2new-collab/BestTube?style=flat-square&label=release)](https://github.com/absolutso2new-collab/BestTube/releases)
[![Platforms](https://img.shields.io/badge/platforms-Windows%20%7C%20Android%20%7C%20macOS%20%7C%20Linux-2ea44f?style=flat-square)](https://github.com/absolutso2new-collab/BestTube/releases)
[![Telemetry](https://img.shields.io/badge/telemetry-zero-111111?style=flat-square)](#features)
[![License](https://img.shields.io/github/license/absolutso2new-collab/BestTube?style=flat-square)](LICENSE)

<br>

<img src="docs/tour.gif" width="880" alt="BestTube preview">

</div>

---

## Download

| Platform | Download | Notes |
|---|---|---|
| **Windows (x64)** | [Installer (.msi)](https://github.com/absolutso2new-collab/BestTube/releases/latest/download/BestTube-3.0.1.msi) · [Portable (.zip)](https://github.com/absolutso2new-collab/BestTube/releases/latest/download/BestTube-3.0.1-win-x64-portable.zip) | Windows 10 / 11 — no extra dependencies needed |
| **Android / Android TV** | [APK](https://github.com/absolutso2new-collab/BestTube/releases/latest/download/BestTube-3.0.1.apk) | Android 8+ & Android TV |
| **macOS & Linux** | [GitHub Releases](https://github.com/absolutso2new-collab/BestTube/releases) | `.dmg` (Apple Silicon / Intel), `.deb`, `.rpm`, `.AppImage` |

---

## Features

- **No Google account & zero tracking:** watch videos, Shorts, and livestreams directly up to 4K with no ads and zero telemetry.
- **Hardware-accelerated player:** powered by `libmpv` (AV1, VP9, H.264), full quality & FPS control, SponsorBlock, DeArrow, and subtitles.
- **Built-in Music mode:** dedicated Music tab, audio-only streaming, 10-band equalizer, and synchronized lyrics.
- **Your library stays yours:** subscriptions, watch history, playlists, and offline downloads are stored locally on your device.
- **Google Takeout import & export:** migrate your subscriptions, history, and playlists in one click.
- **Focus & profiles:** hide Shorts or recommendations, create separate profiles, or optionally sync via your own self-hosted server.

---

## Installation & Quick Start

### Windows
1. Download **`BestTube-3.0.1.msi`** from the table above and run the installer.
   - *(Or download **`BestTube-3.0.1-win-x64-portable.zip`**, extract anywhere, and launch `BestTube.exe`.)*
2. Launch **BestTube** from the Start Menu or Desktop shortcut.

### Android / Android TV
1. Download **`BestTube-3.0.1.apk`** on your phone or TV.
2. Allow installing from unknown sources if prompted, then tap **Install**.

### First-Run Setup
1. **Pick your language** on the welcome screen (17+ languages supported).
2. **Choose your theme** in **Settings → Display & theme** (OLED Pure Black, Light, Dark, Glass).
3. **Populate your feed:** pick topics/interests, subscribe to channels, or import your data from **Settings → Your data → Import** (Google Takeout, OPML, CSV, BestTube JSON).
4. **Adjust playback (optional):** open **Settings → Quality** to set your preferred resolution (up to 4K), codec (`Auto` / `AV1` / `VP9` / `H.264`), and audio quality.

---

## Optional: Self-Hosted Server

You do **not** need a server to use the desktop or mobile app. Run the server only if you want a web interface or a shared library across multiple devices.

### Run directly with Python
```bash
git clone https://github.com/absolutso2new-collab/BestTube.git
cd BestTube
python server/besttube_server.py
```

### Run with Docker Compose
```bash
git clone https://github.com/absolutso2new-collab/BestTube.git
cd BestTube
cp .env.example .env
docker compose up -d
```

---

## License

AGPL-3.0. Created and maintained by **w3ritt**.  
BestTube is independent software and is not affiliated with YouTube or Google.
