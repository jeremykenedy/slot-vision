# Configuration

The app launcher opens remote-friendly settings. D-pad Up and Down move between rows, Select opens choices or preview, and Back closes preview or settings. The scene contains no text overlay.

The app-owned provider is `content://com.jeremykenedy.reelatrium.settings`. Query `/schema` for `key`, `title`, `type`, `default`, `choices` and `randomAllowed`; query `/settings` for current `key` and `value`. Update `/settings` with `key` and `value` strings. Unknown routes, keys and values are rejected. The provider deliberately exposes visual preferences to local host apps; no identity or private data is stored there.

| Key | Values | Default |
| --- | --- | --- |
| game | classic, palace, garden, random | classic |
| season | atrium, spring, summer, autumn, winter, random | atrium |
| speed | relaxed, natural, lively, random | natural |
| brightness | dim, cinematic, bright, random | cinematic |
| camera | gentle, wide, fixed, close, random | gentle |
| background | lounge, casino, random | lounge |
| view | cabinet, fullscreen, random | cabinet |
| cadence | brisk, balanced, cinematic, random | brisk |
| outcomes | natural, mixed, celebration, random | natural |
| celebration | subtle, full, off, random | subtle |
| finish | original, champagne, platinum, obsidian, rose, random | original |
| accent | season, teal, sapphire, ruby, amber, violet, random | season |
| quality | adaptive, hd, fullhd, random | adaptive |
| lever | natural, short, off, random | natural |
| focus | soft, cinematic, sharp, random | soft |

Changes apply when the scene next starts. Random resolves independently for each selected setting. Existing choices carry over without writing replacement defaults.

**Pause between rounds** controls the result hold. Brisk waits about 0.65 seconds after a loss, Balanced two seconds and Cinematic four seconds. Winning effects can extend this hold until the shower finishes. A natural speed cabinet spin pulls the handle, rotates the reels and stops them in sequence in about 4.4 seconds for Classic or 4.9 seconds for five reels. A skipped frame can advance the scene by up to half a second, so a brief GPU stall does not make the reel motion crawl.

**Outcome mix** starts with independent random reel stops. There are no scheduled jackpots or guaranteed wins. Occasional wins adds a matching result on about one spin in five, and Frequent wins on about one spin in two. Independently matching stops can win too. These remain decorative outcomes without wagers, money, purchases or a stored balance. Classic pays the center horizontal line. Palace pays three horizontal and two V shaped lines. Garden pays five horizontal lines.

**Winning effects** offers up to 24 coins in Subtle, up to 96 on a jackpot in Full, or no effects with Off. Jackpot showers last up to four seconds. Other wins last one to three seconds. Subtle caps active emission at 1.7 seconds. The effects use instanced three dimensional coin geometry.

**Cabinet finish** changes the reflective trim to original seasonal metal, champagne gold, brushed platinum, obsidian or rose gold. **Accent lighting** follows the seasonal theme or uses teal, sapphire, ruby, amber or violet. The cabinet continues to use its modeled beveled surfaces, material textures and environment reflections. Seasonal artwork and camera settings apply independently.

**Background focus** offers Soft background, Cinematic blur and Everything sharp. The first two use depth of field centered on the machine, with blur limited to the background. Fullscreen reels remain sharp. Blur uses a capped gather quality and reduced resolution. Choose Everything sharp to skip that pass.

The private lounge now opens into rows of cabinets and seating, with walnut frames, woven wall panels, brass reveals and warm ceiling coves. Two room lights illuminate the foreground and nearby furniture. The existing casino floor remains a separate background choice.

**Camera movement** offers gentle or wide orbit, fixed front and close orbit. Fullscreen mode uses reel geometry and a slow whole frame drift. **Handle movement** chooses a full pull, a shorter pull or no handle motion. Reels start at the bottom of an enabled pull.

**Render quality** defaults to Adaptive HD. Its 1280 by 720 surface can reduce internal rendering scale to 70% when the GPU is busy. Fixed HD keeps that surface at full internal scale. Full HD uses a 1920 by 1080 surface and needs more GPU capacity. Target pacing remains 30 frames per second. Resolution choices are options, not a claim that a particular TV achieves that rate.

Integration identity: ID `slot-vision`, package `com.jeremykenedy.reelatrium`, dream `com.jeremykenedy.reelatrium/.ReelAtriumDreamService`, settings `com.jeremykenedy.reelatrium/.SettingsActivity`, minimum API 23. Release assets are `slot-vision.apk` and `slot-vision.apk.sha256` in `jeremykenedy/slot-vision`.
