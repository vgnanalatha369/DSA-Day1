import java.util.Scanner;
public class Q21AnagramBruteForce {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String a = sc.next(), b = sc.next();
        boolean ok = a.length() == b.length();
        for (int i = 0; ok && i < a.length(); i++) {
            int ca = 0, cb = 0;
            for (int j = 0; j < a.length(); j++) if (a.charAt(j) == a.charAt(i)) ca++;
            for (int j = 0; j < b.length(); j++) if (b.charAt(j) == a.charAt(i)) cb++;
            if (ca != cb) ok = false;
        }
        System.out.println(ok ? "Anagrams" : "Not Anagrams");
        sc.close();
    }
}
