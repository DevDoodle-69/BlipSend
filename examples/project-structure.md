# Project structure (illustrative)

How a small single-APK phone + TV app like BlipSend is organised.
This is a simplified map of the *ideas*, not the real source tree.

```
blipsend/
├── app/
│   └── src/main/
│       ├── AndroidManifest.xml
│       ├── java/.../
│       │   ├── main screen
│       │   │
│       │   ├── discovery/
│       │   ├── pairing/
│       │   ├── transfer/
│       │   ├── storage/
│       │   └── ui/
│       └── res/
│           ├── mipmap-*/
│           ├── drawable/
│           └── values/
├── assets/
├── examples/
└── README.md
```

Key ideas:

- **One APK, two form factors.** The app checks at runtime whether it is on
  a phone or a TV and adapts layout, text ("Send files to your TV" vs
  "Send files to your phone") and input (touch vs D-pad).
- **No backend.** Discovery, pairing and transfer all happen on the local
  network between the two devices.
- **Small by design.** Native code, bundled pixel fonts/icons, no heavy
  frameworks — the whole APK is under 1 MB.
