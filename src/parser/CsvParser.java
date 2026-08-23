package parser;

import model.Driver;
import model.Lap;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.time.LocalTime;
import java.time.temporal.ChronoUnit;
import java.util.*;

/**
 * Parses CSV files containing race data and transforms raw records into structured Driver and Lap objects.
 */
public class CsvParser {

    /**
     * Parses the CSV file containing kart passing times and builds a list of drivers with their laps.
     *
     * @param filePath The path to the CSV file.
     * @return A list of Driver objects containing all calculated laps.
     */
    public List<Driver> parseCsv(String filePath) {
        Map<String, Driver> driversMap = new HashMap<>();

        try (BufferedReader br = new BufferedReader(new FileReader(filePath))) {
            String line;
            boolean isHeader = true;

            while ((line = br.readLine()) != null) {
                // Skip CSV - (kart,passingtime)
                if (isHeader) {
                    isHeader = false;
                    continue;
                }

                String[] parts = line.split(",");
                if (parts.length < 2) continue; // skip empty/bad lines

                String kartNumber = parts[0].trim();
                LocalTime currentTime = LocalTime.parse(parts[1].trim());

                // Case 1: First time we see this driver (Start line)
                if (!driversMap.containsKey(kartNumber)) {
                    Driver newDriver = new Driver(kartNumber);
                    newDriver.setLastPassingTime(currentTime);
                    driversMap.put(kartNumber, newDriver);
                // Case 2: Driver already exists, meaning they completed a lap
                } else {
                    Driver driver = driversMap.get(kartNumber);

                    int lapNumber = driver.getLaps().size() + 1;
                    String startTime = driver.getLastPassingTime().toString();
                    long duration = ChronoUnit.SECONDS.between(driver.getLastPassingTime(), currentTime);

                    Lap newLap = new Lap(lapNumber, startTime, duration);
                    driver.addLap(newLap);

                    // Update last passing time for the next lap
                    driver.setLastPassingTime(currentTime);
                }

            }
        } catch (IOException e) {
            e.printStackTrace();
        }

        return new ArrayList<>(driversMap.values());
    }
}