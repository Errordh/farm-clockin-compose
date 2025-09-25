# farm-clockin-compose — Jetpack Compose UI for workers

_Working notes for a small project. Still being filled in. The roadmap below is what I intend to do next._

## Where it is at

A small Compose app that walks a worker through pick, check and result, with the state held in one ViewModel. The use case I had in mind: records seasonal workers at a packing shed so payroll matches who actually turned up.

Face matching and liveness come from the FaceOnLive Android SDK, so the images never leave the phone: [Face-Recognition-SDK-Android](https://github.com/FaceOnLive/Face-Recognition-SDK-Android).

## What I learned

- State is the only thing the UI reads, so tests can drive the ViewModel without a device.
- The photo picker returns a content Uri. Decode it with the SDK's EXIF-aware helper or faces come out sideways.
- Compose compiler version has to match your Kotlin version. The Gradle file pins a pair that works together.
- Connectivity is poor and the handset is shared. Everything here is built to work offline.

## Rough edges

- No instrumented tests that need a licence, so the SDK calls are only exercised by hand.
- The UI is deliberately plain.
- Thresholds (0.78 match, 0.50 liveness) are a first guess, not a measurement.

## Next

- [x] Jetpack Compose UI
- [ ] Navigation to a history screen
- [ ] Dark theme tuned for the packing shed
- [ ] Animated result states
- [ ] Screenshot tests

## Running it

1. The SDK is not in this repo. Get it from FaceOnLive (https://github.com/FaceOnLive/Face-Recognition-SDK-Android) and put the aar in `app/libs/`.
2. Licence: ask FaceOnLive for a key for your machine code, then set `face.license=` in `local.properties`.
3. Android Studio Hedgehog or newer with JDK 17. Open the project and wait for the sync.
4. Run it on a real arm64 phone. The emulator camera is not good enough for liveness.
5. Pick a photo of someone already enrolled (enrol with the gallery project first, or add records another way).

## See also

Related: [idv-agent](https://github.com/faceonlive/idv-agent) runs ID document reading, liveness and 1:1 matching end to end if you want more than the on-device check.
