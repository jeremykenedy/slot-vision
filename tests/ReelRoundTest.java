package com.jeremykenedy.reelatrium;

import static org.junit.Assert.*;

import org.junit.Test;

public final class ReelRoundTest {
  @Test
  public void handlePullsToEngagementThenSpringsBackToRest() {
    assertEquals(0, ReelRound.leverAngle(0), 0);
    double last = 0;
    for (int frame = 1; frame <= 30; frame++) {
      double angle = ReelRound.leverAngle(ReelRound.ENGAGE * frame / 30);
      assertTrue(angle >= last);
      last = angle;
    }
    assertEquals(96, last, .001);
    assertTrue(ReelRound.leverAngle(ReelRound.ENGAGE + .15) < last);
    assertTrue(ReelRound.leverAngle(ReelRound.ENGAGE + .35) < 0);
    assertEquals(0, ReelRound.leverAngle(ReelRound.ENGAGE + 1), 0);
  }

  @Test
  public void paysOnlyMatchingRowsFromTheFirstReelAndScalesLongerWins() {
    assertEquals(0, ReelRound.payout(new int[] {0, 1, 2}, 3));
    assertEquals(0, ReelRound.payout(new int[] {1, 0, 0, 0, 0}, 3));
    assertEquals(64, ReelRound.payout(new int[] {1, 0, 7, 0, 1}, 3));
    assertEquals(64, ReelRound.payout(new int[] {-1, 0, 1, 0, -1}, 3));
    assertEquals(115, ReelRound.payout(new int[] {0, 0, 0, 1, 2}, 5));
    int three = ReelRound.payout(new int[] {0, 0, 0}, 3);
    assertEquals(8, three);
    assertEquals(80 * 3, ReelRound.payout(new int[] {0, 0, 0, 0}, 3));
    assertEquals(80 * 8, ReelRound.payout(new int[] {0, 0, 0, 0, 0}, 3));
    assertEquals(three, ReelRound.payout(new int[] {8, 0, 8}, 3));
    assertEquals(60, ReelRound.payout(new int[] {-1, 7, 15}, 3));
    assertTrue(ReelRound.payout(new int[] {0, 0, 0, 0, 0}, 5) > three * 8);
  }

  @Test
  public void everyWinHasCoinsAndLargerPayoutsHaveLargerBoundedBursts() {
    ReelRound jackpot = new ReelRound(1, 0, 3, 3);
    assertTrue(jackpot.jackpot());
    assertEquals(192, jackpot.celebrationCoinCount());
    assertTrue(new ReelRound(1, 0, 3, 3).payout > 0);
    assertEquals(100, ReelRound.payout(jackpot.stops, 3));
    assertEquals(0, ReelRound.coinCount(0));
    assertEquals(0, ReelRound.coinCount(-1));
    assertTrue(ReelRound.coinCount(1) > 0);
    assertTrue(ReelRound.coinCount(8) > ReelRound.coinCount(1));
    assertEquals(64, ReelRound.coinCount(100000));
  }

  @Test
  public void jackpotShowersLastTenSecondsAndFinishBeforeTheNextSpinAtEverySpeed() {
    for (int columns : new int[] {3, 5}) {
      ReelRound jackpot = new ReelRound(1, 0, columns, 3);
      assertEquals(10, jackpot.celebrationDuration(), 0);
      for (float speed : new float[] {.65f, 1f, 1.35f})
        assertTrue(
            ReelRound.roundDuration(columns, speed)
                > ReelRound.settledAt(columns) / speed + jackpot.celebrationDuration());
    }
    boolean smallWin = false;
    boolean largeWin = false;
    boolean loss = false;
    for (int round = 1; round < 100; round++) {
      ReelRound current = new ReelRound(8, round, 5, 5);
      if (current.payout == 0) {
        assertEquals(0, current.celebrationDuration(), 0);
        loss = true;
      } else if (!current.jackpot()) {
        assertEquals(ReelRound.coinCount(current.payout), current.celebrationCoinCount());
        assertTrue(current.celebrationDuration() >= 1.5);
        assertTrue(current.celebrationDuration() <= 6);
        smallWin |= current.celebrationDuration() < 6;
        largeWin |= current.celebrationDuration() == 6;
      }
    }
    assertTrue(smallWin && largeWin && loss);
  }

  @Test
  public void spinsSettleExactlyOnTheSymbolsUsedToCalculateThePayout() {
    for (int columns : new int[] {3, 5})
      for (int rows : new int[] {3, 5}) {
        int wins = 0;
        for (int round = 0; round < 80; round++) {
          ReelRound previous = new ReelRound(22, round - 1, columns, rows);
          ReelRound current = new ReelRound(22, round, columns, rows);
          assertEquals(rows == 5 ? 16 : 8, current.sectors);
          assertEquals(ReelRound.payout(current.stops, rows), current.payout);
          boolean allSeven = true;
          for (int stop : current.stops) allSeven &= stop % 8 == 5;
          assertEquals(allSeven, current.jackpot());
          if (current.payout > 0) wins++;
          for (int reel = 0; reel < columns; reel++) {
            assertEquals(previous.stops[reel], current.position(previous, 0, reel), 0);
            assertEquals(
                current.stops[reel],
                current.position(previous, ReelRound.settledAt(columns), reel) % current.sectors,
                .000001);
            assertEquals(
                current.position(previous, 7, reel), current.position(previous, 11, reel), 0);
            assertTrue(current.position(previous, 1, reel) > current.position(previous, .5, reel));
          }
        }
        assertTrue(wins > 10);
      }
  }
}
