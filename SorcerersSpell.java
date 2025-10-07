import java.util.*;

public class SorcerersSpell {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Input string
        String str = sc.nextLine();

        // Reverse string using recursion
        String reversed = reverseString(str);
        System.out.println(reversed);

        sc.close();
    }

    public static String reverseString(String str) {
        // Base case: empty or single character
        if (str.isEmpty() || str.length() == 1) {
            return str;
        }

        // Recursive call: last character + reverse of rest
        return reverseString(str.substring(1)) + str.charAt(0);
    }
}
