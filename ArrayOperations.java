public class ArrayOperations {

    // Expects at least 2 different values in the array
    public static int findSecondHighest(int[] arr) {
        int highest = arr[0];
        int second = 0;
        boolean found = false;

        for (int i = 1; i < arr.length; i++) {
            if (arr[i] > highest) {
                second = highest;
                highest = arr[i];
                found = true;
            } else if (arr[i] < highest && (!found || arr[i] > second)) {
                second = arr[i];
                found = true;
            }
        }
        return second;
    }

    // Expects at least 2 different values in the array
    public static int findSecondLowest(int[] arr) {
        int lowest = arr[0];
        int second = 0;
        boolean found = false;

        for (int i = 1; i < arr.length; i++) {
            if (arr[i] < lowest) {
                second = lowest;
                lowest = arr[i];
                found = true;
            } else if (arr[i] > lowest && (!found || arr[i] < second)) {
                second = arr[i];
                found = true;
            }
        }
        return second;
    }
}