import java.util.Scanner;
public class Q20EquilibriumIndexOptimized {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt(); int[] a = new int[n]; long total = 0;
        for (int i = 0; i < n; i++) { a[i] = sc.nextInt(); total += a[i]; }
        long left = 0; int answer = -1;
        for (int i = 0; i < n; i++) {
            total -= a[i];
            if (left == total) { answer = i; break; }
            left += a[i];
        }
        System.out.println(answer);
        sc.close();
    }
}
