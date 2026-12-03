import java.util.Arrays;
import java.util.Scanner;

public class ArrayCalculator {

    // Method to calculate the sum
    public static int calculateSum(int[] arr) {
        int sum = 0;

        for (int num : arr) {
            sum += num;
        }

        return sum;
    }

    // Method to calculate the average
    public static double calculateAverage(int[] arr) {
        if (arr.length == 0) {
            return 0;
        }

        return (double) calculateSum(arr) / arr.length;
    }

    // Method to find the largest number
    public static int findLargest(int[] arr) {
        int largest = arr[0];

        for (int num : arr) {
            if (num > largest) {
                largest = num;
            }
        }

        return largest;
    }

    // Method to find the smallest number
    public static int findSmallest(int[] arr) {
        int smallest = arr[0];

        for (int num : arr) {
            if (num < smallest) {
                smallest = num;
            }
        }

        return smallest;
    }

    // Method to sort the array
    public static int[] sortArray(int[] arr) {
        int[] sorted = arr.clone();

        Arrays.sort(sorted);

        return sorted;
    }

    // Main method
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the number of elements: ");
        int n = sc.nextInt();

        // Validate array size
        if (n < 0) {
            System.out.println("Array size cannot be negative.");
            sc.close();
            return;
        }

        // Create an array
        int[] numbers = new int[n];

        // Read array elements
        for (int i = 0; i < n; i++) {
            System.out.print("Enter element " + (i + 1) + ": ");
            numbers[i] = sc.nextInt();
        }

        System.out.println();

        // Handle empty array
        if (n == 0) {
            System.out.println("The array is empty.");
            System.out.println("No statistics can be calculated.");
            sc.close();
            return;
        }

        // Display original array
        System.out.println("Original Array: "
                + Arrays.toString(numbers));

        // Calculate results
        int sum = calculateSum(numbers);
        double average = calculateAverage(numbers);
        int largest = findLargest(numbers);
        int smallest = findSmallest(numbers);
        int[] sorted = sortArray(numbers);

        // Display results using printf
        System.out.println("\n========== Array Statistics ==========");

        System.out.printf("%-15s : %d%n", "Sum", sum);

        System.out.printf("%-15s : %.2f%n", "Average", average);

        System.out.printf("%-15s : %d%n", "Largest", largest);

        System.out.printf("%-15s : %d%n", "Smallest", smallest);

        System.out.printf("%-15s : %s%n",
                "Sorted Array", Arrays.toString(sorted));

        sc.close();
    }
}