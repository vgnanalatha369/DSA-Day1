import java.util.Scanner;
public class Q26GcdOptimized {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        long a = Math.abs((long)sc.nextInt()), b = Math.abs((long)sc.nextInt());
        while (b != 0) { long t = b; b = a % b; a = t; }
        System.out.println(a);
        sc.close();
    }
}
