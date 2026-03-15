package uk.ac.ucl.datastructures;

/**
 * An example generic Linked List class to demonstrate the
 * principles of implementing a linked list like data structure.
 * This should not be taken as a production quality class - use
 * the standard java.util.LinkedList class.
 * The class deliberately implements a different kind of linked list
 * from the java.util.LinkedList class.
 * This implementation does not allow null to be stored in a list.
 * Copyright (c) 2026
 * Dept. of Computer Science, University College London
 *
 * @author Graham Roberts
 * @version 1.4
 */

import java.util.Iterator;
import java.util.NoSuchElementException;

public class LinkedList<T> implements SimpleList<T>
{
  /**
   * A list is a chain of ListElement objects. The variable head references
   * the first object in the chain or is null if the list is empty.
   */
  private ListElement<T> head;

  /**
   *  Private helper class used to implement the list chain. Instances of
   *  this class are never made available to client code of the list.
   *  Note that this a generic static class that declares a type variable named E
   *  as the LinkedList type variable T is not in scope in a nested static class.
   *  Also, this is a static class, so cannot access the enclosing LinkedList
   *  class scope to access instance variables or methods.
   */
  private static class ListElement<E>
  {
    /**
     *  Reference to next node in a chain.
     */
    private ListElement<E> next;

    /**
     *  Reference to data object.
     */
    private E value;

    /**
     *  Constructor for ListElement.
     *
     *  @param  next  reference to next node in chain or null.
     *  @param  value reference to data object.
     */
    public ListElement(final ListElement<E> next, final E value)
    {
      this.next = next;
      this.value = value;
    }

    /**
     *  Recursive helper method to copy the chain of ListElements starting with
     *  and including the element the method is called for. Objects referenced
     *  by ListElements are not copied.
     *
     *  @return reference to copied chain of elements.
     */
    public ListElement<E> copy()
    {
      return new ListElement<>(next == null ? null : next.copy(), value);
    }

    /**
     * Getter for next.
     *
     * @return reference to next list element.
     */
    public ListElement<E> next()
    {
      return next;
    }

    /**
     * Getter for value.
     *
     * @return reference to element value.
     */
    public E value()
    {
      return value;
    }
  }

  /**
   *  Constructor for LinkedList. By default a list is empty, marked by head
   *  being null.
   */
  public LinkedList()
  {
    head = null;
  }

  /**
   *  Private helper constructor for LinkedList to quickly construct
   *  a new list given a chain of elements.
   *
   *  @param e reference to the element chain forming the list to be held by
   *  the new list object. The chain is not copied.
   */
  private LinkedList(final ListElement<T> e)
  {
    head = e;
  }

  /**
   *  Insert a new value at the head of the list.
   *  Null values are not permitted.
   *  Complexity: O(1).
   *
   *  @param  val  data object reference to insert.
   *  @throws IllegalArgumentException if val is null.
   */
  @Override
  public void insertAtHead(final T val)
  {
    if (val == null)
    {
      throw new IllegalArgumentException("List does not allow null values");
    }
    head = new ListElement<>(head, val);
  }

  /**
   *  Return the value (object reference) at the head of the list.
   *  The list is unchanged.
   *  Complexity: O(1).
   *
   *  @return reference to object at head of list or null if the
   *  list is empty. Since null values are not permitted, a null return
   *  value always means the list is empty.
   */
  @Override
  public T getHeadOfList()
  {
    return (head == null) ? null : head.value();
  }

  /**
   *  Return the tail of the list (i.e., the list that is the copy of the
   *  current list minus the head element). The list elements are copied
   *  but not the objects held in the list (shallow copy). This operation is
   *  O(n) because it copies the tail element chain. In immutable Lisp-style
   *  lists the tail is typically shared in O(1), but this mutable teaching
   *  implementation returns an independent copy.
   *
   *  @return a new list that is a copy of the current list minus the head
   *  element, or an empty list if there is no tail.
   */
  @Override
  public SimpleList<T> getTailOfList()
  {
    if ((head == null) || (head.next() == null))
    {
      return new LinkedList<T>();
    }
    return new LinkedList<T>(head.next().copy());
  }

  /**
   *  Test to see if the list is empty.
   *
   *  @return true if the list is empty, false otherwise.
   */
  @Override
  public boolean isEmpty()
  {
    return head == null;
  }

  /**
   *  Iterator class to allow each list element to be
   *  visited in sequence. The iterator class is nested in the list class
   *  and is non-static meaning it has access to the state of the
   *  list object being iterated.
   *  This class implements the standard generic Iterator interface but is
   *  not a generic class itself. The type variable T declared by the enclosing
   *  list class can be used in this class as it is a member class not a static
   *  class.
   */
  private class LinkedListIterator implements Iterator<T>
  {
    /**
     * Instance variable used to store the current position of the iteration.
     * This class uses the technique of creating a dummy list element added to
     * the head of the list chain. This makes it straightforward to implement
     * the next method that needs to look at the next element.
     */
    protected ListElement<T> dummy = new ListElement<>(head, null);
    protected ListElement<T> current = dummy;

    /**
     *  Determine if there is another element in the sequence, i.e.,
     *  another value in the list.
     *  @return true if another element in the sequence is available, false
     * otherwise.
     */
    @Override
    public boolean hasNext()
    {
      return current.next() != null;
    }

    /**
     *  Return the object reference of the next value in the list. The position
     *  is moved forward before the value is returned.
     *
     *  @return the next object reference in the sequence if the end of the iteration
     *  has not been reached.
     *
     *  @throws NoSuchElementException if the end of the iteration has been reached and
     *  there are no more values.
     */
    @Override
    public T next()
    {
      if (hasNext())
      {
        current = current.next();
        return current.value();
      }
      throw new NoSuchElementException();
    }
  }

  /**
   *  Return a new Iterator object for the current list.
   *
   *  @return new iterator reference.
   */
  @Override
  public Iterator<T> iterator()
  {
    return new LinkedListIterator();
  }

  /**
   * This iterator class provides an iterator that can insert a value
   * in a list following the current item. This class also illustrates several
   * Java features:
   * - it is both a subclass and implements an interface.
   * - it is a subclass of another member class in the enclosing list class.
   * - InsertIterator extends the Iterator interface to declare the additional
   *   insert method.
   */
  private class LinkedListInsertIterator extends LinkedListIterator
    implements InsertIterator<T>
  {
    /**
     * Insert a new value following the current value.
     * If called before the first call to next(), insert at head.
     * Null values are not permitted.
     * @param value  value to insert in list.
     * @throws IllegalArgumentException if value is null.
     */
    @Override
    public void insert(final T value)
    {
      if (value == null)
      {
        throw new IllegalArgumentException("List does not allow null values");
      }
      if ((head == null) || (current == dummy))
      {
        insertAtHead(value);
        current = dummy;
        return;
      }
      current.next = new ListElement<>(current.next(), value);
    }
  }

  /**
   *  Return a new InsertIterator object for the current list, allowing
   *  items to be inserted into the list.
   *
   *  @return new insert iterator reference.
   */
  @Override
  public InsertIterator<T> insertIterator()
  {
    return new LinkedListInsertIterator();
  }
}
