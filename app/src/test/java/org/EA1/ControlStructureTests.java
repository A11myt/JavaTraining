package org.EA1;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;
import org.testutil.Konsole;

class ControlStructureTests {

  private static String run(String... args) throws Exception {
    return Konsole.ausgabeVon(() -> ControlStructure.main(args));
  }

  @Test
  void summeDerBetraegeModulo3JePaar() throws Exception {
    // |4| + |5| = 9 -> 0, |-1| + 0 = 1 -> 1, 7 + |-3| = 10 -> 1, 1 + 1 = 2 -> 2
    assertEquals(
        "1. Paar: 0\n2. Paar: 1\n3. Paar: 1\n4. Paar: 2\n",
        run("4", "5", "-1", "0", "7", "-3", "1", "1"));
  }

  @Test
  void textEingabeUeberspringtNurDiesesPaar() throws Exception {
    String ausgabe = run("x", "1", "2", "2");
    assertTrue(ausgabe.startsWith("Ungueltige Text eingabe!"), ausgabe);
    assertTrue(ausgabe.endsWith("2. Paar: 1\n"), ausgabe);
  }

  @Test
  void ungeradeAnzahlWirdGemeldet() throws Exception {
    String ausgabe = run("1", "1", "5");
    assertTrue(ausgabe.startsWith("1. Paar: 2\nUngrade Anzahl an Werten!"), ausgabe);
  }

  @Test
  void integerMinValueLaeuftUeber() throws Exception {
    // Dokumentiert den Fall aus dem Kommentar in ControlStructure:
    // -Integer.MIN_VALUE passt nicht in int und bleibt negativ.
    assertEquals("Das kann nicht sein!\n", run("-2147483648", "0"));
  }
}
