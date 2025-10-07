import java.util.Scanner;

public class KingsFeast {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Input number of plates
        int n = sc.nextInt();
        int[] arr = new int[n];

        // Input food quantities
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        // Find the maximum quantity
        int max = arr[0];
        for (int i = 1; i < n; i++) {
            if (arr[i] > max) {
                max = arr[i];
            }
        }

        // Output result
        System.out.println(max);

        sc.close();
    }
}
