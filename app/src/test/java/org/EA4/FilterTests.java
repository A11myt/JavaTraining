package org.EA4;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.io.IOException;
import java.io.InputStreamReader;
import java.io.ByteArrayInputStream;
import java.nio.charset.StandardCharsets;
import org.junit.jupiter.api.Test;

class FilterTests {

  private static String readAll(CharEingabeStrom strom) throws IOException {
    StringBuilder sb = new StringBuilder();
    int c;
    while ((c = strom.read()) != -1) {
      sb.append((char) c);
    }
    return sb.toString();
  }

  @Test
  void stringLeserLiefertAlleZeichenUndDannMinusEins() throws IOException {
    StringLeser leser = new StringLeser("ab");
    assertEquals('a', leser.read());
    assertEquals('b', leser.read());
    assertEquals(-1, leser.read());
    assertEquals(-1, leser.read());
  }

  @Test
  void umlautSzFilterErsetztUmlauteUndSz() throws IOException {
    assertEquals(
        "Aepfel, Oel, Uebel, aeoeue, Strasse",
        readAll(new UmlautSzFilter(new StringLeser("Äpfel, Öl, Übel, äöü, Straße"))));
  }

  @Test
  void grossBuchstabenFilterAendertNurKleinbuchstabenAZ() throws IOException {
    assertEquals("HALLO WELT 123!", readAll(new GrossBuchstabenFilter(new StringLeser("Hallo Welt 123!"))));
  }

  @Test
  void rot13VerschiebtGrossbuchstabenUndIstSelbstinvers() throws IOException {
    assertEquals("NOPZAB, 1!", readAll(new Rot13Filter(new StringLeser("ABCMNO, 1!"))));
    String text = "DIE ZAUBERFLOETE";
    assertEquals(text, readAll(new Rot13Filter(new Rot13Filter(new StringLeser(text)))));
  }

  @Test
  void komplettePipelineWieInRot13FileTest() throws IOException {
    InputStreamReader isr =
        new InputStreamReader(
            new ByteArrayInputStream("Grüße".getBytes(StandardCharsets.UTF_8)),
            StandardCharsets.UTF_8);
    CharEingabeStrom cs = new UmlautSzFilter(new Adapter(isr));
    cs = new GrossBuchstabenFilter(cs);
    cs = new Rot13Filter(cs);
    // "Gruesse" -> "GRUESSE" -> ROT13
    assertEquals("TEHRFFR", readAll(cs));
  }
}
