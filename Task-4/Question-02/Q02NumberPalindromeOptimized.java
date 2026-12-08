import java.util.Scanner;
public class Q02NumberPalindromeOptimized {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        if (n < 0) { System.out.println("Not Palindrome"); sc.close(); return; }
        int left = 1;
        while (n / left >= 10) left *= 10;
        int temp = n;
        boolean palindrome = true;
        while (left > 1) {
            if (temp / left != temp % 10) { palindrome = false; break; }
            temp = (temp % left) / 10;
            left /= 100;
        }
        System.out.println(palindrome ? "Palindrome" : "Not Palindrome");
        sc.close();
    }
}
