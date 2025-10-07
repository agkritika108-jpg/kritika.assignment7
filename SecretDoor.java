import java.util.Scanner;

public class SecretDoor {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Input array size
        int n = sc.nextInt();
        int[] arr = new int[n];

        // Input door numbers
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        // Input target door
        int key = sc.nextInt();

        // Perform binary search
        int index = binarySearch(arr, key);
        System.out.println(index);

        sc.close();
    }

    public static int binarySearch(int[] arr, int key) {
        int low = 0, high = arr.length - 1;

        while (low <= high) {
            int mid = low + (high - low) / 2;

            if (arr[mid] == key) {
                return mid;
            } else if (arr[mid] < key) {
                low = mid + 1;
            } else {
                high = mid - 1;
            }
        }

        return -1; // Not found
    }
}
