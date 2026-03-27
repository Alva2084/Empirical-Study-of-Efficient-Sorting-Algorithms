//Adolfo Alvarez Jr

package Test;

import SortingTechniques.SelectionSort;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;

/**
 * Using TDD, I created tests to make sure the algorithms works.
 * I know that the file read will take a very long time, so I thought of
 * different cases that I could come across.
 * ---------------------------------------------------------------------------------
 * As you can see, the tests are the same for each technique. That is because
 * it does not matter if the tests are the same as long as the different techniques
 * are being implemented in the different scenarios.
 * ----------------------------------------------------------------------------------
 * This Test calls the Selection Sort Class
 */

public class SelectionSortTest {

    @Test
    //Test an empty array
    public void sortEmptyArray() {
        int[] input = {};
        int[] expected = {};

        SelectionSort.sort(input);
        assertArrayEquals(expected,input);
    }

    @Test
    //Test a single element in the array
    public void sortSingleElementArray() {
        int[] input = {5};
        int[] expected = {5};

        SelectionSort.sort(input);
        assertArrayEquals(expected, input);
    }

    @Test
    //Test an unsorted array with multiple elements
    public void sortUnsortedArray() {
        int[] input = {4, 2, 7, 1, 3};
        int[] expected = {1, 2, 3, 4, 7};

        SelectionSort.sort(input);
        assertArrayEquals(expected, input);
    }

    @Test
    //Test an array already sorted
    public void sortAlreadySortedArray() {
        int[] input = {1, 2, 3, 4, 5};
        int[] expected = {1, 2, 3, 4, 5};

        SelectionSort.sort(input);
        assertArrayEquals(expected, input);
    }

    @Test
    //Test an array with the sortation that is reversed
    public void sortReverseSortedArray() {
        int[] input = {5, 4, 3, 2, 1};
        int[] expected = {1, 2, 3, 4, 5};

        SelectionSort.sort(input);
        assertArrayEquals(expected, input);
    }

    @Test
    //Test an array with duplicate elements
    public void sortArrayWithDuplicates() {
        int[] input = {4, 2, 4, 1, 2, 3};
        int[] expected = {1, 2, 2, 3, 4, 4};

        SelectionSort.sort(input);
        assertArrayEquals(expected, input);
    }

    @Test
    //Test an array with all elements that are the same value
    public void sortArrayWithAllSameValues() {
        int[] input = {7, 7, 7, 7};
        int[] expected = {7, 7, 7, 7};

        SelectionSort.sort(input);
        assertArrayEquals(expected, input);
    }
}
