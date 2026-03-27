//Adolfo Alvarez Jr

package Test;

import DataGenerator.DatasetFileWriter;
import org.junit.jupiter.api.Test;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Using TDD, I want to make sure that arrays are written
 * as files.
 * -------------------------------------------------------
 * Recommended by Google Gemini to write such a test for
 * good practice.
 */

public class DatasetFileWriterTest {

    @Test
    // Test that an array is successfully written to a file
    public void writeArrayToFile() throws IOException {
        int[] numbers = {1, 2, 3};

        Path tempDirectory = Files.createTempDirectory("dataset_test");
        Path outputFile = tempDirectory.resolve("numbers.txt");
        DatasetFileWriter.writeArrayToFile(numbers, outputFile);
        assertTrue(Files.exists(outputFile));
    }
}