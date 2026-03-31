package smartcampus;

import java.util.List;
import java.util.Scanner;

/**
 * The main entry point and console user interface for the Smart Campus Parking Predictor.
 */
public class MainApp {
    private static final String DATA_FILE = "data/parking_data.csv";
    
    public static void main(String[] args) {
        DataManager dataManager = new DataManager(DATA_FILE);
        Predictor predictor = new Predictor(dataManager);
        Scanner scanner = new Scanner(System.in);
        
        System.out.println("=========================================");
        System.out.println("  Smart Campus Parking Predictor (Java)  ");
        System.out.println("=========================================");

        boolean running = true;
        while (running) {
            System.out.println("\nMenu:");
            System.out.println("1. Add parking data");
            System.out.println("2. Predict availability");
            System.out.println("3. View history");
            System.out.println("4. Exit");
            System.out.print("Choose an option: ");
            
            String choice = scanner.nextLine();
            
            switch(choice) {
                case "1":
                    addParkingData(scanner, dataManager);
                    break;
                case "2":
                    predictAvailability(scanner, predictor);
                    break;
                case "3":
                    viewHistory(dataManager);
                    break;
                case "4":
                    System.out.println("Exiting application. Goodbye!");
                    running = false;
                    break;
                default:
                    System.out.println("Invalid option. Please try again.");
            }
        }
        
        scanner.close();
    }

    private static void addParkingData(Scanner scanner, DataManager dataManager) {
        System.out.println("\n--- Add Parking Data ---");
        System.out.print("Location (e.g., North Lot, Main Garage): ");
        String location = scanner.nextLine();
        
        System.out.print("Day of context (e.g., Monday, Tuesday): ");
        String day = scanner.nextLine();
        
        System.out.print("Time of day (e.g., Morning, Afternoon, Evening): ");
        String time = scanner.nextLine();
        
        System.out.print("Available spots observed: ");
        int available = 0;
        try {
            available = Integer.parseInt(scanner.nextLine());
        } catch (NumberFormatException e) {
            System.out.println("Invalid number. Cancelling data entry.");
            return;
        }
        
        System.out.print("Total spots in location: ");
        int total = 0;
        try {
            total = Integer.parseInt(scanner.nextLine());
        } catch (NumberFormatException e) {
            System.out.println("Invalid number. Cancelling data entry.");
            return;
        }
        
        if (available > total || available < 0 || total <= 0) {
            System.out.println("Invalid capacity numbers. Ensure available <= total and total > 0.");
            return;
        }

        ParkingRecord record = new ParkingRecord(location, day, time, available, total);
        dataManager.saveRecord(record);
        System.out.println("Data saved successfully!");
    }

    private static void predictAvailability(Scanner scanner, Predictor predictor) {
        System.out.println("\n--- Predict Availability ---");
        System.out.print("Location to predict for: ");
        String location = scanner.nextLine();
        
        System.out.print("Target Day (e.g., Monday): ");
        String day = scanner.nextLine();
        
        System.out.print("Target Time (e.g., Morning): ");
        String time = scanner.nextLine();
        
        double percentage = predictor.predictAvailabilityPercentage(location, day, time);
        
        System.out.println("\n--- Prediction Result ---");
        if (percentage < 0) {
            System.out.println("Result: Not enough historical data to make a prediction.");
        } else {
            System.out.printf("Expected Availability: %.1f%%\n", percentage);
            System.out.println("Status: " + Predictor.getAvailabilityLabel(percentage));
        }
    }

    private static void viewHistory(DataManager dataManager) {
        System.out.println("\n--- Parking History ---");
        List<ParkingRecord> history = dataManager.loadHistory();
        
        if (history.isEmpty()) {
            System.out.println("No data found.");
        } else {
            System.out.printf("%-20s %-10s %-10s %-10s %-10s\n", "Location", "Day", "Time", "Available", "Total");
            System.out.println("-------------------------------------------------------------------");
            for (ParkingRecord r : history) {
                System.out.printf("%-20s %-10s %-10s %-10d %-10d\n", 
                    r.getLocation(), r.getDayOfWeek(), r.getTimeOfDay(), 
                    r.getAvailableSpots(), r.getTotalSpots());
            }
        }
    }
}
