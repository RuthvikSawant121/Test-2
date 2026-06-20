public class MyJumpSearch {

    public static void jumpSearch(int[] arr, int target) {
        int n = arr.length;
        int step = (int) Math.floor(Math.sqrt(n));
        int prev = 0;

        System.out.println("--- Jump Phase ---");
        while (arr[Math.min(step, n) - 1] < target) {
            System.out.println("Checking block boundary at index " + (Math.min(step, n) - 1) + 
                               " (Value: " + arr[Math.min(step, n) - 1] + "). Jumping to next block...");
            prev = step;
            step += (int) Math.floor(Math.sqrt(n));
            if (prev >= n) {
                System.out.println("\nTarget element not found (reached end of array).");
                return;
            }
        }

        System.out.println("Target bounded! It lies between index " + prev + " and " + (Math.min(step, n) - 1));

        System.out.println("\n--- Linear Search Phase ---");
        while (prev < Math.min(step, n)) {
            System.out.println("Checking index " + prev + " (Value: " + arr[prev] + ")");
            if (arr[prev] == target) {
                System.out.println("\nResult: Target " + target + " found at index " + prev + ".");
                return;
            }
            prev++;
        }

        System.out.println("\nResult: Target " + target + " was not found in the array.");
    }

    public static void main(String[] args) {
        int[] arr = {2, 6, 10, 14, 18, 22, 26, 30, 34, 38, 42, 46};
        int target = 34;

        System.out.println("Array length: " + arr.length);
        System.out.println("Block size (sqrt(n)): " + (int) Math.floor(Math.sqrt(arr.length)) + "\n");

        jumpSearch(arr, target);
    }
}
