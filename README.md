# MYLAPS Race Simulator

A Java-based console application that simulates a kart racing event or parses real race timing data from a CSV file to determine the fastest driver and lap.

## Project Structure
- `src/model` - Data classes (`Driver`, `Lap`, `RaceResult`).
- `src/parser` - CSV parsing logic (`CsvParser`).
- `src/service` - Race simulation generation and calculation (`CsvCreator`, `RaceCalculator`).
- `src/ui` - Console user interaction and input validation (`UserInputManager`).

## How to Run
1. Open the project in any Java IDE (e.g., IntelliJ IDEA).
2. Run the `Main.java` file located in `src/Main.java`.
3. Follow the console instructions:
    - Choose **1** to run a new simulation (generates `karttimes.csv` automatically).
    - Choose **2** to load and analyze data from an existing `karttimes.csv` file.