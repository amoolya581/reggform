// App.java
import java.util.Scanner;

public class App {
    // Method to check palindrome
    static boolean isPalindrome(String str) {
        int left = 0;
        int right = str.length() - 1;

        while (left < right) {
            if (str.charAt(left) != str.charAt(right)) {
                return false;
            }
            left++;
            right--;
        }
        return true;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a string or number: ");
        String input = sc.nextLine().replaceAll("\\s+", ""); // remove spaces

        if (isPalindrome(input)) {
            System.out.println("'" + input + "' is a palindrome!");
        } else {
            System.out.println("'" + input + "' is NOT a palindrome!");
        }

        sc.close();
    }
}
