package JavaPrograms;


import java.util.Arrays;
import java.util.Scanner;

public class HospitalPatientIDVerification {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of patients: ");
        int n = sc.nextInt();

        int[] arr = new int[n];

        System.out.println("Enter patient IDs:");
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        Arrays.sort(arr);

        System.out.print("Enter patient ID to search: ");
        int key = sc.nextInt();

        int low = 0;
        int high = n - 1;
        int found = -1;

        while (low <= high) {
            int mid = low + (high - low) / 2;

            if (arr[mid] == key) {
                found = mid;
                break;
            } else if (arr[mid] < key) {
                low = mid + 1;
            } else {
                high = mid - 1;
            }
        }

        if (found != -1) {
            System.out.println("Patient ID exists.");
            System.out.println("Index: " + found);
        } else {
            System.out.println("Patient ID does not exist.");
        }

        sc.close();
    }
}
