import java.util.*;
public class Q13RemoveDuplicatesBruteForce {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt(); int[] a = new int[n], temp = new int[n]; int k = 0;
        for (int i = 0; i < n; i++) a[i] = sc.nextInt();
        for (int x : a) {
            boolean exists = false;
            for (int j = 0; j < k; j++) if (temp[j] == x) { exists = true; break; }
            if (!exists) temp[k++] = x;
        }
        System.out.println(Arrays.toString(Arrays.copyOf(temp, k)));
        sc.close();
    }
}
