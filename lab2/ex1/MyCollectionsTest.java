package lab2.ex1;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertArrayEquals;

public class MyCollectionsTest {

    @Test
    void testSortWithNaturalOrderForIntegers() {
        Integer[] actual = {5, 1, 6, 2, 3, 4};
        Integer[] expected = {1, 2, 3, 4, 5, 6};
        MyCollections.sort(actual);
        assertArrayEquals(expected, actual);
    }

    @Test
    void testSortWithNaturalOrderForStrings() {
        String[] actual = {"David", "Charlie", "Alice", "Bob"};
        String[] expected = {"Alice", "Bob", "Charlie", "David"};
        MyCollections.sort(actual);
        assertArrayEquals(expected, actual);
    }

    @Test
    void testSortWithComparatorForIntegersAscending() {
        Integer[] actual = {5, 1, 6, 2, 3, 4};
        Integer[] expected = {1, 2, 3, 4, 5, 6};
        MyCollections.sort(actual, new IntegerAscendingComparator());
        assertArrayEquals(expected, actual);
    }

    @Test
    void testSortWithEmptyArray() {
        Integer[] actual = {};
        Integer[] expected = {};
        MyCollections.sort(actual);
        assertArrayEquals(expected, actual);

        MyCollections.sort(actual, new IntegerAscendingComparator());
        assertArrayEquals(expected, actual);
    }

    @Test
    void testSortWithAlreadySortedArray() {
        Integer[] actual = {10, 20, 30, 40, 50};
        Integer[] expected = {10, 20, 30, 40, 50};
        MyCollections.sort(actual, new IntegerAscendingComparator());
        assertArrayEquals(expected, actual);
    }
}