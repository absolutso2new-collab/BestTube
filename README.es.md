<div align="center">

<img src="docs/icon.svg" width="96" height="96" alt="BestTube">

# BestTube

**by w3ritt**

Cliente nativo de YouTube rápido y enfocado en la privacidad para **Windows, Android, Android TV, macOS, Linux y Web**.  
Sin cuenta de Google. Sin anuncios. Sin telemetría. Sin rastreo.

[English](README.md) · [Русский](README.ru.md) · [简体中文](README.zh.md) · **Español**

[![Release](https://img.shields.io/github/v/release/absolutso2new-collab/BestTube?style=flat-square&label=versión)](https://github.com/absolutso2new-collab/BestTube/releases)
[![Platforms](https://img.shields.io/badge/plataformas-Windows%20%7C%20Android%20%7C%20macOS%20%7C%20Linux-2ea44f?style=flat-square)](https://github.com/absolutso2new-collab/BestTube/releases)
[![Telemetry](https://img.shields.io/badge/telemetría-cero-111111?style=flat-square)](#características)
[![License](https://img.shields.io/github/license/absolutso2new-collab/BestTube?style=flat-square)](LICENSE)

<br>

<img src="docs/tour.gif" width="880" alt="Vista previa de BestTube">

</div>

---

## Descargar

| Plataforma | Descarga | Notas |
|---|---|---|
| **Windows (x64)** | [Instalador (.msi)](https://github.com/absolutso2new-collab/BestTube/releases/latest/download/BestTube-3.0.1.msi) · [Portable (.zip)](https://github.com/absolutso2new-collab/BestTube/releases/latest/download/BestTube-3.0.1-win-x64-portable.zip) | Windows 10 / 11 — sin dependencias adicionales |
| **Android / Android TV** | [APK](https://github.com/absolutso2new-collab/BestTube/releases/latest/download/BestTube-3.0.1.apk) | Android 8+ y Android TV |
| **macOS y Linux** | [Todas las versiones](https://github.com/absolutso2new-collab/BestTube/releases) | `.dmg` (Apple Silicon / Intel), `.deb`, `.rpm`, `.AppImage` |

---

## Características

- **Sin cuenta de Google ni anuncios:** reproduce videos, Shorts y directos hasta en 4K sin rastreadores y con cero telemetría.
- **Reproductor con `libmpv`:** aceleración por hardware (AV1 / VP9 / H.264), control de calidad y FPS, SponsorBlock, DeArrow y subtítulos.
- **Modo Música integrado:** pestaña dedicada de Música, modo solo audio, ecualizador de 10 bandas y letras sincronizadas.
- **Biblioteca 100% local:** tus suscripciones, historial, listas de reproducción y descargas sin conexión se guardan en tu dispositivo.
- **Importación y exportación:** importa tus datos desde Google Takeout, OPML, CSV o copias de seguridad de BestTube en un clic.
- **Enfoque y perfiles:** oculta Shorts o recomendaciones, crea varios perfiles o sincroniza opcionalmente con tu propio servidor.

---

## Instalación y primeros pasos

### Windows
1. Descarga **`BestTube-3.0.1.msi`** desde la tabla superior y ejecuta el instalador.
   - *(También puedes descargar **`BestTube-3.0.1-win-x64-portable.zip`**, descomprimirlo y abrir `BestTube.exe`.)*
2. Abre **BestTube** desde el menú Inicio o el acceso directo del escritorio.

### Android / Android TV
1. Descarga **`BestTube-3.0.1.apk`** en tu teléfono o televisor.
2. Permite la instalación de fuentes desconocidas si el sistema lo solicita y pulsa **Instalar**.

### Configuración inicial
1. **Elige tu idioma** en la pantalla de bienvenida (más de 17 idiomas disponibles).
2. **Personaliza el tema** en **Ajustes → Pantalla y tema** (OLED Pure Black, Oscuro, Claro, Cristal).
3. **Configura tu feed:** elige temas de interés, suscríbete a canales o importa tus datos en **Ajustes → Tus datos → Importar** (Google Takeout, OPML, CSV, BestTube JSON).
4. **Calidad de video (opcional):** en **Ajustes → Calidad** puedes elegir la resolución predeterminada (hasta 4K), el códec (`Auto` / `AV1` / `VP9` / `H.264`) y la calidad de audio.

---

## Opcional: Servidor propio (Self-Hosted)

**No** necesitas un servidor para usar la app en Windows o Android. Úsalo solo si quieres acceso web o sincronizar una biblioteca compartida entre varios dispositivos.

### Ejecutar con Python
```bash
git clone https://github.com/absolutso2new-collab/BestTube.git
cd BestTube
python server/besttube_server.py
```

### Ejecutar con Docker Compose
```bash
git clone https://github.com/absolutso2new-collab/BestTube.git
cd BestTube
cp .env.example .env
docker compose up -d
```

---

## Licencia

AGPL-3.0. Creado y mantenido por **w3ritt**.  
BestTube es software independiente y no está afiliado con YouTube ni con Google.
