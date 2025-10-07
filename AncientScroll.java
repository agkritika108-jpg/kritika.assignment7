import java.util.Scanner;

public class AncientScroll {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Input array size
        int n = sc.nextInt();
        int[] arr = new int[n];

        // Input array elements
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        // Input scroll ID to search
        int key = sc.nextInt();

        // Search using linear search
        int index = searchScroll(arr, key);
        System.out.println(index);

        sc.close();
    }

    public static int searchScroll(int[] arr, int key) {
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] == key) return i;
        }
        return -1; // Not found
    }
}
