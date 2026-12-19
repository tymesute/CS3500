import cs3500.lab1.SortUtils;

import org.junit.Assert; // All the various testing methods are defined here
import org.junit.Test;   // Used to mark which of your methods are your tests

import java.util.List;
import java.util.ArrayList;
import java.util.Comparator;

// NOTE: The class must be public, and must have the expected name, or else
// Examplar cannot create your examples class and run it.
public class ExamplarSorting {
  // NOTE: Every test method in JUnit is prefixed with this @Test annotation,
  // but can have any name you choose.
  @Test
  public void exampleEmptyBaseCase() {
    List<String> empty = new ArrayList<>();
    List<String> sorted = SortUtils.sortStrings(empty, Comparator.naturalOrder());
    List<String> expected = new ArrayList<>();
    Assert.assertEquals("Empty lists should be sorted", expected, sorted);
  }

  @Test
  public void exampleEmptyBaseCase2() {
    List<String> empty = new ArrayList<>();
    List<String> sorted = SortUtils.sort(empty, Comparator.naturalOrder());
    List<String> expected = new ArrayList<>();
    Assert.assertEquals("Empty lists should be sorted", expected, sorted);
  }

  @Test
  public void exampleSameString() {
    List<String> list2 = new ArrayList<>(List.of("a", "a"));
    List<String> sorted2 = SortUtils.sortStrings(list2, Comparator.comparingInt(String::length));
    List<String> expected2 = new ArrayList<>(List.of("a", "a"));
    Assert.assertEquals("List 2 should be sorted", expected2, sorted2);
  }

  @Test
  public void exampleSameString2() {
    List<String> list2 = new ArrayList<>(List.of("a", "a"));
    List<String> sorted2 = SortUtils.sort(list2, Comparator.comparingInt(String::length));
    List<String> expected2 = new ArrayList<>(List.of("a", "a"));
    Assert.assertEquals("List 2 should be sorted", expected2, sorted2);
  }


  @Test
  public void exampleSortedByLength() {
    List<String> list1 = new ArrayList<>(List.of("abcd", "abc", "ab", "a"));
    List<String> sorted1 = SortUtils.sortStrings(list1, Comparator.comparingInt(String::length));
    List<String> expected1 = new ArrayList<>(List.of("a", "ab", "abc", "abcd"));
    Assert.assertEquals("List 1 should be sorted", expected1, sorted1);
  }


  /*@Test
  public void exampleSortedByLength2() {
    List<String> list1 = new ArrayList<>(List.of("abcd", "abc", "ab", "a"));
    List<String> sorted1 = SortUtils.sort(list1, Comparator.comparingInt(String::length));
    List<String> expected1 = new ArrayList<>(List.of("a", "ab", "abc", "abcd"));
    Assert.assertEquals("List 1 should be sorted", expected1, sorted1);
  }*/



  @Test
  public void exampleReverseSortedByAlphabetical() {
    List<String> list3 = new ArrayList<>(List.of("apple", "ben", "cat"));
    List<String> sorted3 = SortUtils.sortStrings(list3, Comparator.reverseOrder());
    List<String> expected3 = new ArrayList<>(List.of("cat", "ben", "apple"));
    Assert.assertEquals("List 3 should be sorted", expected3, sorted3);
  }


  @Test
  public void exampleReverseSortedByAlphabetical2() {
    List<String> list3 = new ArrayList<>(List.of("apple", "ben", "cat"));
    List<String> sorted3 = SortUtils.sort(list3, Comparator.reverseOrder());
    List<String> expected3 = new ArrayList<>(List.of("cat", "ben", "apple"));
    Assert.assertEquals("List 3 should be sorted", expected3, sorted3);
  }


  @Test
  public void examplarEmptyNaturalOrder() {
    List<String> list4 = new ArrayList<>(List.of(""));
    List<String> sorted4 = SortUtils.sortStrings(list4, Comparator.naturalOrder());
    List<String> expected4 = new ArrayList<>(List.of(""));
    Assert.assertEquals("List 4 should be sorted", expected4, sorted4);
  }


