public class MyInterpolationSearch {

    public static void interpolationSearch(int[] arr, int target) {
        int low = 0;
        int high = arr.length - 1;
        int stepCount = 0;
        boolean found = false;

        System.out.println("Starting Interpolation Search...\n");

        // The target must be within the bounds of the sorted array uniform distribution
        while (low <= high && target >= arr[low] && target <= arr[high]) {
            stepCount++;
            System.out.println("--- Step " + stepCount + " ---");
            
            // Avoid division by zero if all elements in the remaining range are identical
            if (arr[high] == arr[low]) {
                if (arr[low] == target) {
                    System.out.println("low: " + low + " | high: " + high + " | pos: " + low + " | value: " + arr[low]);
                    found = true;
                }
                break;
            }

            // Interpolation position formula
            int pos = low + ((target - arr[low]) * (high - low)) / (arr[high] - arr[low]);
            
            System.out.println("low: " + low + " | high: " + high + " | pos: " + pos + " | value: " + arr[pos]);

            // Check if target is found
            if (arr[pos] == target) {
                found = true;
                break;
            }

            // If target is larger, target is in the upper part
            if (arr[pos] < target) {
                low = pos + 1;
            } 
            // If target is smaller, target is in the lower part
            else {
                high = pos - 1;
            }
            System.out.println(); // Blank line for cleaner step visibility
        }

        System.out.println("\n--- Final Summary ---");
        if (found) {
            System.out.println("Result: Target " + target + " was FOUND.");
        } else {
            System.out.println("Result: Target " + target + " was NOT FOUND.");
        }
        System.out.println("Total number of steps: " + stepCount);
    }

    public static void main(String[] args) {
        int[] arr = {10, 18, 26, 34, 42, 50, 58, 66, 74, 82};
        int target = 18;

        interpolationSearch(arr, target);
    }
}