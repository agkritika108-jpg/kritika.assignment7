import java.util.*;

public class SpiralLibrary {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Input rows and columns
        int rows = sc.nextInt();
        int cols = sc.nextInt();

        int[][] matrix = new int[rows][cols];

        // Input matrix values
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                matrix[i][j] = sc.nextInt();
            }
        }

        List<Integer> spiralOrder = new ArrayList<>();

        int top = 0, bottom = rows - 1;
        int left = 0, right = cols - 1;

        // Traverse the matrix in spiral order
        while (top <= bottom && left <= right) {
            // Traverse from left → right
            for (int j = left; j <= right; j++) {
                spiralOrder.add(matrix[top][j]);
            }
            top++;

            // Traverse from top → bottom
            for (int i = top; i <= bottom; i++) {
                spiralOrder.add(matrix[i][right]);
            }
            right--;

            // Traverse from right → left
            if (top <= bottom) {
                for (int j = right; j >= left; j--) {
                    spiralOrder.add(matrix[bottom][j]);
                }
                bottom--;
            }

            // Traverse from bottom → top
            if (left <= right) {
                for (int i = bottom; i >= top; i--) {
                    spiralOrder.add(matrix[i][left]);
                }
                left++;
            }
        }

        // Print result
        System.out.println(spiralOrder);

        sc.close();
    }
}
