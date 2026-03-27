//Adolfo Alvarez Jr

package Runner;

import DataGenerator.DatasetFileWriter;
import DataGenerator.DatasetGenerator;
import DataGenerator.DatasetNaming;

import java.io.IOException;
import java.nio.file.Path;

/**
 * This is the runner that generates the dataset files for the experiment.
 */

public class DatasetCreationRunner {

    private static final int FILES_PER_CATEGORY = 30;

    private static final int SMALL_SIZE = 10_000;
    private static final int MEDIUM_SIZE = 100_000;
    private static final int LARGE_SIZE = 1_000_000;

    private static final Path OUTPUT_DIRECTORY = Path.of("datasets");

    // Entry point for generating all dataset files once
    public static void main(String[] args) {
        try {
            generateAllDatasets();
            System.out.println("Dataset generation completed.");
        } catch (IOException exception) {
            System.err.println("Dataset generation failed: " + exception.getMessage());
        }
    }

    // Generates datasets for all size categories
    private static void generateAllDatasets() throws IOException {
        generateDatasetGroup("small", SMALL_SIZE);
        generateDatasetGroup("medium", MEDIUM_SIZE);
        generateDatasetGroup("large", LARGE_SIZE);
    }

    /**
     * DISCLAIMER:
     * Did use help from Google Gemini to help generate this function
     * of the code.
     * @param sizeCategory
     * @param arraySize
     * @throws IOException
     */

    // Generates 30 unsorted, sorted, and reverse-sorted files for a given size category
    private static void generateDatasetGroup(String sizeCategory, int arraySize) throws IOException {
        for (int fileNumber = 1; fileNumber <= FILES_PER_CATEGORY; fileNumber++) {

            int[] unsortedNumbers = DatasetGenerator.generateRandomArray(arraySize);
            int[] sortedNumbers = DatasetGenerator.createSortedCopy(unsortedNumbers);
            int[] reverseSortedNumbers = DatasetGenerator.createReverseSortedCopy(unsortedNumbers);

            Path unsortedPath = OUTPUT_DIRECTORY.resolve(
                    DatasetNaming.buildFileName(sizeCategory, "unsorted", fileNumber));

            Path sortedPath = OUTPUT_DIRECTORY.resolve(
                    DatasetNaming.buildFileName(sizeCategory, "sorted", fileNumber));

            Path reversePath = OUTPUT_DIRECTORY.resolve(
                    DatasetNaming.buildFileName(sizeCategory, "reverse", fileNumber));

            DatasetFileWriter.writeArrayToFile(unsortedNumbers, unsortedPath);
            DatasetFileWriter.writeArrayToFile(sortedNumbers, sortedPath);
            DatasetFileWriter.writeArrayToFile(reverseSortedNumbers, reversePath);

            System.out.println("Created: "
                    + unsortedPath.getFileName() + ", "
                    + sortedPath.getFileName() + ", "
                    + reversePath.getFileName());
        }
    }
}