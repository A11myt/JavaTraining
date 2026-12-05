package org.EA2;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertInstanceOf;

import org.junit.jupiter.api.Test;
import org.testutil.Konsole;

class HagenGamesTests {

  @Test
  void gekauftesSpielIstObjectWarsInVersion1() throws Exception {
    Playable game = new HagenGames().buyGame();
    assertInstanceOf(ObjectWars.class, game);
    assertEquals("Running ObjectWars, Version1.0\n", Konsole.ausgabeVon(game::playGame));
  }

  @Test
  void updateErhoehtDieVersion() throws Exception {
    HagenGames hg = new HagenGames();
    Playable game = hg.buyGame();
    hg.updateGame(game);
    assertEquals("Running ObjectWars, Version1.1\n", Konsole.ausgabeVon(game::playGame));
  }
}
