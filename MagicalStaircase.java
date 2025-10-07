import java.util.*;

public class MagicalStaircase {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Input number of steps
        int n = sc.nextInt();

        // Number of ways to reach step n
        int ways = countWays(n);
        System.out.println(ways);

        sc.close();
    }

    public static int countWays(int n) {
        if (n == 0) return 0;
        if (n == 1) return 1;
        if (n == 2) return 2;

        int prev2 = 1; // ways to reach step 1
        int prev1 = 2; // ways to reach step 2
        int current = 0;

        for (int i = 3; i <= n; i++) {
            current = prev1 + prev2; // ways to reach current step
            prev2 = prev1;
            prev1 = current;
        }

        return current;
    }
}
