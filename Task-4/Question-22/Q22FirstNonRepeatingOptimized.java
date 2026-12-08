import java.util.Scanner;
public class Q22FirstNonRepeatingOptimized {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String s = sc.nextLine(); int[] freq = new int[Character.MAX_VALUE + 1];
        for (int i = 0; i < s.length(); i++) freq[s.charAt(i)]++;
        char answer = 0;
        for (int i = 0; i < s.length(); i++) if (freq[s.charAt(i)] == 1) { answer = s.charAt(i); break; }
        System.out.println(answer == 0 ? "No non-repeating character" : answer);
        sc.close();
    }
}
