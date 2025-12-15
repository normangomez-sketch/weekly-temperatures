import java.util.ArrayList;
import java.util.Locale;
import java.util.Scanner;

public class WeeklyTemperaturesApp {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Two parallel lists: day at index i matches temperature at index i.
        ArrayList<String> days = new ArrayList<>();
        ArrayList<Double> temps = new ArrayList<>();

        // Preload days in a fixed order so indexing stays consistent.
        days.add("Monday");
        days.add("Tuesday");
        days.add("Wednesday");
        days.add("Thursday");
        days.add("Friday");
        days.add("Saturday");
        days.add("Sunday");

        // Preload placeholder temperatures so temps.set(i, value) is safe.
        for (int i = 0; i < days.size(); i++) {
            temps.add(0.0);
        }

        System.out.println("Weekly Temperatures");
        System.out.println("Enter the daily average temperature for each day.");
        System.out.println();

        // Data entry loop: prompt once per day and store at the same index.
        for (int i = 0; i < days.size(); i++) {
            double t = readDouble(scanner, "Enter average temperature for " + days.get(i) + ": ");
            temps.set(i, t);
        }

        System.out.println();
        System.out.println("Data saved.");
        System.out.println();

        // Query loop: user can request a day, "week", or "exit".
        while (true) {
            System.out.print("Enter a day (Monday-Sunday), 'week', or 'exit': ");
            String input = scanner.nextLine().trim();

            // Decision: end program.
            if (input.equalsIgnoreCase("exit")) {
                System.out.println("Goodbye.");
                break;
            }

            // Decision: show the full week and weekly average.
            if (input.equalsIgnoreCase("week")) {
                printWeek(days, temps);
                System.out.println();
                continue;
            }

            // Otherwise treat input as a day name and look it up (case-insensitive).
            int index = indexOfDay(days, input);

            if (index != -1) {
                // Display formatting only: keep stored values numeric; add °F at print time.
                System.out.printf(Locale.US, "%s: %.1f\u00B0F%n", days.get(index), temps.get(index));
            } else {
                System.out.println("Invalid entry. Please enter a valid day (Monday-Sunday), 'week', or 'exit'.");
            }

            System.out.println();
        }

        scanner.close();
    }

    // Reads a numeric temperature safely; repeats until valid double is entered.
    private static double readDouble(Scanner scanner, String prompt) {
        while (true) {
            System.out.print(prompt);
            String line = scanner.nextLine().trim();
            try {
                return Double.parseDouble(line);
            } catch (NumberFormatException ex) {
                System.out.println("Invalid number. Please try again.");
            }
        }
    }

    // Finds the day index in the days list; returns -1 if the day is not recognized.
    private static int indexOfDay(ArrayList<String> days, String userInput) {
        for (int i = 0; i < days.size(); i++) {
            if (days.get(i).equalsIgnoreCase(userInput.trim())) {
                return i;
            }
        }
        return -1;
    }

    // Prints each day with its temperature and computes the weekly average.
    private static void printWeek(ArrayList<String> days, ArrayList<Double> temps) {
        double sum = 0.0;

        System.out.println("Weekly Temperatures:");
        for (int i = 0; i < days.size(); i++) {
            double t = temps.get(i);
            sum += t;
            System.out.printf(Locale.US, "%s: %.1f\u00B0F%n", days.get(i), t);
        }

        double avg = sum / days.size();
        System.out.printf(Locale.US, "Weekly average: %.1f\u00B0F%n", avg);
    }
}