//Adolfo Alvarez Jr

package SortingTechniques;


/**
 * This is the Selection Sort Algorithm.
 * I got the information from using the PowerPoint and page 99
 * from the textbook. With the help of CoPilot, it also gave me
 * suggestions on the implementation of the algorithm; that includes
 * the comments that explain the functions.
 */

public class SelectionSort {

    // Sorts the array in ascending order using selection sort.
    // Repeatedly selects the smallest remaining element and places it in its correct position
    public static void sort(int[] array) {
        if (array == null || array.length < 2) {
            return;
        }
        int length = array.length;
        for (int currentIndex = 0; currentIndex <= length - 2; currentIndex++) {
            int minIndex = currentIndex;
            for (int scanIndex = currentIndex + 1; scanIndex <= length - 1; scanIndex++) {
                if (array[scanIndex] < array[minIndex]) {
                    minIndex = scanIndex;
                }
            }
            swap(array, currentIndex, minIndex);
        }
    }

    // Swaps two elements in the array
    private static void swap(int[] array, int firstIndex, int secondIndex) {
        int temp = array[firstIndex];
        array[firstIndex] = array[secondIndex];
        array[secondIndex] = temp;
    }
}
