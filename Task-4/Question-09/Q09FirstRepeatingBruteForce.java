import java.util.Scanner;
public class Q09FirstRepeatingBruteForce {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt(); int[] a = new int[n];
        for (int i = 0; i < n; i++) a[i] = sc.nextInt();
        int answer = -1;
        for (int i = 0; i < n && answer == -1; i++)
            for (int j = i + 1; j < n; j++)
                if (a[i] == a[j]) { answer = a[i]; break; }
        System.out.println(answer == -1 ? "No repeating element" : answer);
        sc.close();
    }
}
