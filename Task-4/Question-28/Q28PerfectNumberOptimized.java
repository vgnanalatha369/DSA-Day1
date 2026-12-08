import java.util.Scanner;
public class Q28PerfectNumberOptimized {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt(); long sum = 1;
        if (n <= 1) sum = 0;
        for (int i = 2; i <= n / i; i++) {
            if (n % i == 0) { sum += i; if (i != n / i) sum += n / i; }
        }
        System.out.println(n > 1 && sum == n ? "Perfect Number" : "Not Perfect Number");
        sc.close();
    }
}
