import java.util.*;

public class BattleFormation {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Input n and m
        int n = sc.nextInt();
        int m = sc.nextInt();

        int[][] matrix = new int[n][m];

        // Input matrix elements
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {
                matrix[i][j] = sc.nextInt();
            }
        }

        // Input target soldier strength
        int target = sc.nextInt();

        // Check if target exists
        boolean found = searchSoldier(matrix, target);
        System.out.println(found);

        sc.close();
    }

    // Binary search in a flattened matrix
    public static boolean searchSoldier(int[][] matrix, int target) {
        int n = matrix.length;
        int m = matrix[0].length;

        int left = 0;
        int right = n * m - 1;

        while (left <= right) {
            int mid = left + (right - left) / 2;

            int midValue = matrix[mid / m][mid % m]; // Convert 1D index to 2D

            if (midValue == target) {
                return true;
            } else if (midValue < target) {
                left = mid + 1;
            } else {
                right = mid - 1;
            }
        }

        return false;
    }
}
