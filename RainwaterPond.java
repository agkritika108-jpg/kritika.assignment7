import java.util.*;

public class RainwaterPond {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Input rows and columns
        int n = sc.nextInt();
        int m = sc.nextInt();

        int[][] grid = new int[n][m];

        // Input grid values
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {
                grid[i][j] = sc.nextInt();
            }
        }

        // Count ponds
        int pondCount = countPonds(grid, n, m);
        System.out.println(pondCount);

        sc.close();
    }

    // Count connected groups of 1s (water)
    public static int countPonds(int[][] grid, int n, int m) {
        boolean[][] visited = new boolean[n][m];
        int count = 0;

        // Check every cell
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {
                if (grid[i][j] == 1 && !visited[i][j]) {
                    dfs(grid, visited, i, j, n, m);
                    count++;
                }
            }
        }
        return count;
    }

    // DFS to mark all connected water cells
    private static void dfs(int[][] grid, boolean[][] visited, int x, int y, int n, int m) {
        // Directions (8 neighbors)
        int[] dx = {-1, -1, -1, 0, 0, 1, 1, 1};
        int[] dy = {-1, 0, 1, -1, 1, -1, 0, 1};

        visited[x][y] = true;

        for (int i = 0; i < 8; i++) {
            int newX = x + dx[i];
            int newY = y + dy[i];

            if (newX >= 0 && newX < n && newY >= 0 && newY < m &&
                grid[newX][newY] == 1 && !visited[newX][newY]) {
                dfs(grid, visited, newX, newY, n, m);
            }
        }
    }
}
