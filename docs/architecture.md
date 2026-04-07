# OpenBoard Pro Architecture (Phase 1)

## Scope

Phase 1 establishes the minimum Android IME plumbing so the keyboard can be installed and enabled.

Implemented foundation:

- Android app scaffold (`minSdk 26`, `targetSdk 35`)
- IME service registration (`OpenBoardIME`)
- IME metadata (`res/xml/method.xml`)
- Stub settings activity + preference fragment
- Blank keyboard input view to validate lifecycle and rendering

## Runtime Flow

1. Android discovers `OpenBoardIME` via `android.view.InputMethod` service intent.
2. System reads IME metadata from `@xml/method`.
3. When user selects the IME and focuses an input field:
   - `onCreateInputView()` inflates `view_keyboard_blank.xml`
   - `onStartInput()` is invoked for each target editor
   - `onFinishInput()` is invoked when input session ends
4. Settings can be launched from system IME settings using the declared `settingsActivity`.

## Next Phases

- Replace blank input view with custom keyboard rendering and touch handling
- Introduce keyboard layout model and input dispatch
- Add DataStore-backed settings and Room-backed lexical data
