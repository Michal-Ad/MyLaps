package ui;

import java.util.Random;
import java.util.Scanner;

/**
 * Manages user interactions, console menus, and input validations for the race simulation.
 */
public class UserInputManager {

    private final Scanner reader = new Scanner(System.in);
    private final Random random = new Random();

    /**
     * Prompts the user to choose between running a new simulation or using an existing CSV file.
     *
     * @return The user's choice (1 for simulation, 2 for CSV file).
     */
    public int promptUserForMode() {
        System.out.println("========================================");
        System.out.println("  Welcome to the MYLAPS Race Simulator! ");
        System.out.println("========================================");
        System.out.println("Please choose an option:");
        System.out.println("1. Run simulation");
        System.out.println("2. Use data from 'karttimes.csv' file (make sure the file is in the project folder)");
        System.out.print("Enter your choice (1 or 2): ");

        return reader.nextInt();
    }

    /**
     * Prompts the user to specify the number of drivers participating in the simulated race.
     * Validates the range (2 to 5) and falls back to a random choice if invalid twice.
     *
     * @return The validated number of drivers.
     */
    public int promptForNumberOfDrivers() {
        System.out.print("How many drivers do you want in the race? (2 to 5): ");
        int drivers = reader.nextInt();

        if (drivers >= 2 && drivers <= 5) {
            return drivers;
        }

        System.out.print("Invalid range! Please try again (2 to 5): ");
        drivers = reader.nextInt();

        if (drivers >= 2 && drivers <= 5) {
            return drivers;
        }

        int randomDrivers = random.nextInt(4) + 2;
        System.out.println("Invalid input again. System chose " + randomDrivers + " drivers for you automatically.");
        return randomDrivers;
    }

    /**
     * Prompts the user to specify the number of laps for each driver in the simulated race.
     * Validates the minimum requirement and falls back to a random choice if invalid twice.
     *
     * @return The validated number of laps.
     */
    public int promptForNumberOfLaps() {
        System.out.print("How many laps do you want in the race? (1 to 100): ");
        int laps = reader.nextInt();

        if (laps >= 1 && laps <= 100) {
            return laps;
        }

        System.out.print("Invalid range! Please try again (1 to 100): ");
        laps = reader.nextInt();

        if (laps >= 1 && laps <= 100) {
            return laps;
        }

        int randomLaps = random.nextInt(100) + 1;
        String lapWord = (randomLaps == 1) ? "lap" : "laps";
        System.out.println("Invalid input again. System chose " + randomLaps + " " + lapWord + " for you automatically.");
        return randomLaps;
    }
}