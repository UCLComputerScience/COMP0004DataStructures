/**
 * Copyright (c) 2026
 * Dept. of Computer Science, University College London
 *
 * @author Graham Roberts
 * @version 1.4
 */

package uk.ac.ucl;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import uk.ac.ucl.datastructures.LinearHashTable;
import static org.junit.jupiter.api.Assertions.*;

public class LinearHashTableTest extends HashTableTest
{
  @BeforeEach
  public void setUp()
  {
    empty = new LinearHashTable<String,Integer>() ;
    one = new LinearHashTable<String,Integer>() ;
    one.put("One",1) ;
    several = new LinearHashTable<String,Integer>() ;
    several.put("One",1) ;
    several.put("Two",2) ;
    several.put("Three",3) ;
    many = new LinearHashTable<String,Integer>(MANYSIZE) ;
    for (int i = 0 ; i < MANYSIZE ; i++)
    {
      many.put(""+i,i) ;
    }
  }

  @Test
  public void constructor_with_zero_size_should_throw_IllegalArgumentException()
  {
    assertThrows(IllegalArgumentException.class, () -> new LinearHashTable<String,Integer>(0));
  }

  @Test
  public void constructor_with_negative_size_should_throw_IllegalArgumentException()
  {
    assertThrows(IllegalArgumentException.class, () -> new LinearHashTable<String,Integer>(-1));
  }

  @Test
  public void put_when_table_is_full_with_new_key_should_throw_IllegalStateException()
  {
    LinearHashTable<String,Integer> table = new LinearHashTable<String,Integer>(1);
    table.put("A",1);
    assertThrows(IllegalStateException.class, () -> table.put("B",2));
  }

  @Test
  public void put_when_table_is_full_with_existing_key_should_update_value()
  {
    LinearHashTable<String,Integer> table = new LinearHashTable<String,Integer>(1);
    table.put("A",1);
    table.put("A",2);
    assertEquals(Integer.valueOf(2), table.get("A"));
  }
}
