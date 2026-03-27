//Adolfo Alvarez Jr

package DataGenerator;

import java.io.BufferedWriter;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;

/**
 * This class manages the results file where sorting algorithm runtimes are recorded.
 * It provides methods to initialize the file with a header and to append new results.
 * ------------------------------------------------------------------------------------
 * The codes and comments were suggested by Copilot and
 * because the test were already made, it made it easier
 * for coPilot to suggest code that I was looking for.
 */

public final class ResultFileWriter {

    private ResultFileWriter() {
    }

    // Creates the results file and writes its header row
    public static void initializeResultsFile(Path resultsFilePath) throws IOException {
        Files.createDirectories(resultsFilePath.getParent());

        try (BufferedWriter writer = Files.newBufferedWriter(
                resultsFilePath,
                StandardOpenOption.CREATE,
                StandardOpenOption.TRUNCATE_EXISTING)) {

            writer.write("FileName,SizeCategory,OrderCategory,Algorithm,RunTimeMilliseconds");
            writer.newLine();
        }
    }

    // Appends one runtime result to the results file
    public static void appendResult(Path resultsFilePath,
                                    String fileName,
                                    String sizeCategory,
                                    String orderCategory,
                                    String algorithmName,
                                    long runTimeMilliseconds) throws IOException {

        try (BufferedWriter writer = Files.newBufferedWriter(
                resultsFilePath,
                StandardOpenOption.CREATE,
                StandardOpenOption.APPEND)) {

            writer.write(fileName + ","
                    + sizeCategory + ","
                    + orderCategory + ","
                    + algorithmName + ","
                    + runTimeMilliseconds);
            writer.newLine();
        }
    }
}