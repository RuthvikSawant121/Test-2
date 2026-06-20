public class MyRadixSort {

    // Helper method to find the maximum value in the array
    private static int getMax(int[] arr) {
        int max = arr[0];
        for (int i = 1; i < arr.length; i++) {
            if (arr[i] > max) {
                max = arr[i];
            }
        }
        return max;
    }

    // Custom helper method to print an array manually without Arrays.toString()
    private static void printArray(int[] arr) {
        System.out.print("[");
        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i]);
            if (i < arr.length - 1) {
                System.out.print(", ");
            }
        }
        System.out.println("]");
    }

    // Stable counting sort implementation for a specific digit column (exp)
    private static void countingSortByDigit(int[] arr, int exp, String passName) {
        int n = arr.length;
        int[] output = new int[n]; 
        int[] count = new int[10]; // 10 possible digits (0-9)

        // Initialize count array elements to 0 manually
        for (int i = 0; i < 10; i++) {
            count[i] = 0;
        }

        // Store occurrences of each digit
        for (int i = 0; i < n; i++) {
            int digit = (arr[i] / exp) % 10;
            count[digit]++;
        }

        // Cumulative count to determine positions
        for (int i = 1; i < 10; i++) {
            count[i] += count[i - 1];
        }

        // Build the output array stably by iterating backwards
        for (int i = n - 1; i >= 0; i--) {
            int digit = (arr[i] / exp) % 10;
            output[count[digit] - 1] = arr[i];
            count[digit]--;
        }

        // Copy elements back into original array
        for (int i = 0; i < n; i++) {
            arr[i] = output[i];
        }

        // Display trace after this pass
        System.out.print("After sorting by " + passName + " digit: ");
        printArray(arr);
    }

    // Main Radix Sort controller loop
    public static void radixSort(int[] arr) {
        int max = getMax(arr);

        int pass = 1;
        // Loop through ones (10^0), tens (10^1), hundreds (10^2)...
        for (int exp = 1; max / exp > 0; exp *= 10) {
            String passName;
            if (pass == 1) passName = "ones";
            else if (pass == 2) passName = "tens";
            else if (pass == 3) passName = "hundreds";
            else passName = "10^" + (pass - 1);

            countingSortByDigit(arr, exp, passName);
            pass++;
        }
    }

    public static void main(String[] args) {
        int[] arr = {120, 45, 9, 632, 78, 211};

        System.out.print("Initial Array: ");
        printArray(arr);
        System.out.println("--------------------------------------------------");

        radixSort(arr);

        System.out.println("--------------------------------------------------");
        System.out.print("Final Sorted Array: ");
        printArray(arr);
    }
}