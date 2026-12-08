import java.util.Scanner;
public class Q05ArmstrongOptimized {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt(), temp = Math.abs(n);
        int count = String.valueOf(temp).length(), sum = 0;
        do {
            int digit = temp % 10, power = 1;
            for (int i = 0; i < count; i++) power *= digit;
            sum += power;
            temp /= 10;
        } while (temp > 0);
        System.out.println(n >= 0 && sum == n ? "Armstrong" : "Not Armstrong");
        sc.close();
    }
}
