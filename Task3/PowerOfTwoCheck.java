package Task3;

public class PowerOfTwoCheck {
    public static void main(String[] args) {
        int num = 16;

        if (num <= 0) {
            System.out.println("Not a power of 2");
        } else {
            while (num % 2 == 0) {
                num = num / 2;
            }

            if (num == 1) {
                System.out.println("Power of 2");
            } else {
                System.out.println("Not a power of 2");
            }
        }
    }
}