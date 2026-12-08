import java.util.Scanner;
public class Q08MissingNumberOptimized {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt(); long expected = (long)n * (n + 1) / 2, actual = 0;
        for (int i = 0; i < n - 1; i++) actual += sc.nextInt();
        System.out.println(expected - actual);
        sc.close();
    }
}
