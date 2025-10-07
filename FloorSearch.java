import java.util.Scanner;

public class FloorSearch {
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

        // Find floor
        int floor = findFloor(arr, target);
        System.out.println(floor);

        sc.close();
    }

    public static int findFloor(int[] arr, int target) {
        int low = 0, high = arr.length - 1;
        int result = -1; // Default: no floor found

        while (low <= high) {
            int mid = low + (high - low) / 2;

            if (arr[mid] <= target) {
                result = arr[mid]; // potential floor
                low = mid + 1;     // look for larger possible floor
            } else {
                high = mid - 1;    // move left
            }
        }

        return result;
    }
}
