
import java.util.ArrayList;
import java.util.Collections;
import java.util.Scanner;

public class MovieWatchlistManagement {

    static ArrayList<String> movies = new ArrayList<>();
    static Scanner sc = new Scanner(System.in);

    static void addMovie() {
        System.out.print("Enter Movie Name: ");
        String name = sc.nextLine();

        for (String movie : movies) {
            if (movie.equalsIgnoreCase(name)) {
                System.out.println("Movie already exists!");
                return;
            }
        }

        movies.add(name);
        System.out.println("Movie added successfully!");
    }

    static void removeMovie() {
        System.out.print("Enter Movie Name to Remove: ");
        String name = sc.nextLine();

        for (int i = 0; i < movies.size(); i++) {
            if (movies.get(i).equalsIgnoreCase(name)) {
                movies.remove(i);
                System.out.println("Movie removed successfully!");
                return;
            }
        }

        System.out.println("Movie not found!");
    }

    static void searchMovie() {
        System.out.print("Enter Movie Name to Search: ");
        String name = sc.nextLine();

        for (String movie : movies) {
            if (movie.equalsIgnoreCase(name)) {
                System.out.println("Movie found: " + movie);
                return;
            }
        }

        System.out.println("Movie not found!");
    }

    static void displayMovies() {
        if (movies.isEmpty()) {
            System.out.println("Watchlist is empty!");
            return;
        }

        System.out.println("Movie Watchlist:");
        for (String movie : movies) {
            System.out.println(movie);
        }
    }

    static void displayAlphabetically() {
        if (movies.isEmpty()) {
            System.out.println("Watchlist is empty!");
            return;
        }

        ArrayList<String> sortedMovies = new ArrayList<>(movies);
        Collections.sort(sortedMovies, String.CASE_INSENSITIVE_ORDER);

        System.out.println("Movies in Alphabetical Order:");
        for (String movie : sortedMovies) {
            System.out.println(movie);
        }
    }

    public static void main(String[] args) {
        while (true) {
            System.out.println("\n===== MOVIE WATCHLIST =====");
            System.out.println("1. Add Movie");
            System.out.println("2. Remove Watched Movie");
            System.out.println("3. Search Movie");
            System.out.println("4. Display All Movies");
            System.out.println("5. Display Alphabetically");
            System.out.println("6. Exit");

            System.out.print("Enter Choice: ");
            int choice = Integer.parseInt(sc.nextLine());

            switch (choice) {
                case 1: addMovie(); break;
                case 2: removeMovie(); break;
                case 3: searchMovie(); break;
                case 4: displayMovies(); break;
                case 5: displayAlphabetically(); break;
                case 6:
                    System.out.println("Watchlist Closed!");
                    sc.close();
                    return;
                default:
                    System.out.println("Invalid Choice!");
            }
        }
    }
}
