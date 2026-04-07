# OpenBoard Pro

OpenBoard Pro is an open-source Android keyboard (IME) written in Kotlin.
The long-term product direction is SwiftKey-style typing with on-device
autocorrect, predictions, and gesture typing.

## Status

This repository currently contains **Phase 1** foundation work:

- Android project scaffold (Gradle + AGP 8.x, Kotlin 2.x)
- `InputMethodService` registration and metadata
- Minimal blank keyboard input view
- Settings activity reachable from IME metadata
- Baseline package structure for future phases

## Tech stack

- Kotlin 2.x
- Android Gradle Plugin 8.x
- minSdk 26 / targetSdk 35
- Room 2.6.x
- DataStore Preferences 1.1.x
- Kotlin Coroutines 1.8.x

## Build

```bash
./gradlew :app:assembleDebug
```

The generated debug APK is located at:

`app/build/outputs/apk/debug/app-debug.apk`

## Run locally (manual verification)

1. Install the APK on an Android 8.0+ device/emulator.
2. Enable **OpenBoard Pro Keyboard** in:
   `Settings > System > Languages & input > On-screen keyboard > Manage keyboards`.
3. Select OpenBoard Pro as the current keyboard.
4. Open any text field and verify the blank keyboard surface appears without crash.

## Repository layout

```text
openboard-pro/
├── app/
│   ├── src/main/java/com/openboard/
│   │   ├── ime/
│   │   ├── keyboard/
│   │   ├── gesture/
│   │   ├── prediction/
│   │   ├── clipboard/
│   │   ├── emoji/
│   │   ├── data/
│   │   └── settings/
│   └── src/main/res/
├── dictionaries/
├── docs/
└── README.md
```

## License

Apache License 2.0. See [LICENSE](LICENSE).
