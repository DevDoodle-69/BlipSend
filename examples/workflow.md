# BlipSend workflow

## 1. Discovery
Both devices join the same Wi-Fi and announce themselves on the local
network ("I'm BlipSend, my name is Fire TV Stick, here's my address").
Each app listens for announcements and lists nearby devices automatically.
No typing IP addresses, no QR codes needed.

## 2. Pairing (first time only)
- Sender taps a device it has never met.
- Receiver shows a random **6-digit code** on its screen.
- Sender types the code. If it matches, both devices store a pairing
  token for each other.
- Next time, paired devices connect instantly — no code.
- Removing a remembered device deletes the token, so pairing is needed again.

## 3. Sending
- Sender picks one or more files (or shares a file into BlipSend).
- Receiver shows an accept prompt (paired devices can auto-accept if the
  user turned that on in Settings).
- Files stream in chunks over a direct local connection, with progress,
  speed and ETA on both screens.

## 4. Resume
- The receiver writes to a partial file and remembers how many bytes it has.
- If Wi-Fi drops or an app closes, the next attempt asks "how much do you
  already have?" and continues from that byte — never from zero.

## 5. Verify
- After the last byte, both sides compute a **SHA-256 checksum**.
- Match → the file is marked OK and moved to the received-files folder.
- Mismatch → the transfer is marked failed instead of silently keeping a
  broken file.

## 6. APK install helper
- If a received file is an APK, BlipSend offers to install it.
- After installation it asks: *"APK installed. Do you want to clear app
  from storage?"* — handy on TVs with little free space.

## 7. History
- Every transfer is recorded locally (file, size, device, result, time).
- Records older than **11 days** are deleted automatically.
- Received files themselves are never auto-deleted.
