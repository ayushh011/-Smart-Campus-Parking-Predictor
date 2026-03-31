# Smart Campus Parking Predictor

A command-line Java application designed to predict campus parking availability based on historical data. This project uses a clean object-oriented design and persists its data in a CSV format.

## Features
- **Add Parking Data:** Log new observations (location, day, time, available spots, total spots).
- **Predict Availability:** Calculate expected availability (as a percentage and a categorical label) for a specified location, day, and time using past data.
- **View History:** Display all recorded parking observations stored persistently.

## Project Structure
- `src/smartcampus/ParkingRecord.java` - Represents the parking observation.
- `src/smartcampus/DataManager.java` - Handles file I/O operations (CSV parsing and writing).
- `src/smartcampus/Predictor.java` - Contains logic to calculate average historical availability.
- `src/smartcampus/MainApp.java` - The main console loop and user interface.
- `data/parking_data.csv` - Persistent datastore (created automatically on the first save).

## Getting Started

### Prerequisites
- Java Development Kit (JDK) 8 or higher.

### Compilation
From the root directory of the project, run:
```bash
mkdir bin
javac -d bin src/smartcampus/*.java
```

### Execution
Run the compiled classes with:
```bash
java -cp bin smartcampus.MainApp
```

## How It Works
The prediction logic reads from `parking_data.csv` via the `DataManager`. When a user requests a prediction from the `Predictor`, it matches the requested `Location`, `Day`, and `Time` against historical entries and computes an arithmetic mean of past availability percentages. If no data matches, it returns an "Unknown" status.

## Future Enhancements
- More robust prediction methods (e.g., using weighted averages based on recency).
- Allowing partial matches (e.g., matching ignoring uppercase/lowercase differences, or time-block overlaps).
- Graphical User Interface.
