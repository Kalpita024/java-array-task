import java.util.Scanner;

public class ArrayApp {

    private static final int SIZE = 5;

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int[] numbers = readNumbers(scanner);

        processArray(numbers);

        scanner.close();
    }

    // Reads SIZE different whole numbers from the user
    private static int[] readNumbers(Scanner scanner) {
        int[] numbers = new int[SIZE];
        int count = 0;

        System.out.println("Enter " + SIZE + " different whole numbers.");

        while (count < SIZE) {
            System.out.print("Enter number " + (count + 1) + ": ");
            String input = scanner.nextLine().trim();

            try {
                int value = Integer.parseInt(input);

                if (contains(numbers, count, value)) {
                    System.out.println("You already entered " + value + ". Enter a different number.");
                } else {
                    numbers[count] = value;
                    count++;
                }
            } catch (NumberFormatException e) {
                System.out.println("Invalid input. Please enter a whole number.");
            }
        }
        return numbers;
    }

    // Checks the first 'count' elements for the value
    private static boolean contains(int[] arr, int count, int value) {
        for (int i = 0; i < count; i++) {
            if (arr[i] == value) {
                return true;
            }
        }
        return false;
    }

    // Sorts the array and finds the second highest and second lowest numbers
    private static void processArray(int[] numbers) {
        System.out.println();
        printArray("Original array", numbers);

        SortUtils.bubbleSort(numbers);
        printArray("Sorted array  ", numbers);

        System.out.println("Second highest: " + ArrayOperations.findSecondHighest(numbers));
        System.out.println("Second lowest : " + ArrayOperations.findSecondLowest(numbers));
    }

    private static void printArray(String label, int[] arr) {
        System.out.print(label + ": ");

        for (int number : arr) {
            System.out.print(number + " ");
        }
        System.out.println();
    }
}