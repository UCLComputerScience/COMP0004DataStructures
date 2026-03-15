/**
 * General interface for trees.
 * Copyright (c) 2026
 * Dept. of Computer Science, University College London
 *
 * @author Graham Roberts
 * @version 1.4
 */
package uk.ac.ucl.datastructures;

import java.util.*;

public interface Tree<T>
{
  /**s
   * Store an object in the tree. The object must conform to type Comparable
   * in order to be inserted in the correct location. Multiple objects representing the
   * same value can be added.
   * If value is null, the call is ignored and the tree is unchanged.
   *
   * @param value reference to Comparable object to add.
   */
  void add(final T value);

  /**
   * Determine whether the tree contains an object with the same value as the
   * argument.
   * If value is null, false is returned.
   *
   * @param value reference to Comparable object whose value will be searched for.
   * @return true if the value is found.
   */
  boolean contains(final T value);

  /**
   * Remove an object with a matching value from the tree. If multiple
   * matches are possible, only the first matching object is removed.
   * If value is null, the call is ignored and the tree is unchanged.
   *
   * @param value Remove an object with a matching value from the tree.
   */
  void remove(final T value);

  /**
   * Return a new in-order tree iterator object.
   *
   * @return new in-order iterator object.
   */
  Iterator<T> iterator();
}
