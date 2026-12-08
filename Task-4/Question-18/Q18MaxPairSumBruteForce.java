import java.util.Scanner;
public class Q18MaxPairSumBruteForce {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt(); int[] a = new int[n];
        for (int i = 0; i < n; i++) a[i] = sc.nextInt();
        if (n < 2) { System.out.println("Need at least two elements"); sc.close(); return; }
        long max = Long.MIN_VALUE;
        for (int i = 0; i < n; i++) for (int j = i + 1; j < n; j++) max = Math.max(max, (long)a[i] + a[j]);
        System.out.println(max);
        sc.close();
    }
}
