package Task3;

public class CountGreaterElements {
    public static void main(String[] args) {
        int[] arr = {10, 25, 30, 15, 40};
        int target = 20;
        int count = 0;

        for (int i = 0; i < arr.length; i++) {
            if (arr[i] > target) {
                count++;
            }
        }

        System.out.println("Count: " + count);
    }
}