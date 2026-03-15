/**
 * Copyright (c) 2026
 * Dept. of Computer Science, University College London
 *
 * @author Graham Roberts
 * @version 1.4
 */

package uk.ac.ucl;

import uk.ac.ucl.datastructures.InsertIterator;
import uk.ac.ucl.datastructures.LinkedList;
import uk.ac.ucl.datastructures.SimpleList;

import java.util.Iterator;
import java.util.NoSuchElementException;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import static org.junit.jupiter.api.Assertions.*;


@DisplayName("LinkedList Tests")
public class LinkedListTest
{

  private LinkedList<String> emptyList;
  private LinkedList<String> singleItemList;
  private LinkedList<String> multiItemList;

  @BeforeEach
  void setUp()
  {
    // Create an empty list
    emptyList = new LinkedList<>();

    // Create a list with a single element
    singleItemList = new LinkedList<>();
    singleItemList.insertAtHead("One");

    // Create a list with multiple elements
    multiItemList = new LinkedList<>();
    multiItemList.insertAtHead("Three");
    multiItemList.insertAtHead("Two");
    multiItemList.insertAtHead("One");
  }

  @Nested
  @DisplayName("Constructor Tests")
  class ConstructorTests
  {
    @Test
    @DisplayName("New list should be empty")
    void newListShouldBeEmpty()
    {
      assertTrue(emptyList.isEmpty());
      assertNull(emptyList.getHeadOfList());
    }
  }

  @Nested
  @DisplayName("isEmpty Tests")
  class IsEmptyTests
  {
    @Test
    @DisplayName("Empty list should return true for isEmpty")
    void emptyListIsEmpty()
    {
      assertTrue(emptyList.isEmpty());
    }

    @Test
    @DisplayName("Non-empty list should return false for isEmpty")
    void nonEmptyListIsNotEmpty()
    {
      assertFalse(singleItemList.isEmpty());
      assertFalse(multiItemList.isEmpty());
    }
  }

  @Nested
  @DisplayName("insertAtHead Tests")
  class InsertAtHeadTests
  {
    @Test
    @DisplayName("insertAtHead should add element to empty list")
    void insertAtHeadEmptyList()
    {
      emptyList.insertAtHead("New");
      assertFalse(emptyList.isEmpty());
      assertEquals("New", emptyList.getHeadOfList());
    }

    @Test
    @DisplayName("insertAtHead should add element to non-empty list")
    void insertAtHeadNonEmptyList()
    {
      singleItemList.insertAtHead("New");
      assertEquals("New", singleItemList.getHeadOfList());
    }

    @Test
    @DisplayName("insertAtHead should reject null values")
    void insertAtHeadWithNullValue()
    {
      IllegalArgumentException exception = assertThrows(IllegalArgumentException.class,
        () -> emptyList.insertAtHead(null));
      assertEquals("List does not allow null values", exception.getMessage());
      assertTrue(emptyList.isEmpty());
    }
  }

  @Nested
  @DisplayName("getHeadOfList Tests")
  class GetHeadOfListTests
  {
    @Test
    @DisplayName("getHeadOfList should return null for empty list")
    void getHeadOfEmptyList()
    {
      assertNull(emptyList.getHeadOfList());
    }

    @Test
    @DisplayName("getHeadOfList should return the first element")
    void getHeadOfNonEmptyList()
    {
      assertEquals("One", singleItemList.getHeadOfList());
      assertEquals("One", multiItemList.getHeadOfList());
    }
  }

  @Nested
  @DisplayName("getTailOfList Tests")
  class GetTailOfListTests
  {
    @Test
    @DisplayName("getTailOfList should return empty list for empty list")
    void getTailOfEmptyList()
    {
      SimpleList<String> tail = emptyList.getTailOfList();
      assertNotNull(tail);
      assertTrue(tail.isEmpty());
    }

    @Test
    @DisplayName("getTailOfList should return empty list for single item list")
    void getTailOfSingleItemList()
    {
      SimpleList<String> tail = singleItemList.getTailOfList();
      assertNotNull(tail);
      assertTrue(tail.isEmpty());
    }

