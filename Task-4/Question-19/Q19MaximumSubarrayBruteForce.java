import java.util.Scanner;
public class Q19MaximumSubarrayBruteForce {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt(); int[] a = new int[n];
        for (int i = 0; i < n; i++) a[i] = sc.nextInt();
        long max = Long.MIN_VALUE;
        for (int i = 0; i < n; i++) {
            long sum = 0;
            for (int j = i; j < n; j++) { sum += a[j]; max = Math.max(max, sum); }
        }
        System.out.println(n == 0 ? "Empty array" : max);
        sc.close();
    }
}
