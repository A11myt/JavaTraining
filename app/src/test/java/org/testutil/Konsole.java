package org.testutil;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.nio.charset.StandardCharsets;

/**
 * Hilfsklasse fuer Tests: faengt alles ab, was ein Programm mit System.out ausgibt.
 *
 * <p>Viele Aufgaben geben ihr Ergebnis nur auf der Konsole aus. Damit lassen sich
 * diese Ausgaben trotzdem automatisch pruefen.
 */
public final class Konsole {

  /** Code, der auf die Konsole schreibt und dabei Exceptions werfen darf. */
  @FunctionalInterface
  public interface Aktion {
    void ausfuehren() throws Exception;
  }

  private Konsole() {}

  /** Fuehrt die Aktion aus und liefert die Ausgabe mit "\n" als Zeilenende. */
  public static String ausgabeVon(Aktion aktion) throws Exception {
    PrintStream original = System.out;
    ByteArrayOutputStream puffer = new ByteArrayOutputStream();
    System.setOut(new PrintStream(puffer, true, StandardCharsets.UTF_8));
    try {
      aktion.ausfuehren();
    } finally {
      System.setOut(original);
    }
    return puffer.toString(StandardCharsets.UTF_8).replace("\r\n", "\n");
  }
}
