import java.util.Scanner;
public class Q27LcmOptimized {
    static long gcd(long a, long b) { while (b != 0) { long t = b; b = a % b; a = t; } return a; }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        long a = Math.abs((long)sc.nextInt()), b = Math.abs((long)sc.nextInt());
        long lcm = (a == 0 || b == 0) ? 0 : (a / gcd(a, b)) * b;
        System.out.println(lcm);
        sc.close();
    }
}