    @Test
    @DisplayName("getTailOfList should return remaining elements for multi item list")
    void getTailOfMultiItemList()
    {
      SimpleList<String> tail = multiItemList.getTailOfList();
      assertNotNull(tail);
      assertFalse(tail.isEmpty());
      assertEquals("Two", tail.getHeadOfList());

      SimpleList<String> tailOfTail = tail.getTailOfList();
      assertEquals("Three", tailOfTail.getHeadOfList());
    }
  }

  @Nested
  @DisplayName("Iterator Tests")
  class IteratorTests
  {
    @Test
    @DisplayName("iterator should not throw exception for empty list")
    void iteratorForEmptyList()
    {
      Iterator<String> iterator = emptyList.iterator();
      assertNotNull(iterator);
      assertFalse(iterator.hasNext());
    }

    @Test
    @DisplayName("iterator should return correct values in order")
    void iteratorForMultiItemList()
    {
      Iterator<String> iterator = multiItemList.iterator();
      assertTrue(iterator.hasNext());
      assertEquals("One", iterator.next());
      assertTrue(iterator.hasNext());
      assertEquals("Two", iterator.next());
      assertTrue(iterator.hasNext());
      assertEquals("Three", iterator.next());
      assertFalse(iterator.hasNext());
    }

    @Test
    @DisplayName("iterator.next() should throw NoSuchElementException after last element")
    void iteratorNextAfterLast()
    {
      Iterator<String> iterator = singleItemList.iterator();
      iterator.next(); // Get the only element

      // Assert that NoSuchElementException is thrown when calling next() after the last element
      assertThrows(NoSuchElementException.class, iterator::next);
    }

    @Nested
    @DisplayName("InsertIterator Tests")
    class InsertIteratorTests
    {
      @Test
      @DisplayName("insertIterator should be created")
      void insertIteratorCreation()
      {
        InsertIterator<String> iterator = multiItemList.insertIterator();
        assertNotNull(iterator);
      }

      @Test
      @DisplayName("insertIterator should insert at head of empty list")
      void insertAtHeadOfEmptyList()
      {
        InsertIterator<String> iterator = emptyList.insertIterator();
        iterator.insert("New");
        assertEquals("New", emptyList.getHeadOfList());
      }

      @Test
      @DisplayName("insertIterator should support repeated head insert on empty list")
      void repeatedInsertAtHeadOfEmptyList()
      {
        InsertIterator<String> iterator = emptyList.insertIterator();
        iterator.insert("First");
        iterator.insert("Second");

        Iterator<String> checkIterator = emptyList.iterator();
        assertEquals("Second", checkIterator.next());
        assertEquals("First", checkIterator.next());
        assertFalse(checkIterator.hasNext());
      }

      @Test
      @DisplayName("insertIterator should insert at head before first next()")
      void insertBeforeNextInsertsAtHead()
      {
        InsertIterator<String> iterator = multiItemList.insertIterator();

        // No next() call, so insert should happen at the head.
        iterator.insert("Zero");

        Iterator<String> checkIterator = multiItemList.iterator();
        assertEquals("Zero", checkIterator.next());
        assertEquals("One", checkIterator.next());
        assertEquals("Two", checkIterator.next());
        assertEquals("Three", checkIterator.next());
        assertFalse(checkIterator.hasNext());
      }

      @Test
      @DisplayName("insertIterator should support repeated head insert before next()")
      void repeatedInsertBeforeNext()
      {
        InsertIterator<String> iterator = multiItemList.insertIterator();

        // No next() call, so current remains before the first element.
        // Two inserts should therefore both happen at the head.
        iterator.insert("Zero");
        iterator.insert("MinusOne");

        Iterator<String> checkIterator = multiItemList.iterator();
        assertEquals("MinusOne", checkIterator.next());
        assertEquals("Zero", checkIterator.next());
        assertEquals("One", checkIterator.next());
        assertEquals("Two", checkIterator.next());
        assertEquals("Three", checkIterator.next());
        assertFalse(checkIterator.hasNext());
      }

