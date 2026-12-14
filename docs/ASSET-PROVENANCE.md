# Asset provenance and public-release checklist

Audit basis: local repository archive `CleanYourTV-Fusion.zip`, original Git revision `3e65f6c9e59440f698b4738ba447ede46b83d492`, and the subsequent terminal output from the successful fusion build. The audit is not legal clearance or a comprehensive secret scan. The latest post-test working tree was not uploaded in full.

| Asset group | Finding | Action before public distribution |
|---|---|---|
| `launcher/app/src/main/assets/mii/` | 11,027 files in the local archive. Character artwork includes renders derived from third-party models and sprites. | Obtain redistribution permission or provide independently created replacements / a local import workflow. Do not stage these assets for public release yet. |
| `res/raw/wii_wii_*.ogg` | All five are byte-identical to their corresponding upstream `wii_*.ogg` files at the audited revision. Upstream generation scripts describe original synthesized audio; the music script declares CC0. | Keep attribution and generation scripts; verify the corresponding license declarations. |
| `res/font/wii_outfit.ttf` | Byte-identical to upstream `outfit.ttf`; the repository contains the OFL license. | Keep the OFL and attribution. Also review the current Classic font variant. |
| `res/mipmap-xhdpi/wii_ic_launcher.jpg`, `res/drawable-nodpi/wii_banner.jpg` | Byte-identical to upstream `ic_launcher.jpg` and `banner.jpg` respectively. | Preserve attribution and review underlying rights. |
| New `custom_banner_*`, `theme_preview_*`, `custom_web_icon.png`, Halloween WebP images | Additional files without an identical upstream binary in the audited resource tree. | Confirm source and rights individually, or replace with original artwork. |
| `music/wii_menu.mp3` | Existing upstream path; not established as freely redistributable by this audit. | Verify provenance or replace/remove from the public distribution. |
| `mii_intro.mp3`, `mii_plaza.mp3`, `mii_editing.mp3`, `mii_parade.mp3` | Optional external files used by the local app; not present in the scanned repository archive. | Keep local; no commercial soundtrack redistribution without authorization. |

## Release checklist

- [ ] Confirm third-party artwork and audio redistribution rights or implement independently licensed replacements / local asset import.
- [ ] Ensure a clean public checkout builds and provides a useful missing-asset experience if local assets are omitted.
- [ ] Review changes, credentials, personal device identifiers, and local configuration; filename-only checks are insufficient.
- [ ] Confirm `LICENSE` and `launcher/FONT-LICENSE-OFL.txt` remain included.
- [ ] Verify on a real TV: both themes, Mii editor/plaza, weather, music, screensaver and optional Alexa/Sinric integration.
- [ ] Run `testDebugUnitTest` and `assembleDebug` again on the final public source.
- [ ] Add actual device screenshots only after checking the rights and removing private details.
- [ ] Configure a personal remote and review the exact staged files before committing/pushing. Keep the upstream remote intact.

Do not use `git add .` or publish the full local APK while this review is outstanding. A private repository does not automatically grant redistribution permission. No files need to be deleted from the working local build for the documentation step.
