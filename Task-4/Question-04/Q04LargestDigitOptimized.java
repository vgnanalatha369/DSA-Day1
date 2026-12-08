import java.util.Scanner;
public class Q04LargestDigitOptimized {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = Math.abs(sc.nextInt()), max = 0;
        do { max = Math.max(max, n % 10); n /= 10; } while (n > 0);
        System.out.println(max);
        sc.close();
    }
}
