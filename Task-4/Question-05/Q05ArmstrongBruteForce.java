import java.util.Scanner;
public class Q05ArmstrongBruteForce {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt(), temp = Math.abs(n), count = String.valueOf(temp).length();
        int[] digits = new int[count];
        for (int i = 0; i < count; i++) { digits[i] = temp % 10; temp /= 10; }
        int sum = 0;
        for (int d : digits) sum += (int)Math.pow(d, count);
        System.out.println(n >= 0 && sum == n ? "Armstrong" : "Not Armstrong");
        sc.close();
    }
}
