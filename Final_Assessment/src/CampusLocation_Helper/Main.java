package CampusLocation_Helper;

	import java.util.ArrayList;
	import java.util.Scanner;

	public class Main {

	    // Store all locations
	    static ArrayList<Location> locationList = new ArrayList<>();
	    static Scanner sc = new Scanner(System.in);

	    public static void main(String[] args) {
	        int choice;

	        do {
	            System.out.println("\n=== Campus Location Helper ===");
	            System.out.println("1. Add Location");
	            System.out.println("2. View All Locations");
	            System.out.println("3. Search By Category");
	            System.out.println("4. Exit");
	            System.out.print("Enter your choice: ");
	            choice = sc.nextInt();
	            sc.nextLine(); // clear buffer

	            switch (choice) {
	                case 1:
	                    addLocation();
	                    break;
	                case 2:
	                    viewLocation();
	                    break;
	                case 3:
	                    searchByCategory();
	                    break;
	                case 4:
	                    System.out.println("Thank you for using Campus Location Helper.");
	                    break;
	                default:
	                    System.out.println("Invalid choice! Please try again.");
	            }
	        } while (choice != 4);
	    }

	    // ===== Method 1: Add Location =====
	    public static void addLocation() {
	        System.out.print("Enter location name: ");
	        String name = sc.nextLine();

	        System.out.print("Enter category (e.g., Lecture Hall, Cafeteria, Office): ");
	        String category = sc.nextLine();

	        System.out.print("Enter description: ");
	        String description = sc.nextLine();

	        Location loc = new Location(name, category, description);
	        locationList.add(loc);

	        System.out.println("Location added successfully!");
	    }

	    // ===== Method 2: View All Locations =====
	    public static void viewLocation() {
	        if (locationList.isEmpty()) {
	            System.out.println("No locations available.");
	            return;
	        }

	        System.out.println("\n--- All Campus Locations ---");
	        for (Location loc : locationList) {
	            loc.displayLocation();
	        }
	    }

	    // ===== Method 3: Search By Category =====
	    public static void searchByCategory() {
	        if (locationList.isEmpty()) {
	            System.out.println("No locations available to search.");
	            return;
	        }

	        System.out.print("Enter category to search: ");
	        String searchCategory = sc.nextLine();
	        boolean found = false;

	        System.out.println("\n--- Search Results ---");
	        for (Location loc : locationList) {
	            if (loc.getCategory().equalsIgnoreCase(searchCategory)) {
	                loc.displayLocation();
	                found = true;
	            }
	        }

	        if (!found) {
	            System.out.println("No locations found under this category.");
	        }
	    }
	}