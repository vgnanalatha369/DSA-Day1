import java.util.Scanner;
public class Q25StringPalindromeOptimized {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String s = sc.nextLine(); int left = 0, right = s.length() - 1;
        boolean palindrome = true;
        while (left < right) {
            if (Character.toLowerCase(s.charAt(left)) != Character.toLowerCase(s.charAt(right))) { palindrome = false; break; }
            left++; right--;
        }
        System.out.println(palindrome ? "Palindrome" : "Not Palindrome");
        sc.close();
    }
}
