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
  public void independentOutcomesIncludeLossesAndRareJackpotsWithoutScheduledWins() {
    for (int columns : new int[] {3, 5}) {
      for (int rows : new int[] {3, 5}) {
        for (String mix : new String[] {"natural", "mixed", "celebration"}) {
          int wins = 0;
          int scheduledLosses = 0;
          int jackpots = 0;
          for (int round = 0; round < 12000; round++) {
            ReelRound current = new ReelRound(22, round, columns, rows, mix);
            assertEquals(current.payout, ReelRound.payout(current.stops, rows));
            assertArrayEquals(current.stops, new ReelRound(22, round, columns, rows, mix).stops);
            if (current.payout > 0) wins++;
            else if (round % 12 == 0) scheduledLosses++;
            if (current.jackpot()) {
              jackpots++;
              assertEquals(96, current.celebrationCoinCount());
              assertEquals(4, current.celebrationDuration(), 0);
            } else {
              assertEquals(ReelRound.coinCount(current.payout), current.celebrationCoinCount());
              if (current.payout == 0) assertEquals(0, current.celebrationDuration(), 0);
              else
                assertTrue(
                    current.celebrationDuration() >= 1 && current.celebrationDuration() <= 3);
            }
          }
          assertTrue(wins > 0 && wins < 9000);
          assertTrue(scheduledLosses > 0);
          if (columns == 3) assertTrue(jackpots > 0);
          if (mix.equals("natural")) assertTrue(wins < 800);
          else if (mix.equals("mixed")) assertTrue(wins > 1800 && wins < 3600);
          else assertTrue(wins > 5000 && wins < 7500);
        }
      }
    }
    assertArrayEquals(
        new ReelRound(22, 0, 3, 3).stops, new ReelRound(22, 0, 3, 3, "natural").stops);
    assertEquals(0, ReelRound.coinCount(0));
    assertEquals(0, ReelRound.coinCount(-1));
    assertTrue(ReelRound.coinCount(1) > 0);
    assertTrue(ReelRound.coinCount(8) > ReelRound.coinCount(1));
    assertEquals(64, ReelRound.coinCount(100000));
  }

  @Test
  public void stagedReelsMoveForwardAndLandExactlyOnTheScoredSymbolsAtAllSpeeds() {
    for (int columns : new int[] {3, 5}) {
      for (int rows : new int[] {3, 5}) {
        for (int round = 0; round < 80; round++) {
          ReelRound previous = new ReelRound(22, round - 1, columns, rows);
          ReelRound current = new ReelRound(22, round, columns, rows);
          assertEquals(rows == 5 ? 16 : 8, current.sectors);
          for (int reel = 0; reel < columns; reel++) {
            assertEquals(previous.stops[reel], current.position(previous, -1, reel), 0);
            double last = current.position(previous, 0, reel);
            for (int frame = 0; frame < 180; frame++) {
              double position = current.position(previous, frame / 30.0, reel);
              assertTrue(position >= last);
              last = position;
            }
            assertEquals(current.stops[reel], last % current.sectors, .000001);
            assertEquals(last, current.position(previous, 11, reel), 0);
          }
          for (float speed : new float[] {.65f, 1f, 1.35f})
            assertTrue(
                ReelRound.roundDuration(columns, speed)
                    > ReelRound.settledAt(columns) / speed + current.celebrationDuration());
        }
      }
    }
  }
}
