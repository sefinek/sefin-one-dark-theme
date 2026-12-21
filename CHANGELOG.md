# Changelog

## [1.1.6]

- Fixed inline code formatting in the What's New dialog.
- Clarified the installation steps for Islands themes and added a comparison of all four theme variants to the README.
- Switched the release workflow to the GitHub CLI and added a SHA-256 checksum for the plugin ZIP.
- Updated Gradle to 9.9.4, Kotlin to 2.5.0, the target platform to IntelliJ IDEA 2026.3.2, and `globals` to 17.15.1.
- Other minor quality improvements.

## [1.1.5]

- Fixed the update notification, which was never shown because the plugin version could not be read from the jar manifest.
- Updated Gradle to 9.9.1, IntelliJ Platform Gradle Plugin to 2.20.1, and the target platform to IntelliJ IDEA 2026.3.

## [1.1.4]

- Updated Gradle, Kotlin, IntelliJ Platform Gradle Plugin, and JavaScript tooling to their latest stable versions.
- Updated the release workflow to use the latest stable Java setup action.

## [1.1.3]

- Updated dependencies to their latest versions.
- Other project improvements.

## [1.1.2]

- Removed a duplicate color entry that caused incorrect text rendering in template languages.
- Removed unused color definitions from the Islands variant.
- Unified HEX color notation and tag formatting across all theme files.
- Minor optimizations in the Kotlin file.

## [1.1.1]

- Refined the background colors of the editor, toolbars, editor tabs, dialog windows, and project panel.
- Added separate editor color schemes for the Islands variants so the editor remains consistent with the panel colors.
- Unified the HEX color notation.
- Changed the `themeProvider` identifiers to new custom UUIDs. You need to select the Sefin One Dark theme again in settings. Make sure the Editor Color Scheme matches the selected theme; otherwise, the editor appearance may become inconsistent.
- Minor project improvements.

## [1.1.0]

- Cleaned up some project data and organizational structure.
- Reworked source theme resources around Sefin naming, packaging, and generated Vivid variants.
- Added an in-IDE notification with a changelog after updating the plugin.
- Minor logo tweaks.

## [1.0.0]

- The palette has been slightly darkened and cooled down.
- The main editor background is darker, and some colors are less yellowish, which looks significantly better especially on OLED and QD-OLED panels.
- Refined contrast in selected places to better match the main background.
- Reduced the brightness of inlay hints so they are less distracting while editing.
- Refined popup and dialog backgrounds, borders, and contrast to better match the main theme background.
- Refreshed `pluginIcon.svg` with a cleaner, more modern version of the existing atom icon.
- Updated dependencies and minor project fixes.

[1.1.6]: https://github.com/sefinek/sefin-one-dark-theme/compare/v1.1.5...v1.1.6
[1.1.5]: https://github.com/sefinek/sefin-one-dark-theme/compare/v1.1.4...v1.1.5
[1.1.4]: https://github.com/sefinek/sefin-one-dark-theme/compare/v1.1.3...v1.1.4
[1.1.3]: https://github.com/sefinek/sefin-one-dark-theme/compare/v1.1.2...v1.1.3
[1.1.2]: https://github.com/sefinek/sefin-one-dark-theme/compare/v1.1.1...v1.1.2
[1.1.1]: https://github.com/sefinek/sefin-one-dark-theme/compare/v1.1.0...v1.1.1
[1.1.0]: https://github.com/sefinek/sefin-one-dark-theme/compare/v1.0.0...v1.1.0
[1.0.0]: https://github.com/sefinek/sefin-one-dark-theme/releases/tag/v1.0.0
