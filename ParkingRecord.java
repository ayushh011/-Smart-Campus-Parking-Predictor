package smartcampus;

/**
 * Represents a single record of parking availability data.
 */
public class ParkingRecord {
    private String location;
    private String dayOfWeek;
    private String timeOfDay;
    private int availableSpots;
    private int totalSpots;

    public ParkingRecord(String location, String dayOfWeek, String timeOfDay, int availableSpots, int totalSpots) {
        this.location = location;
        this.dayOfWeek = dayOfWeek;
        this.timeOfDay = timeOfDay;
        this.availableSpots = availableSpots;
        this.totalSpots = totalSpots;
    }

    public String getLocation() { return location; }
    public String getDayOfWeek() { return dayOfWeek; }
    public String getTimeOfDay() { return timeOfDay; }
    public int getAvailableSpots() { return availableSpots; }
    public int getTotalSpots() { return totalSpots; }

    /**
     * Calculates the availability percentage.
     * @return percentage from 0.0 to 100.0
     */
    public double getAvailabilityPercentage() {
        if (totalSpots == 0) return 0.0;
        return ((double) availableSpots / totalSpots) * 100.0;
    }

    /**
     * Converts the record to CSV format.
     */
    public String toCsv() {
        return String.join(",", location, dayOfWeek, timeOfDay, 
                           String.valueOf(availableSpots), String.valueOf(totalSpots));
    }

    /**
     * Parses a CSV string into a ParkingRecord object.
     */
    public static ParkingRecord fromCsv(String csv) {
        String[] parts = csv.split(",");
        if (parts.length != 5) {
             throw new IllegalArgumentException("Invalid CSV format");
        }
        return new ParkingRecord(
            parts[0].trim(),
            parts[1].trim(),
            parts[2].trim(),
            Integer.parseInt(parts[3].trim()),
            Integer.parseInt(parts[4].trim())
        );
    }
}
