import java.util.*;
public class Q06DuplicatesOptimized {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt(); Set<Integer> seen = new HashSet<>();
        boolean found = false;
        for (int i = 0; i < n; i++) if (!seen.add(sc.nextInt())) found = true;
        System.out.println(found ? "Duplicates Found" : "No Duplicates");
        sc.close();
    }
}
