package Task3;

public class RepeatedNumberPattern {
    public static void main(String[] args) {
        int n = 4;

        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= n; j++) {
                System.out.print((j - 1) % 3 + 1 + " ");
            }

            System.out.println();
        }
    }
}