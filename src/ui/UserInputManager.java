package ui;

import java.util.Scanner;

/**
 * Manages user interactions and prompts in the console.
 * @author Michal Ad // TODO: Add details
 */

public class UserInputManager {

    public int promptUserForMode() {
        Scanner reader = new Scanner(System.in);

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
}
