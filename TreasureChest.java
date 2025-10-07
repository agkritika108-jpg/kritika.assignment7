import java.util.Scanner;

public class TreasureChest {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Input array size
        int n = sc.nextInt();
        int[] arr = new int[n];

        // Input elements
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        // Input key
        int key = sc.nextInt();

        // Find last occurrence
        int index = lastOccurrence(arr, key);
        System.out.println(index);

        sc.close();
    }

    public static int lastOccurrence(int[] arr, int key) {
        int low = 0, high = arr.length - 1;
        int result = -1;

        while (low <= high) {
            int mid = low + (high - low) / 2;

            if (arr[mid] == key) {
                result = mid;      // Potential last occurrence
                low = mid + 1;     // Search right side
            } else if (arr[mid] < key) {
                low = mid + 1;
            } else {
                high = mid - 1;
            }
        }

        return result;
    }
}
