package org.EA2;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import org.junit.jupiter.api.Test;

class BinaryTreeTests {

  @Test
  void leererBaumEnthaeltNichts() {
    assertFalse(new BinaryTree().contains(42));
  }

  @Test
  void containsFindetEingefuegteWerte() {
    BinaryTree tree = new BinaryTree(50);
    for (int v : new int[] {30, 70, 20, 40, 60, 80, 30}) {
      tree.insert(v);
    }
    for (int v : new int[] {20, 30, 40, 50, 60, 70, 80}) {
      assertTrue(tree.contains(v), "sollte " + v + " enthalten");
    }
    for (int v : new int[] {0, 25, 55, 99}) {
      assertFalse(tree.contains(v), "sollte " + v + " nicht enthalten");
    }
  }

  @Test
  void inorderGibtSortiertOhneDuplikateAus() {
    BinaryTree tree = new BinaryTree();
    for (int v : new int[] {5, 3, 8, 1, 4, 8, 9}) {
      tree.insert(v);
    }
    assertEquals("1 3 4 5 8 9", captureOut(tree::inorder));
  }

  static String captureOut(Runnable action) {
    PrintStream original = System.out;
    ByteArrayOutputStream buffer = new ByteArrayOutputStream();
    System.setOut(new PrintStream(buffer, true));
    try {
      action.run();
    } finally {
      System.setOut(original);
    }
    return buffer.toString().trim().replaceAll("\\s+", " ");
  }
}
