import java.util.Scanner;
public class Q08MissingNumberBruteForce {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt(); int[] a = new int[n - 1];
        for (int i = 0; i < n - 1; i++) a[i] = sc.nextInt();
        int missing = -1;
        for (int x = 1; x <= n; x++) {
            boolean found = false;
            for (int v : a) if (v == x) { found = true; break; }
            if (!found) { missing = x; break; }
        }
        System.out.println(missing);
        sc.close();
    }
}
