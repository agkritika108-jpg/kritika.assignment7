import java.util.*;

public class KingsParade {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Input number of soldiers
        int n = sc.nextInt();
        int[] arr = new int[n];

        // Input heights
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        // Check if array is sorted (non-decreasing)
        boolean sorted = true;
        for (int i = 1; i < n; i++) {
            if (arr[i] < arr[i - 1]) {
                sorted = false;
                break;
            }
        }

        System.out.println(sorted);
        sc.close();
    }
}
