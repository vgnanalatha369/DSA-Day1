import java.util.Scanner;
public class Q10FrequencyBruteForce {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt(); int[] a = new int[n];
        for (int i = 0; i < n; i++) a[i] = sc.nextInt();
        int target = sc.nextInt(), count = 0;
        for (int x : a) if (x == target) count++;
        System.out.println(count);
        sc.close();
    }
}
