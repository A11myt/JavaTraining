package org.EA5;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class EggTimerModelTests {

  @Test
  void anteilWaechstMitJederSekunde() {
    EggTimerModel model = new EggTimerModel(4);
    assertEquals(0.0, model.getElapsedPart());
    model.increaseElapsedTime();
    assertEquals(0.25, model.getElapsedPart());
    model.increaseElapsedTime();
    model.increaseElapsedTime();
    model.increaseElapsedTime();
    assertEquals(1.0, model.getElapsedPart());
  }
}
