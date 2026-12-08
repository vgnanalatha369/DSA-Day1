import java.util.Scanner;
public class Q06DuplicatesBruteForce {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt(); int[] a = new int[n];
        for (int i = 0; i < n; i++) a[i] = sc.nextInt();
        boolean found = false;
        for (int i = 0; i < n; i++)
            for (int j = i + 1; j < n; j++)
                if (a[i] == a[j]) found = true;
        System.out.println(found ? "Duplicates Found" : "No Duplicates");
        sc.close();
    }
}
