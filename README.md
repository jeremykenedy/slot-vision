<p align="center">
  <a href="https://github.com/jeremykenedy/slot-vision#gh-light-mode-only"><picture><source media="(max-width: 600px) and (prefers-reduced-motion: reduce)" srcset="art/banner-mobile-still-light.476f80a3f155.svg"><source media="(prefers-reduced-motion: reduce)" srcset="art/banner-still-light.6bb6ba84b7e7.svg"><source media="(max-width: 600px)" srcset="art/banner-mobile-light.dfd0ae7e94a9.svg"><img src="art/banner-light.eea7f140e241.svg#gh-light-mode-only" alt="Slot Vision" width="800"></picture></a>
  <a href="https://github.com/jeremykenedy/slot-vision#gh-dark-mode-only"><picture><source media="(max-width: 600px) and (prefers-reduced-motion: reduce)" srcset="art/banner-mobile-still-dark.d274279a8fb1.svg"><source media="(prefers-reduced-motion: reduce)" srcset="art/banner-still-dark.7e263b16cb3e.svg"><source media="(max-width: 600px)" srcset="art/banner-mobile-dark.4b4704ad1559.svg"><img src="art/banner-dark.843b5d9f59b3.svg#gh-dark-mode-only" alt="Slot Vision" width="800"></picture></a>
</p>
<p align="center">A native TV screensaver with dimensional slot cabinets, moving reels and seasonal light.</p>

<p align="center"><strong><a href="https://github.com/jeremykenedy/fire-tv-toolkit#desktop-app">Install with Fire TV Toolkit</a></strong><br>Download Toolkit for macOS, Windows or Linux, connect your TV and open <a href="https://github.com/jeremykenedy/fire-tv-toolkit/blob/main/docs/DESKTOP.md#install-all-screensavers">Screensavers</a>.</p>
<p align="center">
  <a href="https://github.com/jeremykenedy/slot-vision/actions/workflows/ci.yml"><img src="https://github.com/jeremykenedy/slot-vision/actions/workflows/ci.yml/badge.svg?branch=main" alt="Build, tests and coverage"></a>
  <a href="LICENSE"><img src="https://img.shields.io/badge/License-Apache--2.0-blue" alt="Apache 2.0"></a>
</p>
<p align="center">
  <a href="https://github.com/jeremykenedy"><img src="https://img.shields.io/github/followers/jeremykenedy?label=Follow" alt="Follow on GitHub"></a>
  <a href="https://github.com/jeremykenedy/slot-vision/stargazers"><img src="https://img.shields.io/github/stars/jeremykenedy/slot-vision?label=Star" alt="Star on GitHub"></a>
  <a href="https://github.com/sponsors/jeremykenedy"><img src="https://img.shields.io/badge/Sponsor-GitHub-ea4aaa" alt="Sponsor on GitHub"></a>
</p>

Show some love by starring this repository on GitHub.

