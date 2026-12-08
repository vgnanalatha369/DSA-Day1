import java.util.*;
public class Q12ReverseArrayBruteForce {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt(); int[] a = new int[n], reversed = new int[n];
        for (int i = 0; i < n; i++) a[i] = sc.nextInt();
        for (int i = 0; i < n; i++) reversed[i] = a[n - 1 - i];
        System.out.println(Arrays.toString(reversed));
        sc.close();
    }
}
