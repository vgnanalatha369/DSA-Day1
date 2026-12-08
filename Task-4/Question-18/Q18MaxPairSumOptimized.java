import java.util.Scanner;
public class Q18MaxPairSumOptimized {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt(); long first = Long.MIN_VALUE, second = Long.MIN_VALUE;
        for (int i = 0; i < n; i++) {
            int x = sc.nextInt();
            if (x >= first) { second = first; first = x; }
            else if (x > second) second = x;
        }
        System.out.println(n < 2 ? "Need at least two elements" : first + second);
        sc.close();
    }
}
