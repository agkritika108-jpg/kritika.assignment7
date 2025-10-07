import java.util.Scanner;

public class MagicPortal {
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

        // Input target
        int target = sc.nextInt();

        // Search portal
        boolean found = searchPortal(matrix, target);

        // Output
        if (found) {
            System.out.println("Activated");
        } else {
            System.out.println("Failed");
        }

        sc.close();
    }

    // Staircase search
    public static boolean searchPortal(int[][] matrix, int target) {
        int n = matrix.length;
        int m = matrix[0].length;

        int row = 0;
        int col = m - 1; // start from top-right

        while (row < n && col >= 0) {
            if (matrix[row][col] == target) {
                return true;
            } else if (matrix[row][col] > target) {
                col--; // move left
            } else {
                row++; // move down
            }
        }

        return false; // not found
    }
}
