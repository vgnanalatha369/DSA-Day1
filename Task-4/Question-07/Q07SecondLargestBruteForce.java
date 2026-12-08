import java.util.*;
public class Q07SecondLargestBruteForce {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt(); int[] a = new int[n];
        for (int i = 0; i < n; i++) a[i] = sc.nextInt();
        Arrays.sort(a);
        int i = n - 1;
        while (i > 0 && a[i] == a[n - 1]) i--;
        if (i < 0 || n < 2 || a[i] == a[n - 1]) System.out.println("No second-largest distinct element");
        else System.out.println(a[i]);
        sc.close();
    }
}
