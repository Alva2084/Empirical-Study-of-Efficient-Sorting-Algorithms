//Adolfo Alvarez Jr

package Test;

import DataGenerator.DatasetGenerator;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Using TDD, this test is to check that the arrays are generated and
 * transformed properly before being written to files.
 */

public class DatasetGeneratorTest {

    @Test
    // Test the generated array has the requested size
    public void generateArrayOfRequestedSize() {
        int[] numbers = DatasetGenerator.generateRandomArray(10_000);
        assertEquals(10_000, numbers.length);
    }

    @Test
    // Test all generated values are in the valid range
    public void generateValuesWithinRequiredRange() {
        int[] numbers = DatasetGenerator.generateRandomArray(1_000);

        for (int value : numbers) {
            assertTrue(value >= 0 && value < 10_000);
        }
    }

    /**
     * DISCLAIMER:
     * I asked Google Gemini if there are other cases to consider when
     * writing tests from this point on.
     */

    @Test
    // Test a sorted copy is created in ascending order without modifying the original array
    public void createSortedCopyInAscendingOrder() {
        int[] original = {4, 1, 7, 2, 2};
        int[] sorted = DatasetGenerator.createSortedCopy(original);

        assertArrayEquals(new int[]{1, 2, 2, 4, 7}, sorted);
        assertArrayEquals(new int[]{4, 1, 7, 2, 2}, original);
    }

    @Test
    // Test a reverse sorted copy is created in descending order
    public void createReverseSortedCopyInDescendingOrder() {
        int[] original = {4, 1, 7, 2, 2};
        int[] reversed = DatasetGenerator.createReverseSortedCopy(original);

        assertArrayEquals(new int[]{7, 4, 2, 2, 1}, reversed);
    }

    @Test
    // Test that ascending order detection works correctly
    public void detectAscendingOrder() {
        assertTrue(DatasetGenerator.isAscending(new int[]{1, 2, 2, 5}));
        assertFalse(DatasetGenerator.isAscending(new int[]{1, 3, 2, 5}));
    }

    @Test
    // Test that descending order detection works correctly
    public void detectDescendingOrder() {
        assertTrue(DatasetGenerator.isDescending(new int[]{9, 7, 7, 3}));
        assertFalse(DatasetGenerator.isDescending(new int[]{9, 7, 8, 3}));
    }
}