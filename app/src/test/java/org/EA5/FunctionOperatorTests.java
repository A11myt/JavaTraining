package org.EA5;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class FunctionOperatorTests {

  private final FunctionOperator op = new FunctionOperator();

  @Test
  void zaehltAufrufeBisZumZielwert() {
    assertEquals(20, op.operate(x -> x - 1, 10, -10));
    assertEquals(111, op.operate(x -> x % 2 == 0 ? x / 2 : x * 3 + 1, 27, 1));
  }

  @Test
  void keinAufrufWennStartGleichZiel() {
    assertEquals(0, op.operate(x -> x + 1, 5, 5));
  }
}
