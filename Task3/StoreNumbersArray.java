package Task3;

public class StoreNumbersArray {
    public static void main(String[] args) {
        int n = 5;
        int[] arr = new int[n];

        for (int i = 0; i < n; i++) {
            arr[i] = i + 1;
        }

        for (int i = 0; i < n; i++) {
            System.out.println(arr[i]);
        }
    }
}