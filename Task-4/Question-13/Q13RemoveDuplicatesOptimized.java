import java.util.*;
public class Q13RemoveDuplicatesOptimized {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt(); int[] a = new int[n];
        for (int i = 0; i < n; i++) a[i] = sc.nextInt();
        if (n == 0) { System.out.println("[]"); sc.close(); return; }
        int k = 1;
        for (int i = 1; i < n; i++) if (a[i] != a[k - 1]) a[k++] = a[i];
        System.out.println(Arrays.toString(Arrays.copyOf(a, k)));
        sc.close();
    }
}
