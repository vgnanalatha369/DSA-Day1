import java.util.Scanner;
public class Q29NaturalSumOptimized {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        long n = sc.nextLong();
        System.out.println(n * (n + 1) / 2);
        sc.close();
    }
}
