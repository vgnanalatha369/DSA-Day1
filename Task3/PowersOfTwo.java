package Task3;

public class PowersOfTwo {
    public static void main(String[] args) {
        int n = 100;
        int power = 1;

        while (power <= n) {
            System.out.println(power);
            power = power * 2;
        }
    }
}