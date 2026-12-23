<div align="center">

<img src="docs/icon.svg" width="96" height="96" alt="BestTube">

# BestTube

**by w3ritt**

YouTube client without a Google account, ads, telemetry, or tracking.

<img src="docs/tour.gif" width="860" alt="BestTube preview">

</div>

## Download

| Platform | Download | Notes |
|---|---|---|
| **Windows** | [Installer (.msi)](https://github.com/absolutso2new-collab/BestTube/releases/latest/download/BestTube-3.0.1.msi) · [Portable (.zip)](https://github.com/absolutso2new-collab/BestTube/releases/latest/download/BestTube-3.0.1-win-x64-portable.zip) | Windows 10 / 11 (x64) |
| **Android / Android TV** | [APK](https://github.com/absolutso2new-collab/BestTube/releases/latest/download/BestTube-3.0.1.apk) | Android 8+ & Android TV |
| **macOS / Linux** | [All Releases](https://github.com/absolutso2new-collab/BestTube/releases) | Built automatically via GitHub Actions |

## Features

- Watch YouTube without a Google account, ads, telemetry, or tracking.
- Local subscriptions, watch history, playlists, and offline downloads.
- Multi-user profiles and optional self-hosted server for household sync.
- Import & export library data (Google Takeout, OPML, BestTube JSON).

## Run Self-Hosted Server

```bash
python server/besttube_server.py
```

Or with Docker Compose:

```bash
cp .env.example .env
docker compose up -d
```

## License

AGPL-3.0. Created by **w3ritt**.  
BestTube is independent software and is not affiliated with YouTube or Google.
