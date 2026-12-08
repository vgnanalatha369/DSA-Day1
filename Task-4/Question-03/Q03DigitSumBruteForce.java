import java.util.Scanner;
public class Q03DigitSumBruteForce {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String s = sc.next();
        int sum = 0;
        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            if (Character.isDigit(c)) sum += c - '0';
        }
        System.out.println(sum);
        sc.close();
    }
}
