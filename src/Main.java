//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
import model.Driver;
import model.RaceResult;
import parser.CsvParser;
import service.RaceCalculator;
import ui.UserInputManager;

import java.util.List;

public class Main {
    public static void main(String[] args) {
        UserInputManager inputManager = new UserInputManager();
        int userChoice = inputManager.promptUserForMode();

        if (userChoice == 1) {
            int numberOfDrivers = inputManager.promptForNumberOfDrivers();
            int numberOfLaps = inputManager.promptForNumberOfLaps();
            System.out.println("Starting simulation with " + numberOfDrivers + " drivers and " + numberOfLaps + " " + (numberOfLaps == 1 ? "lap" : "laps") + "...");
            // TODO: Add logic for taking the numbers into CSV file
        } else {
            System.out.println("Loading data from CSV file...");
            CsvParser parser = new CsvParser();
            List<Driver> drivers = parser.parseCsv("karttimes.csv"); // ודאי שהקובץ בתיקיית הפרויקט

            RaceCalculator calculator = new RaceCalculator();
            RaceResult result = calculator.getFastestResult(drivers);

            // TODO: change to actual message
            if (result != null) {
                System.out.println("🏆 Winner Found! Kart #" + result.getKartNumber() +
                        " with a time of " + result.getFastestLap().getDurationInSeconds() + " seconds.");
            } else {
                System.out.println("Could not calculate race results.");
            }
        }
    }
}
