package org.EA1;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;
import org.testutil.Konsole;

class ExceptionHandlingTests {

  // Ablauf: b[0]=3 und b[3]=9 sind durch 3 teilbar -> zahl 13 -> 11.
  // i <= b.length greift auf b[4] zu -> ArrayIndexOutOfBoundsException,
  // landet im zweiten catch (Exception): zahl != 14 -> +2 = 13, "Ausnahmen".
  // finally: 4 / 7 == 0 (Ganzzahldivision), "sind".
  // switch(13): "gar", kein break -> faellt durch zu case 8: "nicht", throw.
  // aeusseres catch: 7 % 6 % 2 == 1, 13 % 6 / 1 == 1 -> "so"; finally "schlimm!".
  // "glücklich" wird wegen return im catch nie erreicht.
  @Test
  void ausgabeErgibtDenSatz() throws Exception {
    String ausgabe = Konsole.ausgabeVon(() -> ExceptionHandling.main(new String[0]));
    assertEquals("Ausnahmen\nsind\ngar\nnicht\nso\nschlimm!\n", ausgabe);
  }
}
