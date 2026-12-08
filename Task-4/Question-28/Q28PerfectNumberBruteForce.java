import java.util.Scanner;
public class Q28PerfectNumberBruteForce {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt(); long sum = 0;
        for (int i = 1; i < n; i++) if (n > 0 && n % i == 0) sum += i;
        System.out.println(n > 1 && sum == n ? "Perfect Number" : "Not Perfect Number");
        sc.close();
    }
}
