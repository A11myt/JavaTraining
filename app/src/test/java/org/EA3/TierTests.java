package org.EA3;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;
import org.testutil.Konsole;

class TierTests {

  @Test
  void jedeArtLiefertUndDrucktIhreEigenschaften() throws Exception {
    Tier[] tiere = {new Pinguin(), new Loewe(), new Schmetterling()};
    String[] beine = {"2 Beine", "4 Beine", "6 Beine"};
    for (int i = 0; i < tiere.length; i++) {
      Tier tier = tiere[i];
      String[] rueckgabe = new String[1];
      String ausgabe = Konsole.ausgabeVon(() -> rueckgabe[0] = tier.druckeEigenschaften());
      assertEquals(rueckgabe[0] + "\n", ausgabe);
      assertEquals(beine[i], rueckgabe[0].lines().findFirst().orElseThrow());
    }
  }

  @Test
  void nurDerLoeweIstGefaehrlich() {
    assertEquals(true, new Loewe().druckeEigenschaften().endsWith("ja"));
    assertEquals(true, new Pinguin().druckeEigenschaften().endsWith("nein"));
  }
}
