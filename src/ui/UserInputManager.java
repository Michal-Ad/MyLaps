package ui;

import java.util.Random;
import java.util.Scanner;

/**
 * Manages user interactions and prompts in the console.
 * @author Michal Ad // TODO: Add details
 */

public class UserInputManager {

    Scanner reader = new Scanner(System.in);
    private final Random random = new Random();

    // TODO: Add description
    public int promptUserForMode() {
        System.out.println("========================================");
        System.out.println("  Welcome to the MYLAPS Race Simulator! ");
        System.out.println("========================================");
        System.out.println("Please choose an option:");
        System.out.println("1. Run simulation");
        System.out.println("2. Use data from 'karttimes.csv' file");
        System.out.print("Enter your choice (1 or 2): ");

        int choice = reader.nextInt();

        // TODO: If stimulation, ask the user more questions
        return choice;
    }

    // TODO: Add description
    public int promptForNumberOfDrivers() {
        System.out.print("How many drivers do you want in the race? (2 to 5): ");
        // TODO: What if the user's input is not an int
        int drivers = reader.nextInt();

        if (drivers >= 2 && drivers <= 5) {
            return drivers;
        }

        // If the user choose a number out of the range, we try again
        System.out.print("Invalid range! Please try again (2 to 5): ");
        drivers = reader.nextInt();

        if (drivers >= 2 && drivers <= 5) {
            return drivers;
        }

        // If out of range in the 2nd time - we choose for him randomly
        int randomDrivers = random.nextInt(4) + 2; // Random number, 2-5
        System.out.println("Invalid input again. System chose " + randomDrivers + " drivers for you automatically.");
        return randomDrivers;
    }

    // TODO: Add description
    public int promptForNumberOfLaps() {
        System.out.print("How many laps do you want in the race? (1 to 20): ");
        // TODO: What if the user's input is not an int
        int laps = reader.nextInt();

        if (laps >= 1 && laps <= 20) {
            return laps;
        }

        // If the user choose a number out of the range, we try again
        System.out.print("Invalid range! Please try again (1 to 20): ");
        laps = reader.nextInt();

        if (laps >= 1 && laps <= 20) {
            return laps;
        }

        // If out of range in the 2nd time - we choose for him randomly
        int randomLaps = random.nextInt(20) + 1; // Random number, 2-20
        String lapWord = (randomLaps == 1) ? "lap" : "laps";
        System.out.println("Invalid input again. System chose " + randomLaps + " " + lapWord + " for you automatically.");
        return randomLaps;
    }

}
