package BasicComplexities;

public class ArrayElements {
    public static void main(String[] args) {

        int[] arr = {10, 20, 30, 40, 50};

        int first = arr[0];
        int middle = arr[arr.length / 2];
        int last = arr[arr.length - 1];

        System.out.println("First Element: " + first);
        System.out.println("Middle Element: " + middle);
        System.out.println("Last Element: " + last);
    }
}