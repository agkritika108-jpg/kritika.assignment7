import java.util.Scanner;

public class ArchersRange {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Input array size
        int n = sc.nextInt();
        int[] arr = new int[n];

        // Input distances
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        // Input target distance
        int key = sc.nextInt();

        // Find first occurrence
        int index = firstOccurrence(arr, key);
        System.out.println(index);

        sc.close();
    }

    public static int firstOccurrence(int[] arr, int key) {
        int low = 0, high = arr.length - 1;
        int result = -1;

        while (low <= high) {
            int mid = low + (high - low) / 2;

            if (arr[mid] == key) {
                result = mid;      // Potential first occurrence
                high = mid - 1;    // Search left side
            } else if (arr[mid] < key) {
                low = mid + 1;
            } else {
                high = mid - 1;
            }
        }

        return result;
    }
}
