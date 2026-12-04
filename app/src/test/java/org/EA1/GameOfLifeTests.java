package org.EA1;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class GameOfLifeTests {

  private static final boolean[][] SENKRECHT = {
    {false, false, false, false, false},
    {false, false, true, false, false},
    {false, false, true, false, false},
    {false, false, true, false, false},
    {false, false, false, false, false}
  };

  private static final boolean[][] WAAGERECHT = {
    {false, false, false, false, false},
    {false, false, false, false, false},
    {false, true, true, true, false},
    {false, false, false, false, false},
    {false, false, false, false, false}
  };

  @Test
  void blinkerOszilliertMitPeriodeZwei() {
    GameOfLife game = new GameOfLife();
    assertArrayEquals(SENKRECHT, game.feld);
    game.nextGeneration();
    assertArrayEquals(WAAGERECHT, game.feld);
    game.nextGeneration();
    assertArrayEquals(SENKRECHT, game.feld);
  }

  @Test
  void nachbarnWerdenAuchAmRandKorrektGezaehlt() {
    GameOfLife game = new GameOfLife();
    assertEquals(1, game.countNeighbours(1, 2)); // Zelle selbst zaehlt nicht mit
    assertEquals(3, game.countNeighbours(2, 1));
    assertEquals(0, game.countNeighbours(0, 0));
    assertEquals(1, game.countNeighbours(0, 1));
  }
}
