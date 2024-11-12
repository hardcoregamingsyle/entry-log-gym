# entry-log-gym

Logs every decision for the members to an append-only file, with no images, and can purge by age.

Still being filled in. The roadmap below is what I intend to do next.

## Recipes

### 1. Run it

The SDK is not in this repo. Get it from FaceOnLive (https://github.com/FaceOnLive/Face-Recognition-SDK-Android) and put the aar in `app/libs/`. Request a licence with your device's machine code (`FaceSdk.machineCode(context)`), then add `face.license=...` to `local.properties`. Import the project in Android Studio. It builds with compileSdk 34 and minSdk 24. Deploy to a phone, not an emulator. Identify a few photos, then watch the history fill. *Purge* removes old entries.

### 2. Change the threshold

Edit `Policy.kt`. The match limit is 0.80 and liveness is 0.50. Move them in small steps and re-test with the same photos each time.

### 3. Adapt it to your own member flow

Members look at the tablet on the turnstile and the gate opens on a match. Change the strings and the decision callback; the engine calls stay the same. Lighting swings a lot between early morning and evening, so enrol members under both if you can.

### 4. Hook it up to something

The decision comes back as plain Kotlin, so wiring it to a door, a server or another screen is a few lines. For a complete verification service with documents, see https://github.com/faceonlive/idv-agent.

## Credit

Uses the FaceOnLive Android SDK for detection, templates, liveness and the on-device gallery. SDK repo: https://github.com/FaceOnLive/Face-Recognition-SDK-Android
