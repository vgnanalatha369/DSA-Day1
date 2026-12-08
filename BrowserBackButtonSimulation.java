
import java.util.Scanner;
import java.util.Stack;

public class BrowserBackButtonSimulation {

    static Stack<String> history = new Stack<>();
    static String currentPage = null;
    static Scanner sc = new Scanner(System.in);

    static void visitWebsite() {
        System.out.print("Enter Website URL: ");
        String url = sc.nextLine();

        if (currentPage != null) {
            history.push(currentPage);
        }

        currentPage = url;

        System.out.println("Website opened: " + currentPage);
    }

    static void goBack() {
        if (history.isEmpty()) {
            System.out.println("No previous page available!");
        } else {
            currentPage = history.pop();

            System.out.println("Navigated Back Successfully!");
            System.out.println("Current Page: " + currentPage);
        }
    }

    static void displayCurrentPage() {
        if (currentPage == null) {
            System.out.println("No website opened!");
        } else {
            System.out.println("Current Page: " + currentPage);
        }
    }

    static void displayHistory() {
        if (history.isEmpty()) {
            System.out.println("No previous browsing history!");
            return;
        }

        System.out.println("Previous Browsing History:");

        for (int i = history.size() - 1; i >= 0; i--) {
            System.out.println(history.get(i));
        }
    }

    public static void main(String[] args) {
        while (true) {
            System.out.println("\n===== BROWSER BACK BUTTON =====");
            System.out.println("1. Visit Website");
            System.out.println("2. Go Back");
            System.out.println("3. Display Current Page");
            System.out.println("4. Display Browsing History");
            System.out.println("5. Exit");

            System.out.print("Enter Choice: ");
            int choice = Integer.parseInt(sc.nextLine());

            switch (choice) {
                case 1: visitWebsite(); break;
                case 2: goBack(); break;
                case 3: displayCurrentPage(); break;
                case 4: displayHistory(); break;
                case 5:
                    System.out.println("Browser Closed!");
                    sc.close();
                    return;
                default:
                    System.out.println("Invalid Choice!");
            }
        }
    }
}
