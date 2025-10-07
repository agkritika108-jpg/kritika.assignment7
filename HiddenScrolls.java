import java.util.*;

public class HiddenScrolls {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Input rows and columns
        int n = sc.nextInt();
        int m = sc.nextInt();

        int[][] matrix = new int[n][m];

        // Input matrix elements
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {
                matrix[i][j] = sc.nextInt();
            }
        }

        // Input target scroll ID
        int target = sc.nextInt();

        // Search for scroll
        boolean found = searchScroll(matrix, target);
        System.out.println(found);

        sc.close();
    }

    // O(n + m) Staircase Search
    public static boolean searchScroll(int[][] matrix, int target) {
        int n = matrix.length;
        int m = matrix[0].length;

        // Start from top-right corner
        int row = 0;
        int col = m - 1;

        while (row < n && col >= 0) {
            if (matrix[row][col] == target) {
                return true; // Found
            } else if (matrix[row][col] > target) {
                col--; // Move left
            } else {
                row++; // Move down
            }
        }

        return false; // Not found
    }
}
