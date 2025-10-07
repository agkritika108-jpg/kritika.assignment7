import java.util.*;

public class MagicalScrolls {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Input n and m
        int n = sc.nextInt();
        int m = sc.nextInt();

        int[][] matrix = new int[n][m];

        // Input matrix values
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {
                matrix[i][j] = sc.nextInt();
            }
        }

        // Input target scroll ID
        int target = sc.nextInt();

        // Find target position
        int[] result = findScroll(matrix, target);

        // Output result
        System.out.println("(" + result[0] + "," + result[1] + ")");

        sc.close();
    }

    // Function to find scroll position
    public static int[] findScroll(int[][] matrix, int target) {
        for (int i = 0; i < matrix.length; i++) {
            for (int j = 0; j < matrix[0].length; j++) {
                if (matrix[i][j] == target) {
                    return new int[]{i, j};  // Found scroll
                }
            }
        }
        return new int[]{-1, -1}; // Not found
    }
}
