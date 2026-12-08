import java.util.Scanner;
public class Q21AnagramOptimized {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String a = sc.next(), b = sc.next();
        int[] freq = new int[Character.MAX_VALUE + 1];
        if (a.length() == b.length()) {
            for (int i = 0; i < a.length(); i++) { freq[a.charAt(i)]++; freq[b.charAt(i)]--; }
        }
        boolean ok = a.length() == b.length();
        for (int x : freq) if (x != 0) ok = false;
        System.out.println(ok ? "Anagrams" : "Not Anagrams");
        sc.close();
    }
}
