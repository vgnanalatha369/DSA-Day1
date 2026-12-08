import java.util.Scanner;
public class Q07SecondLargestOptimized {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt(); int largest = 0, second = 0;
        boolean hasLargest = false, hasSecond = false;
        for (int i = 0; i < n; i++) {
            int x = sc.nextInt();
            if (!hasLargest || x > largest) {
                if (hasLargest) { second = largest; hasSecond = true; }
                largest = x; hasLargest = true;
            } else if (x < largest && (!hasSecond || x > second)) {
                second = x; hasSecond = true;
            }
        }
        System.out.println(hasSecond ? second : "No second-largest distinct element");
        sc.close();
    }
}
