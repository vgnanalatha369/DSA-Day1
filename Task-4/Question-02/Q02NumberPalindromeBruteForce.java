import java.util.Scanner;
public class Q02NumberPalindromeBruteForce {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt(), original = n, reversed = 0;
        while (n > 0) { reversed = reversed * 10 + n % 10; n /= 10; }
        System.out.println(original == reversed ? "Palindrome" : "Not Palindrome");
        sc.close();
    }
}
