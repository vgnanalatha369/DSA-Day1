import java.util.Scanner;
public class Q30PowerOfTwoOptimized {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        long n = sc.nextLong();
        boolean power = n > 0 && (n & (n - 1)) == 0;
        System.out.println(power ? "Power of 2" : "Not a Power of 2");
        sc.close();
    }
}
