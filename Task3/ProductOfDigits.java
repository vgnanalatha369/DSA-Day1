package Task3;

public class ProductOfDigits {
    public static void main(String[] args) {
        int num = 234;
        int product = 1;

        if (num == 0) {
            product = 0;
        } else {
            while (num != 0) {
                int digit = num % 10;
                product = product * digit;
                num = num / 10;
            }
        }

        System.out.println("Product: " + product);
    }
}