import java.util.*;
public class Q17PairDifferenceOptimized {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt(); Set<Integer> seen = new HashSet<>();
        int[] a = new int[n]; for (int i = 0; i < n; i++) a[i] = sc.nextInt();
        int k = Math.abs(sc.nextInt()); boolean found = false;
        for (int x : a) {
            if (seen.contains(x - k) || seen.contains(x + k)) found = true;
            seen.add(x);
        }
        System.out.println(found ? "Pair Found" : "Pair Not Found");
        sc.close();
    }
}
