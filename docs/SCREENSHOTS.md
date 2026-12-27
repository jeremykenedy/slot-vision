# Screenshots

## Slot Vision 1.2.1

Native Google TV API 34 captures from the signed code 16 build after an in-place update over code 3. Settings and Preview opened, and the warmed frames show changed reel positions. The display is 1920 by 1080. Runtime code, scene assets and the bundled thumbnail remain unchanged from 1.2.0.

<table><tr>
<td><img src="../art/screenshots/classic-preview-1.2.1-api34-1920.png" alt="Version 1.2.1 lounge preview"></td>
<td><img src="../art/screenshots/classic-motion-1.2.1-api34-1920.png" alt="Later version 1.2.1 reel positions"></td>
<td><img src="../art/screenshots/settings-1.2.1-api34-1920.png" alt="Version 1.2.1 native settings"></td>
</tr></table>

[Capture provenance](../art/screenshots/capture-provenance.json) records the tested APK and frame hashes. These emulator checks do not measure physical TV frame pacing or test every option combination.

## Slot Vision 1.2.0

The following captures document the preceding release. [Original provenance](../art/screenshots/capture-provenance-1.2.0.json).

Native captures from the signed Slot Vision 1.2.0 code 3 build on Google TV API 34. The display is 1920 by 1080. The default render surface is 1280 by 720 with adaptive internal scaling. Capture dimensions do not measure physical TV resolution or frame pacing.

<table>
<tr><td><img src="../art/screenshots/classic-preview-1.2.0-api34-1920.png" alt="Classic cabinet with the furnished lounge and soft background focus"></td><td><img src="../art/screenshots/classic-motion-1.2.0-api34-1920.png" alt="Later lounge frame with different reel positions"></td><td><img src="../art/screenshots/platinum-casino-1.2.0-api34-1920.png" alt="Platinum finish, sapphire accents and a close casino view with sharp focus"></td></tr>
<tr><td><img src="../art/screenshots/settings-1.2.0-api34-1920.png" alt="Native Slot Vision settings"></td></tr>
</table>

The alternate preview used bright lighting, close orbit, the casino background, occasional wins, platinum trim, sapphire accents and sharp focus. The provider read back those choices, and the previous settings were restored after the check. The two default lounge captures show changed reel positions. They do not establish sustained frame pacing or coverage of every setting combination.

[Verification](VERIFICATION.md) records the boundaries. [Original capture provenance](../art/screenshots/capture-provenance-1.2.0.json) identifies the tested APK and image hashes. The release rebuild changes the bundled preview only. Its DEX and cabinet assets are compared against the native tested build.

## Earlier 1.1.0 views

The following captures document version 1.1.0 code 2. They show the earlier machine configurations and are retained as historical views. They do not establish current 1.2.0 option behavior. [Original provenance](../art/screenshots/capture-provenance-1.1.0.json).

<table>
<tr><td><img src="../art/screenshots/casino-classic-androidtv.png" alt="Historical 1.1.0 Classic casino cabinet"></td><td><img src="../art/screenshots/casino-palace-androidtv.png" alt="Historical 1.1.0 Palace casino cabinet"></td><td><img src="../art/screenshots/casino-garden-androidtv.png" alt="Historical 1.1.0 Garden casino cabinet"></td></tr>
<tr><td><img src="../art/screenshots/fullscreen-classic-androidtv.png" alt="Historical 1.1.0 fullscreen Classic"></td><td><img src="../art/screenshots/fullscreen-palace-androidtv.png" alt="Historical 1.1.0 fullscreen Palace"></td><td><img src="../art/screenshots/fullscreen-garden-androidtv.png" alt="Historical 1.1.0 fullscreen Garden"></td></tr>
</table>
