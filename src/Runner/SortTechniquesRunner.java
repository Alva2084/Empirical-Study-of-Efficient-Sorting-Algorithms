//Adolfo Alvarez Jr

package Runner;

import DataGenerator.DatasetFileReader;
import DataGenerator.ResultFileWriter;
import SortingTechniques.MergeSort;
import SortingTechniques.QuickSort;
import SortingTechniques.SelectionSort;

import java.io.IOException;
import java.nio.file.Path;
import java.util.Arrays;

/**
 * Do the thing
 */

public class SortTechniquesRunner {

    private static final int FILES_PER_CATEGORY = 30;
    private static final Path DATASET_DIRECTORY = Path.of("datasets");
    private static final Path RESULTS_FILE = Path.of("results", "sorting_results.txt");

    // Runs all sorting experiments and writes timing results to a results file
    public static void main(String[] args) {
        try {
            ResultFileWriter.initializeResultsFile(RESULTS_FILE);
            runAllExperiments();
            System.out.println("All timing experiments completed.");
        } catch (IOException exception) {
            System.err.println("Experiment failed: " + exception.getMessage());
        }
    }

    // Runs all required dataset categories
    private static void runAllExperiments() throws IOException {
        runCategory("small", "unsorted");
        runCategory("small", "sorted");
        runCategory("small", "reverse");

        runCategory("medium", "unsorted");
        runCategory("medium", "sorted");
        runCategory("medium", "reverse");

        runCategory("large", "unsorted");
        runCategory("large", "sorted");
        runCategory("large", "reverse");
    }

    // Runs all files for one size/order category
    private static void runCategory(String sizeCategory, String orderCategory) throws IOException {
        for (int fileNumber = 1; fileNumber <= FILES_PER_CATEGORY; fileNumber++) {
            String fileName = String.format("%s_%s_%02d.txt", sizeCategory, orderCategory, fileNumber);
            Path filePath = DATASET_DIRECTORY.resolve(fileName);

            int[] originalNumbers = DatasetFileReader.readArrayFromFile(filePath);

            runAndRecordSelectionSort(originalNumbers, fileName, sizeCategory, orderCategory);
            runAndRecordMergeSort(originalNumbers, fileName, sizeCategory, orderCategory);
            runAndRecordQuickSort(originalNumbers, fileName, sizeCategory, orderCategory);

            System.out.println("Processed: " + fileName);
        }
    }

    // Runs selection sort on a fresh copy of the input data and records its runtime
    private static void runAndRecordSelectionSort(int[] originalNumbers,
                                                  String fileName,
                                                  String sizeCategory,
                                                  String orderCategory) throws IOException {
        int[] numbersToSort = Arrays.copyOf(originalNumbers, originalNumbers.length);

        long startTime = System.currentTimeMillis();
        SelectionSort.sort(numbersToSort);
        long endTime = System.currentTimeMillis();

        ResultFileWriter.appendResult(
                RESULTS_FILE,
                fileName,
                sizeCategory,
                orderCategory,
                "SelectionSort",
                endTime - startTime
        );
    }

    // Runs merge sort on a fresh copy of the input data and records its runtime
    private static void runAndRecordMergeSort(int[] originalNumbers,
                                              String fileName,
                                              String sizeCategory,
                                              String orderCategory) throws IOException {
        int[] numbersToSort = Arrays.copyOf(originalNumbers, originalNumbers.length);

        long startTime = System.currentTimeMillis();
        MergeSort.sort(numbersToSort);
        long endTime = System.currentTimeMillis();

        ResultFileWriter.appendResult(
                RESULTS_FILE,
                fileName,
                sizeCategory,
                orderCategory,
                "MergeSort",
                endTime - startTime
        );
    }

    //Runs quick sort on a fresh copy of the input data and records its runtime
    private static void runAndRecordQuickSort(int[] originalNumbers,
                                              String fileName,
                                              String sizeCategory,
                                              String orderCategory) throws IOException {
        int[] numbersToSort = Arrays.copyOf(originalNumbers, originalNumbers.length);

        long startTime = System.currentTimeMillis();
        QuickSort.sort(numbersToSort);
        long endTime = System.currentTimeMillis();

        ResultFileWriter.appendResult(
                RESULTS_FILE,
                fileName,
                sizeCategory,
                orderCategory,
                "QuickSort",
                endTime - startTime
        );
    }
}