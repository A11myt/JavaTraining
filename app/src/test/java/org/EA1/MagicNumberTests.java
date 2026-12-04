package org.EA1;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.List;
import org.junit.jupiter.api.Test;

class MagicNumberTests {

  @Test
  void beispieleAusDerAufgabenstellung() {
    assertEquals(List.of(16, 8, 4, 2, 1), MagicNumber.collatzSteps(5));
    assertEquals(15, MagicNumber.collatzSteps(22).size());
    assertEquals(List.of(), MagicNumber.collatzSteps(1));
  }

  @Test
  void rekursiveUndIterativeVarianteStimmenUeberein() {
    for (int n = 1; n <= 1000; n++) {
      assertEquals(MagicNumber.collatzSteps(n).size(), MagicNumber.collatzRekSteps(n), "n=" + n);
    }
  }

  @Test
  void bekannterWertFuer27() {
    assertEquals(111, MagicNumber.collatzRekSteps(27));
  }
}
