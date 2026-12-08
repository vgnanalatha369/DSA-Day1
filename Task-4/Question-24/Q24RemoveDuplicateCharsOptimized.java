import java.util.*;
public class Q24RemoveDuplicateCharsOptimized {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String s = sc.nextLine(); Set<Character> seen = new LinkedHashSet<>();
        for (int i = 0; i < s.length(); i++) seen.add(s.charAt(i));
        StringBuilder result = new StringBuilder();
        for (char c : seen) result.append(c);
        System.out.println(result);
        sc.close();
    }
}
