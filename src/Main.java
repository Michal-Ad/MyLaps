//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
import ui.UserInputManager;

public class Main {
    public static void main(String[] args) {
        UserInputManager inputManager = new UserInputManager();
        int userChoice = inputManager.promptUserForMode();

        if (userChoice == 1) {
            int numberOfDrivers = inputManager.promptForNumberOfDrivers();
            int numberOfLaps = inputManager.promptForNumberOfLaps();
            System.out.println("Starting simulation with " + numberOfDrivers + " drivers and " + numberOfLaps + " " + (numberOfLaps == 1 ? "lap" : "laps") + "...");
        } else {
            System.out.println("Loading data from CSV file...");
            // TODO: Add reading
        }
    }
}
