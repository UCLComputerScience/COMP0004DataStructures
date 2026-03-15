package uk.ac.ucl.datastructures;

/**
 * An extension of the Iterable interface that adds a method to return an
 * iterator, allowing values to be inserted into a list during iteration.
 *
 * Copyright (c) 2026
 * Dept. of Computer Science, University College London
 *
 * @author Graham Roberts
 * @version 1.4
 */

/**
 * This interface extends Iterable&lt;E&gt;, which is defined in the standard
 * Java class libraries.
 *
 * @param <E> the type of elements stored in this collection.
 */
public interface InsertIterable<E> extends Iterable<E>
{
  /**
   * Calling this method gets an iterator that can be used to insert a value
   * at the current position during an iteration. Insertions made before the
   * first call to {@code next()} occur at the head of the list.
   *
   * @return an insert iterator object.
   */
  InsertIterator<E> insertIterator();
}
