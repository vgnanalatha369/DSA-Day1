import java.util.Scanner;
public class Q23VowelCountBruteForce {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String s = sc.nextLine().toLowerCase(); int count = 0;
        char[] vowels = {'a','e','i','o','u'};
        for (int i = 0; i < s.length(); i++)
            for (char v : vowels) if (s.charAt(i) == v) count++;
        System.out.println(count);
        sc.close();
    }
}
