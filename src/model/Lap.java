package model;

/**
 * Represents a single completed lap by a driver.
 * Contains the lap number, the start time of the lap,
 * and the total duration it took to complete in seconds.
 */
public class Lap {
    private int lapNumber;
    private String startTime;
    private long durationInSeconds;

    // Default constructor
    public Lap() {
    }

    // Parameterized constructor
    public Lap(int lapNumber, String startTime, long durationInSeconds) {
        this.lapNumber = lapNumber;
        this.startTime = startTime;
        this.durationInSeconds = durationInSeconds;
    }

    // Getters and Setters
    public int getLapNumber() {
        return lapNumber;
    }

    public void setLapNumber(int lapNumber) {
        this.lapNumber = lapNumber;
    }

    public String getStartTime() {
        return startTime;
    }

    public void setStartTime(String startTime) {
        this.startTime = startTime;
    }

    public long getDurationInSeconds() {
        return durationInSeconds;
    }

    public void setDurationInSeconds(long durationInSeconds) {
        this.durationInSeconds = durationInSeconds;
    }

    @Override
    public String toString() {
        return "Lap{" +
                "lapNumber=" + lapNumber +
                ", startTime='" + startTime + '\'' +
                ", durationInSeconds=" + durationInSeconds +
                '}';
    }
}