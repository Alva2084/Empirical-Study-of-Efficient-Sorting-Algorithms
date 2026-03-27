//Adolfo Alvarez Jr

package DataGenerator;

import java.io.BufferedWriter;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;

/**
 * This class writes arrays of integers to text files
 */

public final class DatasetFileWriter {

    // Writes an array of integers to a text file
    // Prevents overwriting existing files to ensure datasets are generated once
    public static void writeArrayToFile(int[] numbers, Path filePath) throws IOException {
        if (Files.exists(filePath)) {
            throw new IOException("File already exists: " + filePath);
        }

        Files.createDirectories(filePath.getParent());

        try (BufferedWriter writer = Files.newBufferedWriter(
                filePath,
                StandardOpenOption.CREATE_NEW)) {

            for (int number : numbers) {
                writer.write(Integer.toString(number));
                writer.newLine();
            }
        }
    }
}