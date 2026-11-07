# Mgubs Java Hooker V8 — Recovered Project

Deobfuscated Android Studio project recovered from `1.apk`.

## What was recovered

- App Java sources with **295 NPStringFog strings inlined** (plaintext permissions, URLs, messages)
- Layouts (`login.xml`, `main.xml`) and full `res/` tree
- Native/assets payloads (`libmain.so`, `Mgubs1`, `Mgubs2`)
- DexShell packer removed — manifest uses `android.app.Application`

## Open in Android Studio

1. Open the `mgubs-recovered` folder in Android Studio
2. Let Gradle sync (needs Android SDK 33)
3. Build: `./gradlew assembleDebug`

## Limits

- `com.mgubs.lib.dumper.BinaryFileProcessor` is a **stub** (class was not in any DEX)
- `libmain.so` native logic is not decompiled
- Some JADX artifacts remain in `MainActivity` (anonymous inner classes)

## Package

`cxoxm.mxgxuxbxs.jxaxvxa.hxoxoxkxexr` (kept as in original APK)