import java.util.*;

public class TowerOfTemples {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Input number of disks
        int n = sc.nextInt();

        // Source, Helper, Destination
        char source = 'A';
        char helper = 'B';
        char destination = 'C';

        // Print moves
        int totalMoves = moveDisks(n, source, destination, helper);
        System.out.println("Total moves: " + totalMoves);

        sc.close();
    }

    // Recursive function to move n disks
    public static int moveDisks(int n, char source, char destination, char helper) {
        if (n == 0) return 0; // No disks to move

        // Move n-1 disks from source → helper
        int moves = moveDisks(n - 1, source, helper, destination);

        // Move nth disk from source → destination
        System.out.println("Move disk " + n + " from " + source + " to " + destination);
        moves++;

        // Move n-1 disks from helper → destination
        moves += moveDisks(n - 1, helper, destination, source);

        return moves;
    }
}
