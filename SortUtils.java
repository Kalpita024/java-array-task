public class SortUtils {

    // Sorts the array in ascending order using Bubble Sort
    public static void bubbleSort(int[] arr) {
        for (int pass = 0; pass < arr.length - 1; pass++) {
            boolean swapped = false;

            for (int i = 0; i < arr.length - 1 - pass; i++) {
                if (arr[i] > arr[i + 1]) {
                    int temp = arr[i];
                    arr[i] = arr[i + 1];
                    arr[i + 1] = temp;
                    swapped = true;
                }
            }

            // No swaps means the array is already sorted
            if (!swapped) {
                break;
            }
        }
    }
}