import java.util.*;

public class RoyalDiagonal {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Input rows and columns
        int rows = sc.nextInt();
        int cols = sc.nextInt();

        int[][] hall = new int[rows][cols];

        // Input matrix values
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                hall[i][j] = sc.nextInt();
            }
        }

        int primarySum = 0;
        int secondarySum = 0;

        // Compute diagonal sums
        for (int i = 0; i < rows; i++) {
            primarySum += hall[i][i]; // ↘️
            secondarySum += hall[i][cols - i - 1]; // ↙️
        }

        // Output results
        System.out.println("Primary Diagonal Sum = " + primarySum);
        System.out.println("Secondary Diagonal Sum = " + secondarySum);

        sc.close();
    }
}
