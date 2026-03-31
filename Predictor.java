package smartcampus;

import java.util.List;

/**
 * Predicts parking availability using historical data.
 */
public class Predictor {
    private DataManager dataManager;

    public Predictor(DataManager dataManager) {
        this.dataManager = dataManager;
    }

    /**
     * Predicts the expected availability percentage for a given location, day, and time.
     * Uses a simple rule-based approach: average historical availability.
     * 
     * @return Estimated availability percentage (0.0 to 100.0), or -1 if no data is available.
     */
    public double predictAvailabilityPercentage(String location, String dayOfWeek, String timeOfDay) {
        List<ParkingRecord> records = dataManager.loadHistory();
        
        double totalPercentage = 0;
        int matchCount = 0;

        for (ParkingRecord record : records) {
            boolean locMatch = record.getLocation().equalsIgnoreCase(location);
            boolean dayMatch = record.getDayOfWeek().equalsIgnoreCase(dayOfWeek);
            boolean timeMatch = record.getTimeOfDay().equalsIgnoreCase(timeOfDay);

            if (locMatch && dayMatch && timeMatch) {
                totalPercentage += record.getAvailabilityPercentage();
                matchCount++;
            }
        }

        if (matchCount == 0) {
            // No data available for this specific combination
            return -1.0; 
        }

        return totalPercentage / matchCount;
    }
    
    /**
     * Categorizes a percentage into a qualitative label.
     */
    public static String getAvailabilityLabel(double percentage) {
        if (percentage < 0) return "Unknown";
        if (percentage > 70) return "High Availability (Plenty of spots)";
        if (percentage > 30) return "Moderate Availability (Some spots)";
        return "Low Availability (Spots are scarce)";
    }
}
