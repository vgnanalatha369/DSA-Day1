import java.util.Scanner;
public class Q19MaximumSubarrayOptimized {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        if (n == 0) { System.out.println("Empty array"); sc.close(); return; }
        long current = sc.nextInt(), best = current;
        for (int i = 1; i < n; i++) { long x = sc.nextInt(); current = Math.max(x, current + x); best = Math.max(best, current); }
        System.out.println(best);
        sc.close();
    }
}
