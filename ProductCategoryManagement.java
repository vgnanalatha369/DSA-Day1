
import java.util.Scanner;
import java.util.TreeSet;

public class ProductCategoryManagement {

    static TreeSet<String> categories = new TreeSet<>();
    static Scanner sc = new Scanner(System.in);

    static void addCategory() {
        System.out.print("Enter Category Name: ");
        String category = sc.nextLine();

        if (categories.add(category)) {
            System.out.println("Category added successfully!");
        } else {
            System.out.println("Category already exists!");
        }
    }

    static void displayCategories() {
        if (categories.isEmpty()) {
            System.out.println("No categories available!");
            return;
        }

        System.out.println("Categories in Alphabetical Order:");
        for (String category : categories) {
            System.out.println(category);
        }
    }

    static void searchCategory() {
        System.out.print("Enter Category to Search: ");
        String category = sc.nextLine();

        if (categories.contains(category)) {
            System.out.println("Category found!");
        } else {
            System.out.println("Category not found!");
        }
    }

    static void removeCategory() {
        System.out.print("Enter Category to Remove: ");
        String category = sc.nextLine();

        if (categories.remove(category)) {
            System.out.println("Category removed successfully!");
        } else {
            System.out.println("Category not found!");
        }
    }

    static void displayFirstLast() {
        if (categories.isEmpty()) {
            System.out.println("No categories available!");
            return;
        }

        System.out.println("First Category: " + categories.first());
        System.out.println("Last Category: " + categories.last());
    }

    public static void main(String[] args) {
        while (true) {
            System.out.println("\n===== PRODUCT CATEGORY MANAGEMENT =====");
            System.out.println("1. Add Category");
            System.out.println("2. Display Categories");
            System.out.println("3. Search Category");
            System.out.println("4. Remove Category");
            System.out.println("5. Display First and Last Category");
            System.out.println("6. Exit");

            System.out.print("Enter Choice: ");
            int choice = Integer.parseInt(sc.nextLine());

            switch (choice) {
                case 1: addCategory(); break;
                case 2: displayCategories(); break;
                case 3: searchCategory(); break;
                case 4: removeCategory(); break;
                case 5: displayFirstLast(); break;
                case 6:
                    System.out.println("Application Closed!");
                    sc.close();
                    return;
                default:
                    System.out.println("Invalid Choice!");
            }
        }
    }
}
