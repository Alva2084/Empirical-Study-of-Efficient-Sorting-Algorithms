//Adolfo Alvarez Jr

package SortingTechniques;

/**
 * This is the Merge Sort Algorithm.
 * I got the information from using the PowerPoint and page 172
 * from the textbook. With the help of CoPilot, it also gave me
 * suggestions on the implementation of the algorithm; that includes
 * the comments that explain the functions.
 */

public class MergeSort {

    // Sorts the array in ascending order using merge sort
    // Recursively divides the array and merges sorted subarrays
    public static void sort(int[] array) {
        if (array == null || array.length < 2) {
            return;
        }
        mergeSort(array);
    }

    // Recursively divides the array into halves until size 1, then merges them
    private static void mergeSort(int[] array) {
        int length = array.length;

        if (length > 1) {
            int middleIndex = length / 2;

            int[] leftHalf = new int[middleIndex];
            int[] rightHalf = new int[length - middleIndex];

            for (int i = 0; i < middleIndex; i++) {
                leftHalf[i] = array[i];
            }
            for (int i = middleIndex; i < length; i++) {
                rightHalf[i - middleIndex] = array[i];
            }
            mergeSort(leftHalf);
            mergeSort(rightHalf);
            merge(leftHalf, rightHalf, array);
        }
    }

    // Merges two sorted arrays into a single sorted array
    private static void merge(int[] leftHalf, int[] rightHalf, int[] mergedArray) {
        int leftSize = leftHalf.length;
        int rightSize = rightHalf.length;

        int leftIndex = 0;
        int rightIndex = 0;
        int mergedIndex = 0;

        while (leftIndex < leftSize && rightIndex < rightSize) {
            if (leftHalf[leftIndex] <= rightHalf[rightIndex]) {
                mergedArray[mergedIndex++] = leftHalf[leftIndex++];
            } else {
                mergedArray[mergedIndex++] = rightHalf[rightIndex++];
            }
        }
        while (leftIndex < leftSize) {
            mergedArray[mergedIndex++] = leftHalf[leftIndex++];
        }
        while (rightIndex < rightSize) {
            mergedArray[mergedIndex++] = rightHalf[rightIndex++];
        }
    }
}
