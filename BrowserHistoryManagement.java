
import java.util.LinkedList;
import java.util.Scanner;

public class BrowserHistoryManagement {

    static LinkedList<String> history = new LinkedList<>();
    static Scanner sc = new Scanner(System.in);

    static void addWebsite() {
        System.out.print("Enter Website URL: ");
        String url = sc.nextLine();

        history.add(url);

        System.out.println("Website visited successfully!");
    }

    static void displayHistory() {
        if (history.isEmpty()) {
            System.out.println("Browser history is empty!");
            return;
        }

        System.out.println("\n===== BROWSING HISTORY =====");

        for (int i = 0; i < history.size(); i++) {
            System.out.println((i + 1) + ". " + history.get(i));
        }
    }

    static void removeWebsite() {
        System.out.print("Enter URL to remove: ");
        String url = sc.nextLine();

        if (history.remove(url)) {
            System.out.println("Website removed successfully!");
        } else {
            System.out.println("Website not found in history!");
        }
    }

    static void recentlyVisited() {
        if (history.isEmpty()) {
            System.out.println("No websites visited yet!");
        } else {
            System.out.println("Most Recently Visited Website: "
                    + history.getLast());
        }
    }

    static void clearHistory() {
        if (history.isEmpty()) {
            System.out.println("Browser history is already empty!");
        } else {
            history.clear();
            System.out.println("Complete browsing history cleared!");
        }
    }

    public static void main(String[] args) {

        while (true) {
            System.out.println("\n===== BROWSER HISTORY MANAGEMENT =====");
            System.out.println("1. Add Visited Website");
            System.out.println("2. Display Browsing History");
            System.out.println("3. Remove Particular URL");
            System.out.println("4. Recently Visited Website");
            System.out.println("5. Clear Complete History");
            System.out.println("6. Exit");

            System.out.print("Enter your choice: ");
            int choice = Integer.parseInt(sc.nextLine());

            switch (choice) {
                case 1:
                    addWebsite();
                    break;

                case 2:
                    displayHistory();
                    break;

                case 3:
                    removeWebsite();
                    break;

                case 4:
                    recentlyVisited();
                    break;

                case 5:
                    clearHistory();
                    break;

                case 6:
                    System.out.println("Browser History Management Closed!");
                    sc.close();
                    return;

                default:
                    System.out.println("Invalid choice! Try again.");
            }
        }
    }
}
