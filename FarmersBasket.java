import java.util.Scanner;

public class FarmersBasket {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Input array size
        int n = sc.nextInt();
        int[] arr = new int[n];

        // Input basket elements
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        // Input fruit to search
        int key = sc.nextInt();

        // Search
        int index = findFruit(arr, key);
        System.out.println(index);

        sc.close();
    }

    public static int findFruit(int[] arr, int key) {
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] == key) return i;
        }
        return -1; // Not found
    }
}
