package model;

/**
 * A DTO that holds the result of the race calculation.
 * It pairs the winning kart number with its fastest lap.
 */
public class RaceResult {
    private String kartNumber;
    private Lap fastestLap;

    public RaceResult(String kartNumber, Lap fastestLap) {
        this.kartNumber = kartNumber;
        this.fastestLap = fastestLap;
    }

    public String getKartNumber() {
        return kartNumber;
    }

    public Lap getFastestLap() {
        return fastestLap;
    }
}