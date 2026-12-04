package org.EA3;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PlanetTests {

  @Test
  void innererPlanetIstNaeherAnDerSonne() {
    assertTrue(Planet.MERCURY.isCloserToSunThan(Planet.NEPTUNE));
    assertTrue(Planet.EARTH.isCloserToSunThan(Planet.MARS));
    assertFalse(Planet.MARS.isCloserToSunThan(Planet.EARTH));
    assertFalse(Planet.EARTH.isCloserToSunThan(Planet.EARTH));
  }

  @Test
  void anzahlDerMonde() {
    assertEquals(0, Planet.MERCURY.getNumberOfMoons());
    assertEquals(1, Planet.EARTH.getNumberOfMoons());
    assertEquals(2, Planet.MARS.getNumberOfMoons());
  }
}
