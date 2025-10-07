import java.util.Scanner;

public class DragonsRoar {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();  // Input n
        sc.close();

        printNumbers(1, n);
    }

    public static void printNumbers(int current, int n) {
        if (current > n) return; // Base case
        System.out.print(current + " ");
        printNumbers(current + 1, n); // Recursive call
    }
}
