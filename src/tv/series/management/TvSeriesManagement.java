package tv.series.management;
import java.util.ArrayList;
import java.util.Scanner;

public class TvSeriesManagement {

    // ArrayList to store series data
    private static ArrayList<SeriesModel> seriesList = new ArrayList<>();
    
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        // Display initial welcome message
        System.out.println("Latest Series - 2025");
        System.out.println("*****************************************");
        System.out.print("Enter 1 to launch menu or any other key to exit: ");
        
        String input = scanner.nextLine();
        
        if ("1".equals(input)) {
            displayMainMenu(scanner);
        } else {
            System.out.println("Exiting application. Goodbye!");
        }
        
        scanner.close();
    }
    
    private static void displayMainMenu(Scanner scanner) {
        boolean exit = false;
        
        while (!exit) {
            System.out.println("\nPlease select one of the following menu items:");
            System.out.println("1. Capture a new series.");
            System.out.println("2. Search for a series.");
            System.out.println("3. Update series.");
            System.out.println("4. Delete a series.");
            System.out.println("5. Print series report - 2025.");
            System.out.println("6. Exit application.");
            System.out.print("Enter your choice (1-6): ");
            
            String choice = scanner.nextLine();
            
            switch (choice) {
                case "1":
                    captureNewSeries(scanner);
                    break;
                case "2":
                    searchForSeries(scanner);
                    break;
                case "3":
                    updateSeries(scanner);
                    break;
                case "4":
                    deleteSeries(scanner);
                    break;
                case "5":
                    printSeriesReport();
                    break;
                case "6":
                    exit = true;
                    System.out.println("Exiting application. Goodbye!");
                    break;
                default:
                    System.out.println("Invalid choice! Please enter a number between 1-6.");
            }
        }
    }
    
    private static void captureNewSeries(Scanner scanner) {
        System.out.println("\nCapture a new series");
        System.out.println("**********************************");
        
        System.out.print("Enter the series id: ");
        String seriesId = scanner.nextLine();
        
        System.out.print("Enter the series name: ");
        String seriesName = scanner.nextLine();
        
        // Get valid age restriction
        String seriesAge = getValidAgeRestriction(scanner);
        
        System.out.print("Enter the number of episodes for " + seriesName + ": ");
        String numberOfEpisodes = scanner.nextLine();
        
        // Create new SeriesModel object
        SeriesModel newSeries = new SeriesModel(seriesId, seriesName, seriesAge, numberOfEpisodes);
        
        // Add to ArrayList
        seriesList.add(newSeries);
        
        System.out.println("Series processed successfully!!!");
    }
    
    // New method to validate age restriction input
    private static String getValidAgeRestriction(Scanner scanner) {
        String ageRestriction = "";
        boolean valid = false;
        
        while (!valid) {
            System.out.print("Enter the series age restriction: ");
            ageRestriction = scanner.nextLine();
            
            try {
                // Try to parse as integer to check if it's a number
                int age = Integer.parseInt(ageRestriction);
                
                // Check if age is within valid range (2-18)
                if (age >= 2 && age <= 18) {
                    valid = true;
                } else {
                    System.out.println("You have entered an incorrect series age!!!");
                    System.out.print("Please re-enter series age >> ");
                }
            } catch (NumberFormatException e) {
                // If parsing fails, it's not a number
                System.out.println("You have entered an incorrect series age!!!");
                System.out.print("Please re-enter series age >> ");
            }
        }
        
        return ageRestriction;
    }
    
    // Enhanced update method to update all fields
    private static void updateSeries(Scanner scanner) {
        System.out.println("\n=== Update Series ===");
        System.out.print("Enter series ID to update: ");
        String seriesId = scanner.nextLine();
        
        boolean found = false;
        
        for (SeriesModel series : seriesList) {
            if (series.Seriesid.equalsIgnoreCase(seriesId)) {
                System.out.println("Series found: " + series);
                System.out.println("\nWhat would you like to update?");
                System.out.println("1. Series Name");
                System.out.println("2. Age Restriction");
                System.out.println("3. Number of Episodes");
                System.out.println("4. Update All Fields");
                System.out.println("5. Cancel Update");
                System.out.print("Enter your choice (1-5): ");
                
                String updateChoice = scanner.nextLine();
                
                switch (updateChoice) {
                    case "1":
                        updateSeriesName(scanner, series);
                        break;
                    case "2":
                        updateSeriesAge(scanner, series);
                        break;
                    case "3":
                        updateSeriesEpisodes(scanner, series);
                        break;
                    case "4":
                        updateAllFields(scanner, series);
                        break;
                    case "5":
                        System.out.println("Update cancelled.");
                        break;
                    default:
                        System.out.println("Invalid choice! Update cancelled.");
                }
                
                found = true;
                break;
            }
        }
        
        if (!found) {
            System.out.println("No series found with ID: " + seriesId);
        }
    }
    
    // Method to update series name only
    private static void updateSeriesName(Scanner scanner, SeriesModel series) {
        System.out.print("Enter new series name (current: " + series.SeriesName + "): ");
        String newName = scanner.nextLine();
        
        if (!newName.trim().isEmpty()) {
            series.SeriesName = newName;
            System.out.println("Series name updated successfully!");
        } else {
            System.out.println("Series name cannot be empty. Update cancelled.");
        }
    }
    
    // Method to update age restriction only
    private static void updateSeriesAge(Scanner scanner, SeriesModel series) {
        System.out.println("Current age restriction: " + series.SeriesAge);
        String newAge = getValidAgeRestriction(scanner);
        series.SeriesAge = newAge;
        System.out.println("Age restriction updated successfully!");
    }
    
    // Method to update number of episodes only
    private static void updateSeriesEpisodes(Scanner scanner, SeriesModel series) {
        System.out.print("Enter new number of episodes (current: " + series.SeriesNumberOfEpisodes + "): ");
        String newEpisodes = scanner.nextLine();
        
        if (!newEpisodes.trim().isEmpty()) {
            series.SeriesNumberOfEpisodes = newEpisodes;
            System.out.println("Number of episodes updated successfully!");
        } else {
            System.out.println("Number of episodes cannot be empty. Update cancelled.");
        }
    }
    
    // Method to update all fields at once
    private static void updateAllFields(Scanner scanner, SeriesModel series) {
        System.out.println("\n--- Update All Fields ---");
        
        System.out.print("Enter new series name (current: " + series.SeriesName + "): ");
        String newName = scanner.nextLine();
        if (!newName.trim().isEmpty()) {
            series.SeriesName = newName;
        }
        
        System.out.println("Current age restriction: " + series.SeriesAge);
        String newAge = getValidAgeRestriction(scanner);
        series.SeriesAge = newAge;
        
        System.out.print("Enter new number of episodes (current: " + series.SeriesNumberOfEpisodes + "): ");
        String newEpisodes = scanner.nextLine();
        if (!newEpisodes.trim().isEmpty()) {
            series.SeriesNumberOfEpisodes = newEpisodes;
        }
        
        System.out.println("All fields updated successfully!");
        System.out.println("Updated series: " + series);
    }
    
    // The rest of the methods remain the same
    private static void searchForSeries(Scanner scanner) {
        System.out.println("\n=== Search for a Series ===");
        System.out.print("Enter series ID or name to search: ");
        String searchTerm = scanner.nextLine();
        
        boolean found = false;
        
        for (SeriesModel series : seriesList) {
            if (series.Seriesid.equalsIgnoreCase(searchTerm) || 
                series.SeriesName.equalsIgnoreCase(searchTerm)) {
                System.out.println("Series found: " + series);
                found = true;
                break;
            }
        }
        
        if (!found) {
            System.out.println("No series found with ID or name: " + searchTerm);
        }
    }
    
    private static void deleteSeries(Scanner scanner) {
        System.out.println("\n=== Delete a Series ===");
        System.out.print("Enter series ID to delete: ");
        String seriesId = scanner.nextLine();
        
        boolean found = false;
        
        for (int i = 0; i < seriesList.size(); i++) {
            if (seriesList.get(i).Seriesid.equalsIgnoreCase(seriesId)) {
                String seriesName = seriesList.get(i).SeriesName;
                
                System.out.print("Are you sure you want to delete '" + seriesName + "'? (yes/no): ");
                String confirmation = scanner.nextLine();
                
                if (confirmation.equalsIgnoreCase("yes")) {
                    seriesList.remove(i);
                    System.out.println("Series '" + seriesName + "' deleted successfully!");
                } else {
                    System.out.println("Deletion cancelled.");
                }
                found = true;
                break;
            }
        }
        
        if (!found) {
            System.out.println("No series found with ID: " + seriesId);
        }
    }
    
    private static void printSeriesReport() {
        System.out.println("\n=== Series Report - 2025 ===");
        System.out.println("Total series in database: " + seriesList.size());
        System.out.println("**********************************");
        
        if (seriesList.isEmpty()) {
            System.out.println("No series data available.");
        } else {
            for (SeriesModel series : seriesList) {
                System.out.println(series);
            }
        }
        System.out.println("**********************************");
        System.out.println("End of report");
    }
}