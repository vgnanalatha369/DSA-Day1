package BasicComplexities;

public class LinearSearch {
    public static void main(String[] args) {

        int[] arr = {10, 20, 30, 40, 50};

        int search = 30;
        int found = -1;

        for (int i = 0; i < arr.length; i++) {

            if (arr[i] == search) {
                found = i;
                break;
            }
        }

        if (found != -1) {
            System.out.println("Element Found at Index: " + found);
        } else {
            System.out.println("Element Not Found");
        }
    }
}