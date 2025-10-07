import java.util.Scanner;

public class HiddenChamber {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Input array size
        int n = sc.nextInt();
        int[] arr = new int[n];

        // Input array elements
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        // Compute sum recursively
        int sum = arraySum(arr, n);
        System.out.println(sum);

        sc.close();
    }

    // Recursive function to calculate sum of first n elements
    public static int arraySum(int[] arr, int n) {
        if (n == 0) return 0; // Base case
        return arraySum(arr, n - 1) + arr[n - 1];
    }
}
