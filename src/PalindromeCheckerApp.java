import java.util.Scanner;
/*class UseCasePalindromeCheckerApp {
    public static void main(String[] args){
        System.out.println("Welcome to Palindrome Checker Management System");
        System.out.println("Version: 1.0");
        System.out.println("System Initialized Successfully");
    }
}*/

public class PalindromeChecker {
    public static void main(String[] args) {
        String word = "madam";
        if (isPalindrome(word)) {
            System.out.println(word + " is a palindrome.");
        } else {
            System.out.println(word + " is not a palindrome.");
        }
    }
    public static boolean isPalindrome(String str) {
        int left = 0;
        int right = str.length() - 1;
        while (left < right) {
            if (str.charAt(left) != str.charAt(right)) {
                return false;
            }git
            left++;
            right--;
        }
        return true;
    }
}

