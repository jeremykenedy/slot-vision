package com.jeremykenedy.reelatrium;

import java.util.Random;

/** The public settings contract; unknown persisted values resolve to documented defaults. */
public final class ReelOptions {
  public static final String[] KEYS = {
    "game",
    "season",
    "speed",
    "brightness",
    "camera",
    "background",
    "view",
    "cadence",
    "outcomes",
    "celebration",
    "finish",
    "accent",
    "quality",
    "lever",
    "focus"
  };
  public static final String[] TITLES = {
    "Machine game",
    "Season and theme",
    "Reel speed",
    "Lighting",
    "Camera movement",
    "Background",
    "View mode",
    "Pause between rounds",
    "Outcome mix",
    "Winning effects",
    "Cabinet finish",
    "Accent lighting",
    "Render quality",
    "Handle movement",
    "Background focus"
  };
  public static final String[][] VALUES = {
    {"classic", "palace", "garden", "random"},
    {"atrium", "spring", "summer", "autumn", "winter", "random"},
    {"relaxed", "natural", "lively", "random"},
    {"dim", "cinematic", "bright", "random"},
    {"gentle", "wide", "fixed", "close", "random"},
    {"lounge", "casino", "random"},
    {"cabinet", "fullscreen", "random"},
    {"brisk", "balanced", "cinematic", "random"},
    {"natural", "mixed", "celebration", "random"},
    {"subtle", "full", "off", "random"},
    {"original", "champagne", "platinum", "obsidian", "rose", "random"},
    {"season", "teal", "sapphire", "ruby", "amber", "violet", "random"},
    {"adaptive", "hd", "fullhd", "random"},
    {"natural", "short", "off", "random"},
    {"soft", "cinematic", "sharp", "random"}
  };
  public static final String[][] LABELS = {
    {"Classic three reels", "Palace five reels", "Garden twenty-five tiles", "Random"},
    {"Midnight atrium", "Spring blossom", "Summer sun", "Autumn harvest", "Winter frost", "Random"},
    {"Relaxed", "Natural", "Lively", "Random"},
    {"Dim", "Cinematic", "Bright", "Random"},
    {"Slow front orbit", "Slow wide front orbit", "Fixed front", "Close orbit", "Random"},
    {"Private lounge", "Casino floor", "Random"},
    {"Slot machine", "Fullscreen reels", "Random"},
    {"Brisk", "Balanced", "Cinematic", "Random"},
    {"Independent reels", "Occasional wins", "Frequent wins", "Random"},
    {"Subtle coins", "Full coin shower", "Off", "Random"},
    {"Original", "Champagne gold", "Brushed platinum", "Obsidian", "Rose gold", "Random"},
    {"Follow season", "Teal", "Sapphire", "Ruby", "Amber", "Violet", "Random"},
    {"Adaptive HD", "Fixed HD", "Full HD", "Random"},
    {"Full pull", "Short pull", "Off", "Random"},
    {"Soft background", "Cinematic blur", "Everything sharp", "Random"}
  };
  public static final String[] DEFAULTS = {
    "classic",
    "atrium",
    "natural",
    "cinematic",
    "gentle",
    "lounge",
    "cabinet",
    "brisk",
    "natural",
    "subtle",
    "original",
    "season",
    "adaptive",
    "natural",
    "soft"
  };

  private ReelOptions() {}

  public static int settingIndex(String key) {
    for (int i = 0; i < KEYS.length; i++) if (KEYS[i].equals(key)) return i;
    return -1;
  }

  public static boolean valid(String key, String value) {
    int i = settingIndex(key);
    if (i < 0) return false;
    for (String option : VALUES[i]) if (option.equals(value)) return true;
    return false;
  }

  public static String resolve(int setting, String value, Random random) {
    if (!valid(KEYS[setting], value)) value = DEFAULTS[setting];
    if ("random".equals(value)) return VALUES[setting][random.nextInt(VALUES[setting].length - 1)];
    return value;
  }

  public static int columns(String game) {
    return "classic".equals(game) ? 3 : 5;
  }

  public static int rows(String game) {
    return "garden".equals(game) ? 5 : 3;
  }

  public static float speed(String value) {
    if ("relaxed".equals(value)) return 0.65f;
    if ("lively".equals(value)) return 1.35f;
    return 1f;
  }

  public static float light(String value) {
    if ("dim".equals(value)) return 0.65f;
    if ("bright".equals(value)) return 1.2f;
    return 0.9f;
  }
}
