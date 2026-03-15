package uk.ac.ucl.datastructures;

/**
 *  Interface for iterator that allows insertion.
 * Copyright (c) 2026
 * Dept. of Computer Science, University College London
 *
 * @author Graham Roberts
 * @version 1.4
 */

import java.util.Iterator;

/**
 * This interface extends Iterator&lt;E&gt;, which is defined in the standard
 * Java class libraries.
 * @param <E> The type of the value stored in the list being iterated over.
 */
public interface InsertIterator<E> extends Iterator<E>
{
  /**
   * Insert a new value following the current value.
   * If called before the first call to {@code next()}, the value is inserted
   * at the head of the underlying list.
   *
   * @param value value to insert in list.
   * @throws IllegalArgumentException if value is null.
   */
  void insert(final E value);
}
