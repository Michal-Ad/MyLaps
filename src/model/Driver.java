package model;

import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;

/**
 * Represents a kart driver in the race.
 * Stores the driver's kart number, their recorded laps,
 * and the last time they crossed the timing line.
 */
public class Driver {
    private String kartNumber;
    private List<Lap> laps;
    private LocalTime lastPassingTime;

    // 1. Default constructor
    public Driver() {
        this.laps = new ArrayList<>();
    }

    // 2. Constructor with kartNumber
    public Driver(String kartNumber) {
        this.kartNumber = kartNumber;
        this.laps = new ArrayList<>();
    }

    // Helper method to add a lap easily
    public void addLap(Lap lap) {
        this.laps.add(lap);
    }

    // Getters and Setters
    public String getKartNumber() {
        return kartNumber;
    }

    public void setKartNumber(String kartNumber) {
        this.kartNumber = kartNumber;
    }

    public List<Lap> getLaps() {
        return laps;
    }

    public void setLaps(List<Lap> laps) {
        this.laps = laps;
    }

    public LocalTime getLastPassingTime() {
        return lastPassingTime;
    }

    public void setLastPassingTime(LocalTime lastPassingTime) {
        this.lastPassingTime = lastPassingTime;
    }
}