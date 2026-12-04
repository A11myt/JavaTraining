package org.EA3;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.Test;

class ListWithInternalArrayTests {

  @Test
  void einfuegenAmAnfangInDerMitteUndAmEnde() {
    ListWithInternalArray list = new ListWithInternalArray();
    list.add("b", 0);
    list.add("a", 0);
    list.add("d", 2);
    list.add("c", 2);
    assertEquals(4, list.getSize());
    assertEquals("a", list.getElementAt(0));
    assertEquals("b", list.getElementAt(1));
    assertEquals("c", list.getElementAt(2));
    assertEquals("d", list.getElementAt(3));
  }

  @Test
  void entfernenVerschiebtNachfolgendeElemente() {
    ListWithInternalArray list = new ListWithInternalArray();
    for (int i = 0; i < 4; i++) {
      list.add(i, i);
    }
    assertEquals(1, list.removeElementAt(1));
    assertEquals(3, list.getSize());
    assertEquals(0, list.getElementAt(0));
    assertEquals(2, list.getElementAt(1));
    assertEquals(3, list.getElementAt(2));
    assertEquals(3, list.removeElementAt(2));
    assertEquals(0, list.removeElementAt(0));
    assertEquals(2, list.removeElementAt(0));
    assertEquals(0, list.getSize());
  }

  @Test
  void ungueltigeIndizesWerfenException() {
    ListWithInternalArray list = new ListWithInternalArray();
    assertThrows(ArrayIndexOutOfBoundsException.class, () -> list.add("x", 1));
    assertThrows(ArrayIndexOutOfBoundsException.class, () -> list.add("x", -1));
    assertThrows(ArrayIndexOutOfBoundsException.class, () -> list.getElementAt(0));
    assertThrows(ArrayIndexOutOfBoundsException.class, () -> list.removeElementAt(0));
  }
}
