package smartcampus;

import java.io.*;
import java.util.ArrayList;
import java.util.List;

/**
 * Handles the loading and saving of parking data to a CSV file.
 */
public class DataManager {
    private String filePath;

    public DataManager(String filePath) {
        this.filePath = filePath;
        // Ensure parent directories exist
        File file = new File(filePath);
        if (file.getParentFile() != null) {
            file.getParentFile().mkdirs();
        }
    }

    /**
     * Loads the history of parking records from the CSV file.
     */
    public List<ParkingRecord> loadHistory() {
        List<ParkingRecord> records = new ArrayList<>();
        File file = new File(filePath);
        
        if (!file.exists()) {
            return records;
        }

        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
            String line;
            boolean firstLine = true;
            while ((line = reader.readLine()) != null) {
                // Skip header line
                if (firstLine) {
                    firstLine = false;
                    if (line.toLowerCase().contains("location")) {
                        continue;
                    }
                }
                if (!line.trim().isEmpty()) {
                    try {
                        records.add(ParkingRecord.fromCsv(line));
                    } catch (Exception e) {
                        System.err.println("Warning: Could not parse line: " + line);
                    }
                }
            }
        } catch (IOException e) {
            System.err.println("Error reading the data file: " + e.getMessage());
        }

        return records;
    }

    /**
     * Saves a single new record to the CSV file.
     */
    public void saveRecord(ParkingRecord record) {
        boolean append = true;
        File file = new File(filePath);
        boolean isNewFile = !file.exists();

        try (BufferedWriter writer = new BufferedWriter(new FileWriter(file, append))) {
            if (isNewFile) {
                // Write header
                writer.write("Location,Day,Time,AvailableSpots,TotalSpots");
                writer.newLine();
            }
            writer.write(record.toCsv());
            writer.newLine();
        } catch (IOException e) {
            System.err.println("Error writing to the data file: " + e.getMessage());
        }
    }
}
