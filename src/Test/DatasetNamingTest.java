//Adolfo Alvarez Jr

package Test;

import DataGenerator.DatasetNaming;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

/**
 * Using TDD, I want to make sure that naming the datasets are correct
 * and consistent.
 */

public class DatasetNamingTest {

    @Test
    // Test that a formatted file name is generated correctly for small unsorted datasets
    public void buildCorrectSmallUnsortedFileName() {
        String fileName = DatasetNaming.buildFileName("small", "unsorted", 1);
        assertEquals("small_unsorted_01.txt", fileName);
    }

    @Test
    // Test that file names are formatted correctly for large reverse-sorted datasets
    public void buildCorrectLargeReverseFileName() {
        String fileName = DatasetNaming.buildFileName("large", "reverse", 30);
        assertEquals("large_reverse_30.txt", fileName);
    }
}