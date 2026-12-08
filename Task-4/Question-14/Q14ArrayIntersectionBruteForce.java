import java.util.*;
public class Q14ArrayIntersectionBruteForce {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt(); int[] a = new int[n];
        for (int i = 0; i < n; i++) a[i] = sc.nextInt();
        int m = sc.nextInt(); int[] b = new int[m];
        for (int i = 0; i < m; i++) b[i] = sc.nextInt();
        Set<Integer> common = new LinkedHashSet<>();
        for (int x : a) for (int y : b) if (x == y) common.add(x);
        System.out.println(common);
        sc.close();
    }
}
