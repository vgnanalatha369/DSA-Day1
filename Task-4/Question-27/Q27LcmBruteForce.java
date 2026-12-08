import java.util.Scanner;
public class Q27LcmBruteForce {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int a = Math.abs(sc.nextInt()), b = Math.abs(sc.nextInt());
        if (a == 0 || b == 0) { System.out.println(0); sc.close(); return; }
        long candidate = Math.max(a, b);
        while (candidate % a != 0 || candidate % b != 0) candidate++;
        System.out.println(candidate);
        sc.close();
    }
}
