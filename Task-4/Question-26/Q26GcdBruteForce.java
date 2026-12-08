import java.util.Scanner;
public class Q26GcdBruteForce {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int a = Math.abs(sc.nextInt()), b = Math.abs(sc.nextInt()), gcd = 1;
        for (int i = 1; i <= Math.min(a, b); i++) if (a % i == 0 && b % i == 0) gcd = i;
        System.out.println(gcd);
        sc.close();
    }
}
