import java.util.*;
public class Q14ArrayIntersectionOptimized {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt(); Set<Integer> first = new HashSet<>();
        for (int i = 0; i < n; i++) first.add(sc.nextInt());
        int m = sc.nextInt(); Set<Integer> common = new LinkedHashSet<>();
        for (int i = 0; i < m; i++) { int x = sc.nextInt(); if (first.contains(x)) common.add(x); }
        System.out.println(common);
        sc.close();
    }
}
