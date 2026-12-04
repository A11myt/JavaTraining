package org.EA3;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;
import org.testutil.Konsole;

/** Prueft die Antworten A-E aus den Kommentaren in {@link Test} (F kompiliert absichtlich nicht). */
class UeberladungTests {

  private final org.EA3.Test outer = new org.EA3.Test();
  private final org.EA3.Test.Super s1 = outer.new Super();
  private final org.EA3.Test.Super s2 = outer.new Sub();
  private final org.EA3.Test.Fisch f = outer.new Forelle();
  private final org.EA3.Test.Forelle fo = outer.new Forelle();
  private final org.EA3.Test.Vogel v = outer.new Vogel();
  private final org.EA3.Test.Huhn h = outer.new Huhn();

  @org.junit.jupiter.api.Test
  void antwortenAbisE() throws Exception {
    assertEquals("1\n", Konsole.ausgabeVon(() -> s1.m(v, f)), "Aufruf A");
    assertEquals("6\n", Konsole.ausgabeVon(() -> s2.m(v, f)), "Aufruf B");
    assertEquals("3\n", Konsole.ausgabeVon(() -> s1.m(v, h)), "Aufruf C");
    assertEquals("3\n", Konsole.ausgabeVon(() -> s2.m(v, h)), "Aufruf D");
    assertEquals("2\n", Konsole.ausgabeVon(() -> s1.m(h, fo)), "Aufruf E");
  }
}
