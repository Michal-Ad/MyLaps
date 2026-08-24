import model.Driver;
import model.Lap;
import model.RaceResult;
import parser.CsvParser;
import service.CsvCreator;
import service.RaceCalculator;
import ui.UserInputManager;

import java.util.List;

/**
 * Main entry point for the Kart Racing application.
 * Manages user interaction, race simulation/data loading, and displays race results.
 */
public class Main {

    public static void main(String[] args) {
        UserInputManager inputManager = new UserInputManager();
        int userChoice = inputManager.promptUserForMode();

        if (userChoice == 1) {
            int numberOfDrivers = inputManager.promptForNumberOfDrivers();
            int numberOfLaps = inputManager.promptForNumberOfLaps();
            System.out.println("Starting simulation with " + numberOfDrivers + " drivers and " + numberOfLaps + " " + (numberOfLaps == 1 ? "lap" : "laps") + "...");

            // Create the simulator object and generate the race data file
            CsvCreator csvCreator = new CsvCreator();
            csvCreator.generateSimulationCsv(numberOfDrivers, numberOfLaps);
        } else {
            System.out.println("Loading data from CSV file...");
        }

        CsvParser parser = new CsvParser();
        List<Driver> drivers = parser.parseCsv("karttimes.csv");

        RaceCalculator calculator = new RaceCalculator();
        RaceResult result = calculator.getFastestResult(drivers);

        System.out.println("\n--- All Drivers' Best Laps ---");
        for (Driver d : drivers) {
            Lap fastest = d.getFastestLap();
            if (fastest != null) {
                System.out.println("Kart #" + d.getKartNumber() + " -> Best Lap: " + fastest.getDurationInSeconds() + " seconds (Lap #" + fastest.getLapNumber() + ")");
            }
        }

        if (result != null) {
            System.out.println("\n--- Race Results ---");
            System.out.println("Winner Kart Number: #" + result.getKartNumber());
            System.out.println("Fastest Lap Details:");
            System.out.println(" - Lap Number: " + result.getFastestLap().getLapNumber());
            System.out.println(" - Lap Duration: " + result.getFastestLap().getDurationInSeconds() + " seconds");
            System.out.println(" - Start Time: " + result.getFastestLap().getStartTime());
        } else {
            System.out.println("Could not calculate race results.");
        }
    }
}