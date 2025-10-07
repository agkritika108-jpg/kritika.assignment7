import java.util.*;

public class QueensJewels {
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

        // Input target jewel type
        int target = sc.nextInt();

        int[] result = findFirstOccurrence(matrix, target);

        // Output
        System.out.println("(" + result[0] + "," + result[1] + ")");
        sc.close();
    }

    // Function to find first occurrence using binary search per row
    public static int[] findFirstOccurrence(int[][] matrix, int target) {
        int n = matrix.length;
        int m = matrix[0].length;

        int foundRow = -1;
        int foundCol = -1;

        for (int i = 0; i < n; i++) {
            int colIndex = firstInRow(matrix[i], target);
            if (colIndex != -1) { // Found in this row
                foundRow = i;
                foundCol = colIndex;
                break; // Stop at first occurrence (topmost, leftmost)
            }
        }

        return new int[]{foundRow, foundCol};
    }

    // Binary search for first occurrence in a sorted row
    public static int firstInRow(int[] row, int target) {
        int left = 0, right = row.length - 1, ans = -1;
        while (left <= right) {
            int mid = left + (right - left) / 2;
            if (row[mid] == target) {
                ans = mid;
                right = mid - 1; // Continue searching left for first occurrence
            } else if (row[mid] < target) {
                left = mid + 1;
            } else {
                right = mid - 1;
            }
        }
        return ans;
    }
}
