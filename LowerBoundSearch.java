import java.util.Scanner;

public class LowerBoundSearch {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Input array size
        int n = sc.nextInt();
        int[] arr = new int[n];

        // Input elements (sorted array)
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        // Input target
        int target = sc.nextInt();

        // Find lower bound
        int index = lowerBound(arr, target);
        System.out.println(index);

        sc.close();
    }

    public static int lowerBound(int[] arr, int target) {
        int low = 0, high = arr.length - 1;
        int result = arr.length; // Default: not found, insert at end

        while (low <= high) {
            int mid = low + (high - low) / 2;

            if (arr[mid] >= target) {
                result = mid;     // potential lower bound
                high = mid - 1;   // check left side
            } else {
                low = mid + 1;
            }
        }

        return result;
    }
}
