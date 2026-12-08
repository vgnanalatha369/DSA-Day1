package Task3;

public class CountDigits {
    public static void main(String[] args) {
        int num = 12345;
        int count = 0;

        if (num == 0) {
            count = 1;
        } else {
            while (num != 0) {
                num = num / 10;
                count++;
            }
        }

        System.out.println("Number of digits: " + count);
    }
}