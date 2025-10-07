import java.util.Scanner;

public class TreasureMap {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Input rows and columns
        int n = sc.nextInt();
        int m = sc.nextInt();

        int[][] matrix = new int[n][m];

        // Input matrix
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {
                matrix[i][j] = sc.nextInt();
            }
        }

        // Input target
        int target = sc.nextInt();

        // Search for treasure
        boolean found = searchTreasure(matrix, target);

        // Output
        if (found) {
            System.out.println("Yes");
        } else {
            System.out.println("No");
        }

        sc.close();
    }

    public static boolean searchTreasure(int[][] matrix, int target) {
        for (int[] row : matrix) {
            for (int val : row) {
                if (val == target) return true;
            }
        }
        return false;
    }
}
