<p align="center">
  <img src="assets/app-icon.png" width="160" alt="BlipSend app icon">
</p>

<h1 align="center">BlipSend</h1>
<p align="center"><b>Send files in a blip.</b></p>
<p align="center">Phone ↔ Android TV / Fire TV file transfer over your own Wi-Fi. No cloud, no account, no cables.</p>

---

## What is BlipSend?

BlipSend is a lightweight Android app that sends **any file** — APK, video, photo, document, ZIP, anything — between your **Android phone** and your **Android TV / Fire TV Stick**, in both directions, over the same Wi-Fi network.

It was built for one simple job: getting a file from your phone to your TV (or back) should take seconds, not a USB stick, a cloud upload, or a chat app that compresses everything.

One APK works on both phone and TV. The app detects what it is running on and adapts its interface automatically — touch UI on phone, D-pad remote UI on TV.

## Features

- **Any file, both ways** — phone → TV and TV → phone, full quality, no size limit
- **Automatic discovery** — open BlipSend on both devices, they find each other on the same Wi-Fi
- **6-digit pairing code** — first connection is confirmed with a code shown on the other device; paired devices are remembered
- **Resume + checksum** — if Wi-Fi drops mid-transfer, the transfer resumes where it stopped; every file is verified with SHA-256 so a file marked OK arrived exactly as sent
- **APK friendly** — send an APK to the TV, install it, then BlipSend asks *"APK installed. Do you want to clear app from storage?"* so installers don't pile up on limited TV storage
- **Share sheet** — long-press a file in any file manager → Share → BlipSend → pick your TV
- **Remembered devices** — previously connected devices are listed; long-press (phone) or the × button (TV) removes one
- **History** — every transfer listed with size, device and result; history clears itself after 11 days
- **Pixel design** — brown-pink pixel theme, animated starfield with shooting stars, pixel fonts and icons
- **Tiny** — under 1 MB, no ads, no account, no tracking

## How it works

```
┌─────────────┐   same Wi-Fi    ┌─────────────┐
│    Phone    │ ◄─────────────► │  Fire TV /  │
│  BlipSend   │  local network  │ Android TV  │
└─────────────┘   only          └─────────────┘
```

1. Both devices announce themselves on the local network and discover each other automatically.
2. The first time two devices meet, the receiving device shows a **6-digit pairing code**; type it on the sender to pair. After that, paired devices connect instantly.
3. Files stream directly device-to-device over Wi-Fi in chunks, with progress, speed and ETA.
4. If the connection drops, the receiver keeps the partial file and the next attempt **resumes** instead of restarting.
5. When a file finishes, both sides compare a **SHA-256 checksum** to prove the copy is perfect.

Nothing ever leaves your home network. There is no server.

See [`docs/WORKFLOW.md`](docs/WORKFLOW.md) for the full workflow and project structure.

## Install

Download **BlipSend.apk** from the [Releases](https://github.com/DevDoodle-69/BlipSend/releases) page — direct download: [BlipSend.apk v1.0](https://github.com/DevDoodle-69/BlipSend/releases/download/v1.0/BlipSend.apk), then:

**Phone**
1. Open the APK and allow "Install unknown apps" for your file manager/browser if asked.
2. Open BlipSend and grant the permissions it asks for (notifications, media, install apps).

**Fire TV / Android TV**
1. One-time: **Settings → My Fire TV → Developer Options → Apps from Unknown Sources** → allow your file manager (or use a downloader app to fetch the APK).
2. Install the APK, open BlipSend, grant permissions with the remote.
3. Every APK install shows the TV's own confirmation screen — that's Android, no app can skip it.

**First transfer**
1. Connect phone and TV to the **same Wi-Fi**.
2. Open BlipSend on both — your TV appears under *Nearby devices* on the phone.
3. Tap the TV, type the 6-digit code shown on the TV, pick a file, send. Done.

> Tip: after pairing once, you can also send from any app — Share → BlipSend.

## Privacy

- **Local only.** Transfers go directly between your devices on your Wi-Fi. No cloud, no relay server.
- **No account, no ads, no analytics, no tracking.**
- Pairing codes and remembered devices are stored only on your devices.
- History is stored locally and auto-clears after 11 days. Received files are yours — BlipSend never deletes them without asking.

Honest note: v1 traffic is protected by pairing + accept prompts on your home network, but is not TLS-encrypted. Use it on Wi-Fi you trust.

## Screenshots

### Android TV / Fire TV

<p align="center">
  <img src="assets/screenshots/tv-home-real.jpg" width="720" alt="BlipSend running on a real Fire TV Stick">
</p>

<p align="center">
  <img src="assets/screenshots/tv-home.png" width="720" alt="BlipSend home on Android TV">
</p>

<p align="center">
  <img src="assets/screenshots/tv-send.png" width="720" alt="Sending files from Android TV with BlipSend">
</p>

### Phone

<p align="center">
  <img src="assets/screenshots/phone-home.jpg" width="240" alt="BlipSend home on phone">
  <img src="assets/screenshots/phone-send.jpg" width="240" alt="Sending files from phone with BlipSend">
  <img src="assets/screenshots/phone-settings.png" width="240" alt="BlipSend settings on phone">
</p>

## Repository

```
BlipSend/
├── README.md
├── app/
│   └── src/main/
│       ├── AndroidManifest.xml
│       ├── java/blip/send/
│       │   ├── MainActivity.kt
│       │   ├── Discovery.kt
│       │   ├── Pairing.kt
│       │   ├── Transfer.kt
│       │   ├── Ui.kt
│       │   └── Store.kt
│       └── res/values/strings.xml
├── assets/
│   ├── app-icon.png
│   └── screenshots/
└── docs/
    └── WORKFLOW.md
```

The `app/` directory shows the project structure and workflow of the app: discovery, pairing, transfer, interface and storage. See [`docs/WORKFLOW.md`](docs/WORKFLOW.md) for how a transfer flows from pick to verified.

## Requirements

- Android 7.1 (API 25) or newer — phone, Android TV, or Fire TV
- Both devices on the same Wi-Fi network

## About

**Made with ♥ By NZ R**

- Instagram: [@me._.nzr](https://instagram.com/me._.nzr)

BlipSend is a personal project. The APK is provided for personal use; please don't modify or redistribute it as your own.
