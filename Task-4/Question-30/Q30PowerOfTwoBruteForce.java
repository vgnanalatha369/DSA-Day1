import java.util.Scanner;
public class Q30PowerOfTwoBruteForce {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        long n = sc.nextLong(); boolean power = n > 0;
        while (n > 1 && n % 2 == 0) n /= 2;
        power = power && n == 1;
        System.out.println(power ? "Power of 2" : "Not a Power of 2");
        sc.close();
    }
}
