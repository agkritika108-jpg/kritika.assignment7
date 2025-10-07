import java.util.*;

public class MessengersPath {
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

        // Check if messenger can reach destination
        boolean canReach = canReachDestination(grid, n, m);
        System.out.println(canReach);

        sc.close();
    }

    public static boolean canReachDestination(int[][] grid, int n, int m) {
        // If start or end is blocked, can't reach
        if (grid[0][0] == 1 || grid[n - 1][m - 1] == 1) {
            return false;
        }

        // Directions: up, down, left, right
        int[] dx = {-1, 1, 0, 0};
        int[] dy = {0, 0, -1, 1};

        boolean[][] visited = new boolean[n][m];
        Queue<int[]> queue = new LinkedList<>();
        queue.add(new int[]{0, 0});
        visited[0][0] = true;

        while (!queue.isEmpty()) {
            int[] cell = queue.poll();
            int x = cell[0], y = cell[1];

            // If reached destination
            if (x == n - 1 && y == m - 1) {
                return true;
            }

            // Explore neighbors
            for (int i = 0; i < 4; i++) {
                int newX = x + dx[i];
                int newY = y + dy[i];

                if (newX >= 0 && newX < n && newY >= 0 && newY < m &&
                    !visited[newX][newY] && grid[newX][newY] == 0) {
                    visited[newX][newY] = true;
                    queue.add(new int[]{newX, newY});
                }
            }
        }

        return false;
    }
}
