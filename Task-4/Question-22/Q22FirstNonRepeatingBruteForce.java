import java.util.Scanner;
public class Q22FirstNonRepeatingBruteForce {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String s = sc.nextLine(); char answer = 0;
        for (int i = 0; i < s.length(); i++) {
            int count = 0;
            for (int j = 0; j < s.length(); j++) if (s.charAt(i) == s.charAt(j)) count++;
            if (count == 1) { answer = s.charAt(i); break; }
        }
        System.out.println(answer == 0 ? "No non-repeating character" : answer);
        sc.close();
    }
}
