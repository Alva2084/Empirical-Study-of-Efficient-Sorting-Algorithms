//Adolfo Alvarez Jr

package SortingTechniques;

/**
 * This is the Quick Sort Algorithm.
 * I got the information from using the PowerPoint and page 176
 * from the textbook. With the help of CoPilot, it also gave me
 * suggestions on the implementation of the algorithm; that includes
 * the comments that explain the functions.
 */

public class QuickSort {

    // Sorts the array in ascending order using quicksort.
    // Uses median-of-three pivot selection and 3-way partitioning
    public static void sort(int[] array) {
        if (array == null || array.length < 2) {
            return;
        }
        quickSort(array, 0, array.length - 1);
    }

    // Recursively partitions the array around a pivot and sorts subarrays
    private static void quickSort(int[] array, int leftIndex, int rightIndex) {
        if (leftIndex >= rightIndex) {
            return;
        }

        int pivotIndex = medianOfThree(array, leftIndex, rightIndex);
        int pivotValue = array[pivotIndex];
        int[] equalRange = partition3Way(array, leftIndex, rightIndex, pivotValue);

        quickSort(array, leftIndex, equalRange[0] - 1);
        quickSort(array, equalRange[1] + 1, rightIndex);
    }

    // Selects a pivot using the median-of-three method (first, middle, last elements)
    private static int medianOfThree(int[] array, int leftIndex, int rightIndex) {
        int middleIndex = leftIndex + (rightIndex - leftIndex) / 2;
        int leftValue = array[leftIndex];
        int middleValue = array[middleIndex];
        int rightValue = array[rightIndex];

        if ((leftValue <= middleValue && middleValue <= rightValue) ||
                (rightValue <= middleValue && middleValue <= leftValue)) {
            return middleIndex;
        } else if ((middleValue <= leftValue && leftValue <= rightValue) ||
                (rightValue <= leftValue && leftValue <= middleValue)) {
            return leftIndex;
        } else {
            return rightIndex;
        }
    }

    // Partitions the array into three parts:
    // elements less than pivot, equal to pivot, and greater than pivot
    private static int[] partition3Way(int[] array, int leftIndex, int rightIndex, int pivotValue) {
        int lessThanPointer = leftIndex;
        int currentIndex = leftIndex;
        int greaterThanPointer = rightIndex;

        while (currentIndex <= greaterThanPointer) {
            if (array[currentIndex] < pivotValue) {
                swap(array, lessThanPointer, currentIndex);
                lessThanPointer++;
                currentIndex++;
            } else if (array[currentIndex] > pivotValue) {
                swap(array, currentIndex, greaterThanPointer);
                greaterThanPointer--;
            } else {
                currentIndex++;
            }
        }
        return new int[]{lessThanPointer, greaterThanPointer};
    }

    // Swaps two elements in the array
    private static void swap(int[] array, int firstIndex, int secondIndex) {
        int temp = array[firstIndex];
        array[firstIndex] = array[secondIndex];
        array[secondIndex] = temp;
    }
}
