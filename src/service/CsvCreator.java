package service;

import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.Random;

/**
 * Responsible for generating simulated race data and writing it to a CSV file.
 */
public class CsvCreator {

    /**
     * Simulates a race by generating timing data for the specified drivers and laps.
     *
     * @param numberOfDrivers The total number of karts participating in the race.
     * @param numberOfLaps    The number of laps each kart needs to complete.
     */
    public void generateSimulationCsv(int numberOfDrivers, int numberOfLaps) {
        String fileName = "karttimes.csv";
        Random random = new Random();

        try (PrintWriter writer = new PrintWriter(new FileWriter(fileName))) {
            writer.println("kart,passingtime");

            for (int driverId = 1; driverId <= numberOfDrivers; driverId++) {
                int hour = 12;
                int minute = 0;
                int second = 0;

                // Write the initial start line passing time (passing 0)
                writer.println(driverId + "," + String.format("%02d:%02d:%02d", hour, minute, second));

                for (int lap = 1; lap <= numberOfLaps; lap++) {
                    // Generate a realistic lap duration between 50 and 90 seconds
                    int lapTimeSeconds = 50 + random.nextInt(41);

                    second += lapTimeSeconds;
                    // Handle minute overflow if seconds exceed 59
                    while (second >= 60) {
                        second -= 60;
                        minute++;
                    }

                    // Handle hour overflow if minutes exceed 59
                    while (minute >= 60) {
                        minute -= 60;
                        hour++;
                    }

                    // TODO: Consider switching to a relative time format (e.g., elapsed seconds from race start)
                    // if races are expected to span across multiple days (beyond 24 hours).
                    while (hour >= 24) {
                        hour -= 24;
                    }

                    writer.println(driverId + "," + String.format("%02d:%02d:%02d", hour, minute, second));
                }
            }

            // Clean user feedback without exposing internal file implementation details
            System.out.println("Race simulation completed successfully.");

        } catch (IOException e) {
            System.out.println("Error running race simulation: " + e.getMessage());
        }
    }
}