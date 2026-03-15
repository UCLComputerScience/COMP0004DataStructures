/*
 * Test class for uk.ac.ucl.datastructures.BinaryTree class
 * Copyright (c) 2026
 * Dept. of Computer Science, University College London
 *
 * @author Graham Roberts
 * @version 1.4
 */
package uk.ac.ucl;

import uk.ac.ucl.datastructures.BinaryTree;
import uk.ac.ucl.datastructures.Tree;

import java.util.Iterator;
import java.util.NoSuchElementException;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class BinaryTreeTest
{
  private Tree<Integer> empty;
  private Tree<Integer> one;
  private Tree<Integer> several;

  @BeforeEach
  public void setUp()
  {
    empty = new BinaryTree<>();
    one = new BinaryTree<>();
    one.add(0);
    several = new BinaryTree<>();
    several.add(5);
    several.add(2);
    several.add(1);
    several.add(9);
    several.add(8);
    several.add(10);
  }

  @Test
  public void empty_should_be_empty()
  {
    assertTreeEmpty(empty);
  }

  @Test
  public void one_should_contain_one_value()
  {
    assertTrue(one.contains(0));}

  @Test
  public void one_iteration_should_get_one_value()
  {
    assertIterationValid(one, new int[]{0});
  }

  @Test
  public void several_should_contain_six_items()
  {
    assertContains(several, new int[]{1, 2, 5, 8, 9, 10});
  }

  @Test
  public void several_iteration_should_get_six_values()
  {
    assertIterationValid(several, new int[]{1, 2, 5, 8, 9, 10});
  }

  @Test
  public void several_should_not_contain_given_values()
  {
    assertDoesNotContain(several, new int[]{-1, 0, 3, 4, 6, 7, 11});
  }

  @Test
  public void remove_from_empty_should_remain_empty()
  {
    empty.remove(0);
    assertTreeEmpty(empty);
  }

  @Test
  public void remove_from_one_should_leave_empty()
  {
    one.remove(0);
    assertFalse(one.contains(0));
    assertTreeEmpty(one);
  }

  @Test
  public void remove_by_leaf_should_leave_empty()
  {
    assertRemoveAll(several, new int[]{5, 2, 1, 8, 10, 9, 5});
  }

  @Test
  public void remove_by_root_should_leave_empty()
  {
    assertRemoveAll(several, new int[]{5, 8, 9, 10, 2, 1});
  }

  @Test
  public void remove_null_from_empty_should_leave_empty()
  {
    empty.remove(null);
    assertTreeEmpty(empty);
  }

  @Test
  public void remove_null_from_one_should_leave_one_item()
  {
    one.remove(null);
    assertTrue(one.contains(0));
    assertIterationValid(one, new int[]{0});
  }

  @Test
  public void add_null_should_leave_tree_unchanged()
  {
    one.add(null);
    assertTrue(one.contains(0));
    assertIterationValid(one, new int[]{0});
  }

  @Test
  public void contains_null_should_return_false()
  {
    assertFalse(one.contains(null));
    assertFalse(empty.contains(null));
  }

  @Test
  public void adding_and_removing_duplicates_should_work()
  {
    empty.add(1);
    empty.add(1);
    empty.add(1);
    assertIterationValid(empty, new int[]{1, 1, 1});
    assertTrue(empty.contains(1));
    empty.remove(1);
    assertTrue(empty.contains(1));
    assertIterationValid(empty, new int[]{1, 1});
    empty.remove(1);
    assertTrue(empty.contains(1));
    assertIterationValid(empty, new int[]{1});
    empty.remove(1);
    assertFalse(empty.contains(1));
    assertTreeEmpty(empty);
  }

  @Test
  public void invalid_remove_should_leave_contents_unchanged()
  {
    several.remove(-10);
    assertContains(several, new int[]{1, 2, 5, 8, 9, 10});
    assertIterationValid(several, new int[]{1, 2, 5, 8, 9, 10});
  }

  @Test
  public void iterator_should_throw_NoSuchElementException_when_no_next()
  {
    assertThrows(NoSuchElementException.class, () -> {
      empty.iterator().next();
    });
  }

  private void assertTreeEmpty(Tree<Integer> tree)
  {
    Iterator<Integer> iterator = tree.iterator();
    assertFalse(iterator.hasNext());
  }

  private void assertRemoveAll(Tree<Integer> tree, int[] elements)
  {
    for (int element : elements)
    {
      tree.remove(element);
      assertFalse(tree.contains(element));
    }
    assertTreeEmpty(tree);
  }

  private void assertContains(Tree<Integer> tree, int[] elements)
  {
    for (int element : elements)
    {
      assertTrue(tree.contains(element));
    }
  }

  private void assertDoesNotContain(Tree<Integer> tree, int[] elements)
  {
    for (int element : elements)
    {
      assertFalse(tree.contains(element));
    }
  }

  private void assertIterationValid(Tree<Integer> tree, int[] elements)
  {
    Iterator<Integer> iterator = tree.iterator();
    for (int element : elements)
    {
      assertEquals(element, iterator.next());
    }
    assertFalse(iterator.hasNext());
  }
}
