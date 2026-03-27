package DataGenerator;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

public final class DatasetFileReader {

    private DatasetFileReader() {
    }

    /**
     * Reads a dataset file and returns its contents as an integer array.
     * Assumes one integer per line.
     */
    public static int[] readArrayFromFile(Path filePath) throws IOException {
        List<String> lines = Files.readAllLines(filePath);
        int[] numbers = new int[lines.size()];

        for (int index = 0; index < lines.size(); index++) {
            numbers[index] = Integer.parseInt(lines.get(index).trim());
        }

        return numbers;
    }
}