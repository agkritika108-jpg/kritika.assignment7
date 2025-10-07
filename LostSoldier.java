import java.util.Scanner;

public class LostSoldier {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Input n
        int n = sc.nextInt();
        int[] arr = new int[n];

        // Input soldier numbers
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        // Expected sum of numbers from 0 to n
        int totalSum = n * (n + 1) / 2;

        // Actual sum of given numbers
        int actualSum = 0;
        for (int num : arr) {
            actualSum += num;
        }

        // Missing soldier number
        int missing = totalSum - actualSum;

        System.out.println(missing);

        sc.close();
    }
}
