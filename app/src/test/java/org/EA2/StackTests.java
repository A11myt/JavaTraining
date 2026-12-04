package org.EA2;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.NoSuchElementException;
import org.junit.jupiter.api.Test;

class StackTests {

  @Test
  void lifoReihenfolge() {
    Stack stack = new Stack();
    assertTrue(stack.isEmpty());
    stack.push("Erster");
    stack.push("Zweiter");
    stack.push("Dritter");
    assertFalse(stack.isEmpty());
    assertEquals("Dritter, Zweiter, Erster", stack.toString());
    assertEquals("Dritter", stack.peek());
    assertEquals("Dritter", stack.pop());
    assertEquals("Zweiter", stack.pop());
    assertEquals("Erster", stack.pop());
    assertTrue(stack.isEmpty());
    assertEquals("", stack.toString());
  }

  @Test
  void leererStapelWirftException() {
    Stack stack = new Stack();
    assertThrows(NoSuchElementException.class, stack::peek);
    assertThrows(NoSuchElementException.class, stack::pop);
  }
}
