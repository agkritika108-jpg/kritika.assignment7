import java.util.Scanner;

public class UpperBoundSearch {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Input array size
        int n = sc.nextInt();
        int[] arr = new int[n];

        // Input sorted array
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        // Input target
        int target = sc.nextInt();

        // Find upper bound
        int index = upperBound(arr, target);
        System.out.println(index);

        sc.close();
    }

    public static int upperBound(int[] arr, int target) {
        int low = 0, high = arr.length - 1;
        int result = arr.length; // Default → all elements ≤ target

        while (low <= high) {
            int mid = low + (high - low) / 2;

            if (arr[mid] > target) {
                result = mid;     // potential upper bound
                high = mid - 1;   // look for smaller index
            } else {
                low = mid + 1;    // move right
            }
        }

        return result;
    }
}
