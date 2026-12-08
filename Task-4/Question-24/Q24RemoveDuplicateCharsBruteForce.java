import java.util.Scanner;
public class Q24RemoveDuplicateCharsBruteForce {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String s = sc.nextLine(), result = "";
        for (int i = 0; i < s.length(); i++) {
            boolean exists = false;
            for (int j = 0; j < result.length(); j++) if (result.charAt(j) == s.charAt(i)) exists = true;
            if (!exists) result += s.charAt(i);
        }
        System.out.println(result);
        sc.close();
    }
}
