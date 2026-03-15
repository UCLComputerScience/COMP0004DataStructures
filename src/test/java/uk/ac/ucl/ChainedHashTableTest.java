/*
 * Copyright (c) 2026
 * Dept. of Computer Science, University College London
 *
 * @author Graham Roberts
 * @version 1.4
 */

package uk.ac.ucl;

import uk.ac.ucl.datastructures.ChainedHashTable;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class ChainedHashTableTest extends HashTableTest
{
  @BeforeEach
  public void setUp()
  {
    empty = new ChainedHashTable<String,Integer>() ;
    one = new ChainedHashTable<String,Integer>() ;
    one.put("One",1) ;
    several = new ChainedHashTable<String,Integer>() ;
    several.put("One",1) ;
    several.put("Two",2) ;
    several.put("Three",3) ;
    many = new ChainedHashTable<String,Integer>() ;
    for (int i = 0 ; i < MANYSIZE ; i++)
    {
      many.put(""+i,i) ;
    }
  }

  @Test
  public void constructor_with_zero_size_should_throw_IllegalArgumentException()
  {
    assertThrows(IllegalArgumentException.class, () -> new ChainedHashTable<String,Integer>(0));
  }

  @Test
  public void constructor_with_negative_size_should_throw_IllegalArgumentException()
  {
    assertThrows(IllegalArgumentException.class, () -> new ChainedHashTable<String,Integer>(-1));
  }

  @Test
  public void put_with_null_value_should_throw_IllegalArgumentException()
  {
    assertThrows(IllegalArgumentException.class, () -> empty.put("NullValue",null));
    assertNull(empty.get("NullValue"));
  }

  @Test
  public void put_existing_key_with_null_value_should_throw_and_leave_value_unchanged()
  {
    assertThrows(IllegalArgumentException.class, () -> one.put("One",null));
    assertEquals(Integer.valueOf(1), one.get("One"));
  }
}
