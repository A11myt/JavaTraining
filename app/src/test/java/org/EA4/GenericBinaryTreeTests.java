package org.EA4;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import org.junit.jupiter.api.Test;

class GenericBinaryTreeTests {

  @Test
  void funktioniertMitStrings() {
    BinaryTree<String> tree = new BinaryTree<>("m");
    for (String s : new String[] {"c", "x", "a", "e", "c"}) {
      tree.insert(s);
    }
    assertTrue(tree.contains("e"));
    assertFalse(tree.contains("z"));
    assertFalse(new BinaryTree<String>().contains("a"));

    PrintStream original = System.out;
    ByteArrayOutputStream buffer = new ByteArrayOutputStream();
    System.setOut(new PrintStream(buffer, true));
    try {
      tree.inorder();
    } finally {
      System.setOut(original);
    }
    assertEquals("a c e m x", buffer.toString().trim().replaceAll("\\s+", " "));
  }
}
