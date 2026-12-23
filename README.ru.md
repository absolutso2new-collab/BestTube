<div align="center">

<img src="docs/icon.svg" width="96" height="96" alt="BestTube">

# BestTube

**by w3ritt**

Быстрый нативный YouTube-клиент для **Windows, Android, Android TV, macOS, Linux и Web**.  
Без аккаунта Google. Без рекламы. Без телеметрии и слежки.

[English](README.md) · **Русский** · [简体中文](README.zh.md) · [Español](README.es.md)

[![Release](https://img.shields.io/github/v/release/absolutso2new-collab/BestTube?style=flat-square&label=релиз)](https://github.com/absolutso2new-collab/BestTube/releases)
[![Platforms](https://img.shields.io/badge/платформы-Windows%20%7C%20Android%20%7C%20macOS%20%7C%20Linux-2ea44f?style=flat-square)](https://github.com/absolutso2new-collab/BestTube/releases)
[![Telemetry](https://img.shields.io/badge/телеметрия-0%25-111111?style=flat-square)](#возможности)
[![License](https://img.shields.io/github/license/absolutso2new-collab/BestTube?style=flat-square)](LICENSE)

<br>

<img src="docs/tour.gif" width="880" alt="BestTube превью">

</div>

---

## Скачать

| Платформа | Скачать | Примечание |
|---|---|---|
| **Windows (x64)** | [Установщик (.msi)](https://github.com/absolutso2new-collab/BestTube/releases/latest/download/BestTube-3.0.1.msi) · [Portable (.zip)](https://github.com/absolutso2new-collab/BestTube/releases/latest/download/BestTube-3.0.1-win-x64-portable.zip) | Windows 10 / 11 — ничего доустанавливать не нужно |
| **Android / Android TV** | [APK](https://github.com/absolutso2new-collab/BestTube/releases/latest/download/BestTube-3.0.1.apk) | Android 8+ и Android TV |
| **macOS и Linux** | [Все релизы](https://github.com/absolutso2new-collab/BestTube/releases) | `.dmg` (Apple Silicon / Intel), `.deb`, `.rpm`, `.AppImage` |

---

## Возможности

- **Без аккаунта Google и рекламы:** смотри видео, Shorts и стримы до 4K напрямую, без трекеров и с нулевой телеметрией.
- **Мощный плеер на `libmpv`:** аппаратное декодирование (AV1 / VP9 / H.264), выбор качества и кодека, SponsorBlock, DeArrow и субтитры.
- **Встроенный режим «Музыка»:** отдельная вкладка, режим «только аудио», 10-полосный эквалайзер и синхронизированные тексты песен.
- **Полностью локальная библиотека:** подписки, история, плейлисты и офлайн-загрузки хранятся только на твоём устройстве.
- **Импорт и экспорт:** перенеси подписки, историю и плейлисты из Google Takeout, OPML, CSV или резервной копии BestTube в один клик.
- **Фокус и профили:** отключение Shorts и рекомендаций, несколько профилей и опциональная синхронизация через свой self-hosted сервер.

---

## Установка и первый запуск

### Windows
1. Скачай **`BestTube-3.0.1.msi`** из таблицы выше и запусти установщик.
   - *(Либо скачай **`BestTube-3.0.1-win-x64-portable.zip`**, распакуй в любую папку и запусти `BestTube.exe`.)*
2. Открой **BestTube** с рабочего стола или из меню «Пуск».

### Android / Android TV
1. Скачай **`BestTube-3.0.1.apk`** на телефон или телевизор.
2. Разреши установку из неизвестных источников при запросе и нажми **Установить**.

### Что делать после запуска
1. **Выбери язык** на стартовом экране (поддерживается 17+ языков, включая русский).
2. **Настрой внешний вид:** перейди в **Настройки → Экран и тема** (OLED Pure Black, тёмная, светлая, стекло).
3. **Наполни ленту:** выбери интересы, подпишись на каналы или импортируй свои данные через **Настройки → Ваши данные → Импорт** (Google Takeout, OPML, CSV, BestTube JSON).
4. **Настрой качество (по желанию):** в **Настройки → Качество** можно задать разрешение по умолчанию (до 4K), кодек (`Авто` / `AV1` / `VP9` / `H.264`) и максимальное качество звука.

---

## Опционально: свой сервер (Self-Hosted)

Для работы приложения на Windows и Android сервер **не требуется**. Он нужен только если хочется веб-доступ в браузере или единую библиотеку для нескольких устройств.

### Запуск через Python
```bash
git clone https://github.com/absolutso2new-collab/BestTube.git
cd BestTube
python server/besttube_server.py
```

### Запуск через Docker Compose
```bash
git clone https://github.com/absolutso2new-collab/BestTube.git
cd BestTube
cp .env.example .env
docker compose up -d
```

---

## Лицензия

AGPL-3.0. Автор и разработчик — **w3ritt**.  
BestTube является независимым проектом и не связан с YouTube или Google.
