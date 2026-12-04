package org.EA1;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;
import org.testutil.Konsole;

class CaseDifferTests {

  @Test
  void spinneIstBekannt() throws Exception {
    String ausgabe = Konsole.ausgabeVon(() -> CaseDiffer.main(new String[] {"Spinne"}));
    assertTrue(ausgabe.startsWith("8 Beine\n"), ausgabe);
  }

  @Test
  void unbekanntesTier() throws Exception {
    assertEquals(
        "Tier befindet sich nicht in der DB\n",
        Konsole.ausgabeVon(() -> CaseDiffer.main(new String[] {"Hund"})));
  }
}