The signed APK is available from [Releases](https://github.com/jeremykenedy/slot-vision/releases). The [device evidence](docs/VERIFICATION.md) records physical Fire TV playback and the remaining untested platforms.

## Table of contents

- [Requirements](#requirements)
- [Installation](#installation)
- [Fire TV Toolkit](#fire-tv-toolkit)
- [Quick start](#quick-start)
- [Features](#features)
- [Configuration](#configuration)
- [Privacy](#privacy)
- [Testing](#testing)
- [Documentation](#documentation)
- [Screenshots](#screenshots)
- [License](#license)

## Requirements

Android API 23 or later, an OpenGL ES 3 renderer and a landscape display. Physical device compatibility and sustained performance require device testing; see the [verification matrix](docs/VERIFICATION.md). A computer installation uses Python 3 and ADB. Building requires JDK 21, Android SDK platform 36 and build-tools 36.0.0.

## Installation

Download the signed APK and its SHA-256 file from [Releases](https://github.com/jeremykenedy/slot-vision/releases). The guided installer verifies the published checksum before installing the latest version:

```sh
python3 install.py --serial YOUR_TV_IP:5555
```

Run the same command to update while retaining app preferences. The APK keeps its package and signing identity. To use a locally built APK, pass `--apk build/slot-vision.apk`. The installer installs the app without changing TV timers or screensaver selection. Before removal, select another screensaver in the TV settings or Toolkit, then run:

```sh
python3 install.py --serial YOUR_TV_IP:5555 --uninstall
```

Uninstalling removes this app's preferences. [Installation details](docs/INSTALLATION.md).

## Fire TV Toolkit

[Fire TV Toolkit](https://github.com/jeremykenedy/fire-tv-toolkit) provides guided ADB setup, verified screensaver installation, launcher choices, screensaver and sleep timers, and supported settings protection.

```sh
git clone https://github.com/jeremykenedy/fire-tv-toolkit.git
cd fire-tv-toolkit
node setup.js
firetv-screensavers --install=slot-vision --yes
firetv-set-screensaver --set=slot-vision --yes
```

To update, repeat `firetv-screensavers --install=slot-vision --yes`. To remove, choose another saver first, then run `firetv-screensavers --uninstall=slot-vision --yes --force`. Fire TV UI discovers the installed DreamService and opens its settings. Its Install screensavers catalog can install a published APK after the host catalog is updated with the verified release. These commands require a Toolkit release containing the Slot Vision entry.

## Quick start

Open Slot Vision from the TV app launcher, select **Preview screensaver**, and use Back to return. Choose the machine, materials, lighting, motion, outcomes and render quality with the D-pad. Set Slot Vision as the TV's screensaver through the platform settings or Toolkit.

## Features

| Feature | What you can choose | Guide |
| --- | --- | --- |
| Machines | Classic, Palace or Garden reels in a modeled cabinet or fullscreen | [Configuration](docs/CONFIGURATION.md) |
| Reel motion | Sequential stops, three reel speeds and a working handle | [Configuration](docs/CONFIGURATION.md) |
| Outcomes | Independent reels, occasional wins or frequent wins | [Configuration](docs/CONFIGURATION.md) |
| Pacing | Brief, balanced or cinematic pauses with optional coin effects | [Configuration](docs/CONFIGURATION.md) |
| Materials | Five cabinet finishes, six accent colors and seasonal artwork | [Configuration](docs/CONFIGURATION.md) |
| Camera | Gentle or wide orbit, fixed front or close orbit, with optional background focus | [Configuration](docs/CONFIGURATION.md) |
| Rendering | Adaptive HD, fixed HD or Full HD | [Verification](docs/VERIFICATION.md) |
| Remote controls | Fifteen saved settings with Random choices | [Settings contract](docs/CONFIGURATION.md) |

## Configuration

Open the app to choose the machine, appearance, camera, pacing and quality with your remote. Random resolves when a scene starts. All options are stored locally. [See every setting](docs/CONFIGURATION.md).

## Privacy

The app requests no Android permissions and contains no networking client, runtime content downloads, remote configuration, analytics or telemetry. Models, textures and lighting maps are bundled in the APK. The separate computer installer contacts GitHub to download releases only when the user runs it.

## Testing

```sh
bash test.sh
bash build.sh
```

Host tests enforce 100% line and branch coverage for `ReelOptions`, `ReelRound` and the standalone installer. Android lifecycle, framework settings and OpenGL output require native testing and are not represented by that host coverage figure. CI builds an unsigned review APK; release signing keys stay outside the repository. [Testing boundaries](docs/TESTING.md).

## Documentation

- [Building](docs/BUILDING.md)
- [Installation](docs/INSTALLATION.md)
- [Configuration and host contract](docs/CONFIGURATION.md)
- [Architecture](docs/ARCHITECTURE.md)
- [Testing](docs/TESTING.md)
- [Verification and screenshot provenance](docs/VERIFICATION.md)
- [Releasing](docs/RELEASING.md)
- [Screenshot gallery](docs/SCREENSHOTS.md)
- [1.2.1 upgrade fix](docs/releases/v1.2.1.md)
- [1.2.0 release notes](docs/releases/v1.2.0.md)
- [1.1.0 release notes](docs/releases/v1.1.0.md)
- [1.0.0 release notes](docs/releases/v1.0.0.md)
- [Changelog](CHANGELOG.md)

Host developers: [integration contract](docs/INTEGRATION.md).

## Screenshots

Slot Vision 1.2.1 on a Google TV API 34 emulator. Display captures are 1920 by 1080. The visual runtime is unchanged from 1.2.0. [Gallery and capture details](docs/SCREENSHOTS.md).

<table><tr>
<td><img src="art/screenshots/classic-preview-1.2.1-api34-1920.png" alt="Slot Vision 1.2.1 lounge preview"></td>
<td><img src="art/screenshots/classic-motion-1.2.1-api34-1920.png" alt="Later Slot Vision 1.2.1 frame with changed reel positions"></td>
<td><img src="art/screenshots/settings-1.2.1-api34-1920.png" alt="Slot Vision 1.2.1 native settings"></td>
</tr></table>

## License

This project is open-sourced software licensed under the [Apache License 2.0](LICENSE).
