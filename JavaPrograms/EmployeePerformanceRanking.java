package JavaPrograms;


import java.util.Scanner;

public class EmployeePerformanceRanking {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of employees: ");
        int n = sc.nextInt();

        int[] arr = new int[n];

        System.out.println("Enter performance scores:");
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        int highest = Integer.MIN_VALUE;
        int secondHighest = Integer.MIN_VALUE;

        for (int i = 0; i < n; i++) {
            if (arr[i] > highest) {
                secondHighest = highest;
                highest = arr[i];
            } else if (arr[i] > secondHighest && arr[i] < highest) {
                secondHighest = arr[i];
            }
        }

        if (secondHighest == Integer.MIN_VALUE) {
            System.out.println("Second highest distinct score does not exist.");
        } else {
            System.out.println("Second Highest Score: " + secondHighest);
        }

        sc.close();
    }
}