      @Test
      @DisplayName("insertIterator should insert after current element")
      void insertAfterCurrentElement()
      {
        InsertIterator<String> iterator = multiItemList.insertIterator();

        // Move to the first element
        assertEquals("One", iterator.next());

        // Insert after the first element
        iterator.insert("OnePointFive");

        // Verify the order is now: One -> OnePointFive -> Two -> Three
        Iterator<String> checkIterator = multiItemList.iterator();
        assertEquals("One", checkIterator.next());
        assertEquals("OnePointFive", checkIterator.next());
        assertEquals("Two", checkIterator.next());
        assertEquals("Three", checkIterator.next());
      }

      @Test
      @DisplayName("insertIterator should see inserted node as next element")
      void activeInsertIteratorSeesInsertedNode()
      {
        InsertIterator<String> iterator = multiItemList.insertIterator();
        assertEquals("One", iterator.next());
        iterator.insert("OnePointFive");

        // The iterator remains positioned at "One", so the inserted node
        // should be returned on the next call to next().
        assertEquals("OnePointFive", iterator.next());
        assertEquals("Two", iterator.next());
        assertEquals("Three", iterator.next());
        assertFalse(iterator.hasNext());
      }

      @Test
      @DisplayName("insertIterator should reject null values")
      void insertNullValue()
      {
        InsertIterator<String> iterator = singleItemList.insertIterator();
        iterator.next(); // Move to first element
        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class,
          () -> iterator.insert(null));
        assertEquals("List does not allow null values", exception.getMessage());

        // Verify list is unchanged: One
        Iterator<String> checkIterator = singleItemList.iterator();
        assertEquals("One", checkIterator.next());
        assertFalse(checkIterator.hasNext());
      }
    }

    @Nested
    @DisplayName("Edge Case Tests")
    class EdgeCaseTests
    {
      @Test
      @DisplayName("List should handle multiple operations in sequence")
      void multipleOperationsInSequence()
      {
        LinkedList<String> list = new LinkedList<>();
        assertTrue(list.isEmpty());

        list.insertAtHead("First");
        assertFalse(list.isEmpty());
        assertEquals("First", list.getHeadOfList());

        list.insertAtHead("Second");
        assertEquals("Second", list.getHeadOfList());

        SimpleList<String> tail = list.getTailOfList();
        assertEquals("First", tail.getHeadOfList());

        // Use insertIterator to add more elements
        InsertIterator<String> iterator = list.insertIterator();
        iterator.next(); // Move to "Second"
        iterator.insert("Between");

        // Verify final order: Second -> Between -> First
        Iterator<String> finalCheck = list.iterator();
        assertEquals("Second", finalCheck.next());
        assertEquals("Between", finalCheck.next());
        assertEquals("First", finalCheck.next());
      }

      @Test
      @DisplayName("Iterator should handle list modifications")
      void iteratorWithListModifications()
      {
        // This test demonstrates a potential issue with iterating while modifying
        // as the list structure is changed.
        // Note: The behavior would not be ideal in a production-quality list

        Iterator<String> iterator = multiItemList.iterator();
        assertEquals("One", iterator.next());

        // Modify the list by inserting at head
        multiItemList.insertAtHead("Zero");

        // Iterator continues from its current position
        assertEquals("Two", iterator.next());
        assertEquals("Three", iterator.next());
      }

      @Test
      @DisplayName("Iterator should not see new head inserted after iteration starts")
      void iteratorDoesNotSeeNewHeadInsertedAfterStart()
      {
        Iterator<String> iterator = multiItemList.iterator();
        assertEquals("One", iterator.next());

        multiItemList.insertAtHead("Zero");

        assertEquals("Two", iterator.next());
        assertEquals("Three", iterator.next());
        assertFalse(iterator.hasNext());
      }
    }
  }
}
