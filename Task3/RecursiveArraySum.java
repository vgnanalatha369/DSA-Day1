package Task3;

public class RecursiveArraySum {

    static int calculateSum(int[] arr, int index) {
        if (index == arr.length) {
            return 0;
        }

        return arr[index] + calculateSum(arr, index + 1);
    }

    public static void main(String[] args) {
        int[] arr = {10, 20, 30, 40, 50};

        int sum = calculateSum(arr, 0);

        System.out.println("Sum: " + sum);
    }
}