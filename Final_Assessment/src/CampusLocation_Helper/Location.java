package CampusLocation_Helper;

public class Location {
	    // Attributes
	    private String name;
	    private String category;
	    private String description;

	    // Constructor
	    public Location(String name, String category, String description) {
	        this.name = name;
	        this.category = category;
	        this.description = description;
	    }

	    // Getters
	    public String getName() {
	        return name;
	    }

	    public String getCategory() {
	        return category;
	    }

	    public String getDescription() {
	        return description;
	    }

	    // Display method
	    public void displayLocation() {
	        System.out.println("Name       : " + name);
	        System.out.println("Category   : " + category);
	        System.out.println("Description: " + description);
	        System.out.println("--------------------------------");
	    }
	}