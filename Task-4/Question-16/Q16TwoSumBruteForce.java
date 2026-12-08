import java.util.Scanner;
public class Q16TwoSumBruteForce {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt(); int[] a = new int[n];
        for (int i = 0; i < n; i++) a[i] = sc.nextInt();
        int target = sc.nextInt(); boolean found = false;
        for (int i = 0; i < n; i++) for (int j = i + 1; j < n; j++)
            if ((long)a[i] + a[j] == target) { System.out.println(a[i] + " " + a[j]); found = true; }
        if (!found) System.out.println("No pair found");
        sc.close();
    }
}
