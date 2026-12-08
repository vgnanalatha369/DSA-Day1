import java.util.Scanner;
public class Q25StringPalindromeBruteForce {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String s = sc.nextLine(), reversed = "";
        for (int i = s.length() - 1; i >= 0; i--) reversed += s.charAt(i);
        System.out.println(s.equalsIgnoreCase(reversed) ? "Palindrome" : "Not Palindrome");
        sc.close();
    }
}
