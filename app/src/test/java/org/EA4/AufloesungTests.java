package org.EA4;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;
import org.testutil.Konsole;

/** Prueft die Antworten zu den Aufrufen A1-A7 aus den Kommentaren in {@link Aufloesung}. */
class AufloesungTests {

  @Test
  void ausgabeDerGueltigenAufrufe() throws Exception {
    // A1=M1, A2=M5, A5=M1, A6=M5, A7=M3 (A3, A4, A8 kompilieren nicht)
    assertEquals(
        "M1\nM5\nM1\nM5\nM3\n", Konsole.ausgabeVon(() -> Aufloesung.main(new String[0])));
  }
}
