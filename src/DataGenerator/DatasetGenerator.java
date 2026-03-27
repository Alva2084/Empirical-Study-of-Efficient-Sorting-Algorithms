//Adolfo Alvarez Jr

package DataGenerator;

import java.util.Arrays;
import java.util.Random;

/**
 * This class creates and transforms array before
 * being written to the files.
 */

public final class DatasetGenerator {

    private static final int MAX_RANDOM_VALUE = 10_000;

    // Generates an array of random integers within the range [0, 10000)
    public static int[] generateRandomArray(int size) {
        Random random = new Random();
        int[] numbers = new int[size];

        for (int index = 0; index < size; index++) {
            numbers[index] = random.nextInt(MAX_RANDOM_VALUE);
        }

        return numbers;
    }

    // Returns a sorted (ascending) copy of the given array without modifying the original
    public static int[] createSortedCopy(int[] original) {
        int[] sortedCopy = Arrays.copyOf(original, original.length);
        Arrays.sort(sortedCopy);
        return sortedCopy;
    }

    // Returns a reverse-sorted (descending) copy of the given array.
    public static int[] createReverseSortedCopy(int[] original) {
        int[] sortedCopy = createSortedCopy(original);
        int[] reverseSortedCopy = new int[sortedCopy.length];

        for (int index = 0; index < sortedCopy.length; index++) {
            reverseSortedCopy[index] = sortedCopy[sortedCopy.length - 1 - index];
        }

        return reverseSortedCopy;
    }

    // Checks whether the given array is sorted in ascending order
    public static boolean isAscending(int[] numbers) {
        for (int index = 1; index < numbers.length; index++) {
            if (numbers[index] < numbers[index - 1]) {
                return false;
            }
        }
        return true;
    }

    // Checks whether the given array is sorted in descending order
    public static boolean isDescending(int[] numbers) {
        for (int index = 1; index < numbers.length; index++) {
            if (numbers[index] > numbers[index - 1]) {
                return false;
            }
        }
        return true;
    }
}