import java.util.Scanner;

public class CeilSearch {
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

        // Find ceil
        int ceil = findCeil(arr, target);
        System.out.println(ceil);

        sc.close();
    }

    public static int findCeil(int[] arr, int target) {
        int low = 0, high = arr.length - 1;
        int result = -1; // Default: no ceil found

        while (low <= high) {
            int mid = low + (high - low) / 2;

            if (arr[mid] >= target) {
                result = arr[mid]; // Potential ceil
                high = mid - 1;    // Search for smaller possible ceil
            } else {
                low = mid + 1;
            }
        }

        return result;
    }
}
