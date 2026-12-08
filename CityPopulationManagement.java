
import java.util.Map;
import java.util.Scanner;
import java.util.TreeMap;

public class CityPopulationManagement {

    static TreeMap<String, Long> cities = new TreeMap<>();
    static Scanner sc = new Scanner(System.in);

    static void addCity() {
        System.out.print("Enter City Name: ");
        String city = sc.nextLine();

        if (cities.containsKey(city)) {
            System.out.println("City already exists!");
            return;
        }

        System.out.print("Enter Population: ");
        long population = sc.nextLong();
        sc.nextLine();

        if (population < 0) {
            System.out.println("Population cannot be negative!");
            return;
        }

        cities.put(city, population);
        System.out.println("City added successfully!");
    }

    static void updatePopulation() {
        System.out.print("Enter City Name: ");
        String city = sc.nextLine();

        if (cities.containsKey(city)) {
            System.out.print("Enter New Population: ");
            long population = sc.nextLong();
            sc.nextLine();

            if (population < 0) {
                System.out.println("Invalid population!");
                return;
            }

            cities.put(city, population);
            System.out.println("Population updated successfully!");
        } else {
            System.out.println("City not found!");
        }
    }

    static void displayCities() {
        if (cities.isEmpty()) {
            System.out.println("No city records available!");
            return;
        }

        System.out.println("Cities in Alphabetical Order:");

        for (Map.Entry<String, Long> entry : cities.entrySet()) {
            System.out.println(entry.getKey() + " - "
                    + entry.getValue());
        }
    }

    static void highestPopulation() {
        if (cities.isEmpty()) {
            System.out.println("No city records available!");
            return;
        }

        String highestCity = "";
        long highest = -1;

        for (Map.Entry<String, Long> entry : cities.entrySet()) {
            if (entry.getValue() > highest) {
                highest = entry.getValue();
                highestCity = entry.getKey();
            }
        }

        System.out.println("City with Highest Population: " + highestCity);
        System.out.println("Population: " + highest);
    }

    static void displayAbove10Lakh() {
        boolean found = false;

        System.out.println("Cities with Population Above 10 Lakh:");

        for (Map.Entry<String, Long> entry : cities.entrySet()) {
            if (entry.getValue() > 1000000) {
                System.out.println(entry.getKey() + " - "
                        + entry.getValue());
                found = true;
            }
        }

        if (!found) {
            System.out.println("No cities found!");
        }
    }

    public static void main(String[] args) {
        while (true) {
            System.out.println("\n===== CITY POPULATION MANAGEMENT =====");
            System.out.println("1. Add City");
            System.out.println("2. Update Population");
            System.out.println("3. Display Cities Alphabetically");
            System.out.println("4. Find Highest Population City");
            System.out.println("5. Display Cities Above 10 Lakh");
            System.out.println("6. Exit");

            System.out.print("Enter Choice: ");
            int choice = Integer.parseInt(sc.nextLine());

            switch (choice) {
                case 1: addCity(); break;
                case 2: updatePopulation(); break;
                case 3: displayCities(); break;
                case 4: highestPopulation(); break;
                case 5: displayAbove10Lakh(); break;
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
