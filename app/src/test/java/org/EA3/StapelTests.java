package org.EA3;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class StapelTests {

  @Test
  void lifoReihenfolge() {
    Stapel stapel = new Stapel();
    assertTrue(stapel.isEmpty());
    stapel.push(1);
    stapel.push(2);
    stapel.push(3);
    assertFalse(stapel.isEmpty());
    assertEquals(3, stapel.peek());
    assertEquals(3, stapel.pop());
    assertEquals(2, stapel.pop());
    assertEquals(1, stapel.pop());
    assertTrue(stapel.isEmpty());
  }
}
