import java.util.*;
public class Q10FrequencyOptimized {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt(); Map<Integer, Integer> frequency = new HashMap<>();
        for (int i = 0; i < n; i++) { int x = sc.nextInt(); frequency.put(x, frequency.getOrDefault(x, 0) + 1); }
        int q = sc.nextInt();
        while (q-- > 0) System.out.println(frequency.getOrDefault(sc.nextInt(), 0));
        sc.close();
    }
}
