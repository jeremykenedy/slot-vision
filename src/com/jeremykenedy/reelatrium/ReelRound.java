package com.jeremykenedy.reelatrium;

import java.util.Random;

/** Independent decorative reels, without wagers or stored currency. */
public final class ReelRound {
  private static final int[] VALUES = {8, 12, 15, 25, 40, 100, 20, 60};
  public final int[] stops;
  public final int payout;
  public final int sectors;

  public ReelRound(long seed, long round, int columns, int rows) {
    this(seed, round, columns, rows, "natural");
  }

  public ReelRound(long seed, long round, int columns, int rows, String outcomes) {
    sectors = rows == 5 ? 16 : 8;
    Random random = new Random(seed + round * 7919L);
    stops = new int[columns];
    for (int i = 0; i < columns; i++) stops[i] = random.nextInt(sectors);
    int chance = "celebration".equals(outcomes) ? 2 : "mixed".equals(outcomes) ? 5 : 0;
    if (chance > 0 && random.nextInt(chance) == 0) {
      int symbol = random.nextInt(8);
      int offset = random.nextInt(rows) - rows / 2;
      int matched = 3 + random.nextInt(columns - 2);
      for (int i = 0; i < matched; i++) stops[i] = wrap(symbol - offset, 8);
    }
    payout = payout(stops, rows);
  }

  public static int payout(int[] stops, int rows) {
    int total = 0;
    int first = stops.length == 3 ? 0 : -rows / 2;
    int last = stops.length == 3 ? 0 : rows / 2;
    for (int row = first; row <= last; row++) {
      int[] offsets = new int[stops.length];
      java.util.Arrays.fill(offsets, row);
      total += linePayout(stops, offsets);
    }
    if (stops.length == 5 && rows == 3) {
      total += linePayout(stops, new int[] {-1, 0, 1, 0, -1});
      total += linePayout(stops, new int[] {1, 0, -1, 0, 1});
    }
    return total;
  }

  private static int linePayout(int[] stops, int[] offsets) {
    int symbol = wrap(stops[0] + offsets[0], 8);
    int matched = 1;
    while (matched < stops.length && wrap(stops[matched] + offsets[matched], 8) == symbol)
      matched++;
    return matched < 3 ? 0 : VALUES[symbol] * (matched == 5 ? 8 : matched == 4 ? 3 : 1);
  }

  public boolean jackpot() {
    for (int stop : stops) if (wrap(stop, 8) != 5) return false;
    return true;
  }

  public static int coinCount(int payout) {
    return payout <= 0 ? 0 : Math.min(64, 4 + (int) Math.ceil(Math.sqrt(payout) * 3));
  }

  public int celebrationCoinCount() {
    return jackpot() ? 96 : coinCount(payout);
  }

  public double celebrationDuration() {
    return payout <= 0 ? 0 : jackpot() ? 4 : Math.min(3, 1 + Math.sqrt(payout) * .05);
  }

  // The reels engage at the bottom of the stroke, as the spring starts to return.
  static final double ENGAGE = 1.25;

  static double leverAngle(double elapsed) {
    double t = elapsed - ENGAGE;
    if (t <= 0) {
      double pull = Math.max(0, 1 + t / .85);
      return 96 * pull * pull * (3 - 2 * pull);
    }
    if (t >= .9) return 0;
    return 96 * Math.exp(-7 * t) * (Math.cos(9 * t) + 7.0 / 9 * Math.sin(9 * t));
  }

  public static double roundDuration(int columns, float speed) {
    return settledAt(columns) / speed + 4.2;
  }

  private static int wrap(int value, int sectors) {
    return (value % sectors + sectors) % sectors;
  }

  public static double settledAt(int columns) {
    return 2.7 + (columns - 1) * .24;
  }

  public double position(ReelRound previous, double phase, int reel) {
    double start = reel * .06;
    double progress = Math.max(0, Math.min((phase - start) / (2.7 + reel * .18), 1));
    double eased =
        progress < .15 ? progress * progress / .15 : 1 - Math.pow((1 - progress) / .85, 2) * .85;
    int travel = sectors * 3 + wrap(stops[reel] - previous.stops[reel], sectors);
    return previous.stops[reel] + travel * eased;
  }
}
