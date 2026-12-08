import java.util.*;
public class Q16TwoSumOptimized {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt(); Set<Integer> seen = new HashSet<>();
        int[] a = new int[n]; for (int i = 0; i < n; i++) a[i] = sc.nextInt();
        int target = sc.nextInt(); boolean found = false;
        for (int x : a) { int need = target - x; if (seen.contains(need)) { System.out.println(need + " " + x); found = true; break; } seen.add(x); }
        if (!found) System.out.println("No pair found");
        sc.close();
    }
}