  @Test
  public void examplarEmptyNaturalOrder2() {
    List<String> list4 = new ArrayList<>(List.of(""));
    List<String> sorted4 = SortUtils.sort(list4, Comparator.naturalOrder());
    List<String> expected4 = new ArrayList<>(List.of(""));
    Assert.assertEquals("List 4 should be sorted", expected4, sorted4);
  }


  @Test
  public void examplarSameFirstDifferentSecondAlphabetical() {
    List<String> list5 = new ArrayList<>(List.of("aa", "ab"));
    List<String> sorted5 = SortUtils.sortStrings(list5, Comparator.naturalOrder());
    List<String> expected5 = new ArrayList<>(List.of("aa", "ab"));
    Assert.assertEquals("List 5 should be sorted", expected5, sorted5);
  }

  @Test
  public void examplarSameFirstDifferentSecondAlphabetical2() {
    List<String> list5 = new ArrayList<>(List.of("aa", "ab"));
    List<String> sorted5 = SortUtils.sort(list5, Comparator.naturalOrder());
    List<String> expected5 = new ArrayList<>(List.of("aa", "ab"));
    Assert.assertEquals("List 5 should be sorted", expected5, sorted5);
  }


  @Test
  public void examplarMemoryAddress() {
    List<String> list5 = new ArrayList<>(List.of("bb", "aa"));
    List<String> sorted5 = SortUtils.sortStrings(list5, Comparator.naturalOrder());
    Assert.assertNotSame("List 5 should be sorted", list5, sorted5);
  }

  @Test
  public void examplarMemoryAddress2() {
    List<String> list5 = new ArrayList<>(List.of("bb", "aa"));
    List<String> sorted5 = SortUtils.sort(list5, Comparator.naturalOrder());
    Assert.assertNotSame("List 5 should be sorted", list5, sorted5);
  }


  @Test
  public void examplarNullPointer() {
    List<String> list6 = new ArrayList<>(List.of("apple", "banana"));
    list6.add(null);
    list6.add(null);
    List<String> sorted6 = SortUtils.sortStrings(list6, Comparator.nullsFirst(Comparator.naturalOrder()));
    List<String> expected6 = new ArrayList<>();
    expected6.add(null);
    expected6.add(null);
    expected6.add("apple");
    expected6.add("banana");
    Assert.assertEquals("List 6 should be sorted", expected6, sorted6);
  }

  @Test
  public void examplarNullPointer2() {
    List<String> list6 = new ArrayList<>(List.of("apple", "banana"));
    list6.add(null);
    list6.add(null);
    List<String> sorted6 = SortUtils.sort(list6, Comparator.nullsFirst(Comparator.naturalOrder()));
    List<String> expected6 = new ArrayList<>();
    expected6.add(null);
    expected6.add(null);
    expected6.add("apple");
    expected6.add("banana");
    Assert.assertEquals("List 6 should be sorted", expected6, sorted6);
  }

  @Test
  public void exampleSortTwiceIdenticalResult() {
    List<String> list = new ArrayList<>(List.of("b", "a", "c", "e", "d"));
    List<String> sortedFirst = SortUtils.sortStrings(list, Comparator.naturalOrder());
    List<String> sortedSecond = SortUtils.sortStrings(sortedFirst, Comparator.naturalOrder());
    Assert.assertEquals("Sorting twice should give the same result", sortedFirst, sortedSecond);
  }



  @Test
  public void exampleSortStabilityTest() {
    List<String> list = new ArrayList<>(List.of("b", "a", "c", "e", "d", "b"));
    List<String> sortedFirst = SortUtils.sort(list, Comparator.naturalOrder());
    List<String> sortedSecond = SortUtils.sort(sortedFirst, Comparator.naturalOrder());
    Assert.assertEquals("Sorting twice should maintain the order of elements with equal value", sortedFirst, sortedSecond);
  }

}


