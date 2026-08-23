package service;

import model.Driver;
import model.Lap;
import model.RaceResult;

import java.util.List;

/**
 * Calculates race statistics and determines the winning drivers and lap times.
 */
public class RaceCalculator {

    /**
     * Finds the absolute fastest lap across all drivers in the race.
     *
     * @param driversList The list of all drivers participating in the race.
     * @return A RaceResult containing the winning kart number and its fastest lap, or null if no valid laps exist.
     */
    public RaceResult getFastestResult(List<Driver> driversList) {
        if (driversList == null || driversList.isEmpty()) {
            return null;
        }

        Driver winningDriver = null;
        Lap fastestLap = null;

        for (Driver driver : driversList) {
            Lap currentFastestLap = driver.getFastestLap();

            // Skip drivers who haven't completed any laps
            if (currentFastestLap == null) {
                continue;
            }

            // Check if this is the overall fastest lap found so far
            if (fastestLap == null || currentFastestLap.getDurationInSeconds() < fastestLap.getDurationInSeconds()) {
                winningDriver = driver;
                fastestLap = currentFastestLap;
            }
        }

        if (winningDriver == null) {
            return null;
        }

        return new RaceResult(winningDriver.getKartNumber(), fastestLap);
    }
}