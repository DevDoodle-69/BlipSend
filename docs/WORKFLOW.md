# BlipSend Workflow

## Overview

BlipSend moves files directly between an Android phone and an Android TV /
Fire TV Stick on the same Wi-Fi network. There is no cloud, no account and
no relay server.

## Flow

1. **Discovery** — Both devices announce themselves on the local network and
   find each other automatically. The phone shows the TV under
   *Nearby devices*; the TV shows the phone the same way.
2. **Pairing** — The first time two devices meet, the receiving device shows
   a 6-digit code. Type the code on the sending device to pair. Paired
   devices are remembered and connect instantly after that.
3. **Pick files** — Choose any file type, any size: APK, video, photo,
   document, ZIP. Files can also arrive through the Android share sheet.
4. **Transfer** — The file streams device-to-device over Wi-Fi in chunks,
   with progress, speed and ETA shown on both screens.
5. **Resume** — If Wi-Fi drops mid-transfer, the receiver keeps the partial
   file. The next attempt resumes from where it stopped.
6. **Verify** — Both sides compare a SHA-256 checksum when the file
   finishes. A file marked OK arrived exactly as it was sent.
7. **APK install** — A received APK can be installed straight away. After
   installing, BlipSend asks whether to clear the installer from storage.
8. **History** — Every transfer is listed with size, device and result.
   History records clear themselves after 11 days; received files stay.

## Project structure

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

- `MainActivity.kt` — app entry, screen routing, lifecycle
- `Discovery.kt` — finding devices on the same Wi-Fi
- `Pairing.kt` — 6-digit pairing code flow
- `Transfer.kt` — chunked transfer, resume, SHA-256 verify
- `Ui.kt` — pixel brown-pink interface for phone and TV
- `Store.kt` — device name, paired devices, settings, history
