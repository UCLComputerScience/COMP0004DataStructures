package uk.ac.ucl.datastructures;

/**
 * List data structure interface.
 * Copyright (c) 2026
 * Dept. of Computer Science, University College London
 *
 * @author Graham Roberts
 * @version 1.4
 */

/**
 * This interface defines the operations supported on lists.
 * The operations are chosen to mirror Lisp-style head/tail list processing.
 * Implementations of the interface may be mutable (the list contents can change
 * after creation). Because of this, they do not need to share nodes with
 * derived lists such as the tail of a list, unlike immutable lists.
 * The value null cannot be stored in lists.
 * @param <T> The type of the value stored in the list.
 */
public interface SimpleList<T> extends InsertIterable<T>
{
  /**
   * Insert a new value at the head of the list.
   * Expected complexity: O(1).
   *
   * @param value reference of object to insert.
   * @throws IllegalArgumentException if value is null.
   */
  void insertAtHead(final T value);

  /**
   * Return the reference to the object at the head of the list.
   * The list is unchanged.
   * Expected complexity: O(1).
   *
   * @return reference to object at head of list or null if the
   * list is empty. Since null values are not permitted in the list,
   * a null return value always means the list is empty.
   */
  T getHeadOfList();

  /**
   * Return the tail of the list.
   * The tail means "everything except the first item", in the same order.
   *
   * The returned list must be a separate list object. In mutable list
   * implementations, this usually means creating new internal list nodes, so
   * the cost is typically O(n), where n is the length of the original list.
   *
   * This is a shallow copy: the item references are reused, but the list
   * structure (nodes/links) is new.
   *
   * @return a new list that is a shallow copy of the current list minus
   * the first element, or an empty list if there is no tail.
   */
  SimpleList<T> getTailOfList();

  /**
   * Test to see if the list is empty.
   *
   * @return true if the list is empty, false otherwise.
   */
  boolean isEmpty();
}
