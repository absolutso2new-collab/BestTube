## Troubleshooting

Start with the self-check. It tests every piece BestTube depends on and prints one line each:

```sh
docker compose exec besttube python3 /app/server/besttube_server.py --doctor
```

Home Compose users should use the home file and proxy environment from [household access](household-access.md#after-its-running) so the check runs against the correct service.

```
[ok  ] WARP proxy             127.0.0.1:40000 -> warp=on ip=2a09:...
[ok  ] YouTube reachable      via WARP
[ok  ] Search                 20 results
[ok  ] Video lookup           'Me at the zoo' -> 14 streams via VISIONOS
[ok  ] Stream download        10000 of 10000 bytes
[ok  ] yt-dlp (live streams)  /opt/venv/bin/yt-dlp
[ok  ] ffmpeg (HD downloads)  /usr/bin/ffmpeg
[ok  ] whisper (live captions) /opt/whisper/whisper-cli + ggml-base-q5_1.bin
[ok  ] State directory        /data
```

For a manual install, run `python3 server/besttube_server.py --doctor` with the same environment as the service.
When you open an issue, please paste this output together with `docker compose logs besttube --tail 100`.

### Videos don't play / "Sign in to confirm you're not a bot"

- **WARP proxy fails:** the container could not register or connect WARP. Check
  `docker compose logs besttube | grep -i warp`. Restarting the container usually fixes a first-start race:
  `docker compose restart besttube`.
- **WARP is on but videos still fail:** YouTube sometimes flags WARP addresses too. BestTube reconnects WARP for
  a fresh address automatically (at most every 45 s and 6 times per 30 min). Look for `[warp] rotated` in the logs.
  If it keeps rotating without success, wait a while; the limit protects you from hammering YouTube.
- **Search works but the video lookup fails:** YouTube may have changed the client the engine plays videos
  with. Look for `[engine]` lines in `docker compose logs besttube --tail 100`, update to the latest release
  (`git pull && docker compose pull && docker compose up -d`), and if that doesn't help, open an issue with
  the doctor's output.

### The page loads but nothing plays (black player, spinner forever)

- Open the browser's developer console and look for failed `/companion/videoplayback` or `/api/p/dash/` requests.
- If you put a login in front of BestTube, make sure it covers the whole site, not just `/`. The player loads
  video through `/companion/*` on the same address and needs the same session.
- `BESTTUBE_URL` in `.env` must be exactly the address you open in the browser, including `https://`.

### Live streams don't start

Live streams need yt-dlp and PO tokens from the `bgutil` container:

```sh
docker compose ps bgutil                 # must be running
docker compose logs besttube | grep live
```

A brand-new install can take a minute before the first PO token is ready.

### Live captions say "off"

The image was built without whisper.cpp (`WITH_WHISPER=0`), or the model download failed during the build.
Pull the prebuilt image (`docker compose pull besttube && docker compose up -d`), or rebuild with `docker compose build --no-cache besttube`.

### HTTPS certificate errors

Caddy gets a certificate automatically only if `BESTTUBE_SITE` is a real hostname that points at your server and
ports 80 and 443 are reachable from the internet. On a LAN without a domain, or behind your own reverse proxy,
use `BESTTUBE_SITE=:80` with `BESTTUBE_HTTP_BIND` for the host port: see "No domain, or your own reverse proxy?"
in the README.

### Health status

`docker compose ps` shows whether each container is healthy. BestTube also answers `GET /api/p/health` with a
small JSON status (WARP proxy on/off, rotations in the last 30 minutes, live captions available).
