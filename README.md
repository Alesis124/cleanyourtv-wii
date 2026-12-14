# CleanYourTV Wii – Custom Fusion 2.0.1

An independent community extension of [CleanYourTV](https://github.com/Gathin23/cleanyourtv) and [CleanYourTV Wii](https://github.com/camilocristancho14/cleanyourtv-wii), bringing a visual theme switcher and additional interactive channels to Android TV.

## What this extension adds

- **Original and Wii-inspired home screens:** visual theme cards, remote-friendly navigation, and Classic as the default theme.
- **Mii-style character editor:** customizable faces, hairstyles, outfits, body proportions and eight viewing angles; layered, pre-rendered character graphics rather than a real-time 3D engine.
- **Character plaza:** locally saved characters, walking and idle animations, blinking, and a pointer controlled with the remote's directional pad and OK button.
- **Weather channel:** automatic approximate IP-based location, manual city search and forecast data from Open-Meteo.
- **Music and screensaver:** optional local audio, volume controls and image/video screensaver features.
- **Localization:** Spanish and English fallback for the new features; existing launcher translations remain available.
- **TV integration:** Xiaomi-oriented Home and Mi button handling and Live TV access. Other device models may behave differently.
- **Upstream integration:** Alexa/Sinric-related code and screensaver selection integrated from Camilo's revision `3e65f6c`; device-level integration testing is still pending.

## Build and test

Requirements: JDK 17-compatible build environment (JDK 21 was used for the successful local build), Android SDK Platform 34, and the Gradle wrapper included in the repository. This module targets API 34 and declares minimum API 26.

```powershell
cd launcher
.\gradlew.bat testDebugUnitTest
.\gradlew.bat assembleDebug
```

On Linux/macOS, use `./gradlew` instead of `.\gradlew.bat`.

The debug APK is written to `launcher/app/build/outputs/apk/debug/app-debug.apk`. Local Windows validation completed successfully: 215 JVM tests, and a successful debug APK build. These checks do not replace device testing or guarantee compatibility with all TVs.

## Assets and distribution status

The complete local build contains graphics derived from third-party character models and sprites. Their redistribution rights have not been verified. This is a local development snapshot, **not yet a cleared public release**. Do not publish the bundled asset set or the full APK until permissions are checked or the assets are replaced/separated. See [asset provenance and release checklist](docs/ASSET-PROVENANCE.md).

Music files supplied locally are optional; do not redistribute commercial soundtracks without permission. The weather feature contacts external location and forecast services when used. Alexa/Sinric configuration is optional and should never contain public credentials.

## Credits and license

- **Gathin / Gathin23:** original CleanYourTV project.
- **Camilo / camilocristancho14:** CleanYourTV Wii implementation and upstream Wii-oriented enhancements.
- **Alejandro Moreno Lechado:** custom integration and additional channel development.
- All contributors to both upstream projects.

The original software license is retained in [LICENSE](LICENSE). The Outfit typeface has a separate [SIL Open Font License](launcher/FONT-LICENSE-OFL.txt). Third-party media are not automatically covered by the software's MIT license. Nintendo and Wii-related names belong to their respective owners; this project is unofficial and not affiliated with Nintendo.

For upstream installation, device compatibility, restoration, and original documentation, see [the preserved upstream README](README.upstream.md). Do not apply debloat scripts without reviewing the device-specific instructions first.
