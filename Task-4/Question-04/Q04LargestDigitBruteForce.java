import java.util.Scanner;
public class Q04LargestDigitBruteForce {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String s = sc.next().replace("-", "");
        int[] digits = new int[s.length()];
        for (int i = 0; i < s.length(); i++) digits[i] = s.charAt(i) - '0';
        int max = 0;
        for (int d : digits) if (d > max) max = d;
        System.out.println(max);
        sc.close();
    }
}
