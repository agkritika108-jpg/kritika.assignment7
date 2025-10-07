import java.util.*;

public class PotionMixing {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Input n
        int n = sc.nextInt();
        int[] arr = new int[n];

        // Input potion strengths
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        // Input target strength
        int target = sc.nextInt();

        // Map to store value → index
        Map<Integer, Integer> map = new HashMap<>();

        // Find two potions that add up to target
        for (int i = 0; i < n; i++) {
            int complement = target - arr[i];
            if (map.containsKey(complement)) {
                // Found the pair (1-based index)
                System.out.println("(" + (map.get(complement) + 1) + "," + (i + 1) + ")");
                sc.close();
                return;
            }
            map.put(arr[i], i);
        }

        // If no pair found
        System.out.println("No valid pair found");
        sc.close();
    }
}
