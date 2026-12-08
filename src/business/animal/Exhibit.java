package business.animal;

/**
 * An exhibit (enclosure) animals are registered to. Specialists create/update these.
 */
public class Exhibit {

    private final int exhibitId;
    private static int counter = 1;

    private String name;
    private AnimalCategory category;
    private int capacity;
    private String location;

    public Exhibit(String name, AnimalCategory category, int capacity, String location) {
        this.exhibitId = counter++;
        this.name = name;
        this.category = category;
        this.capacity = capacity;
        this.location = location;
    }

    public int getExhibitId() { return exhibitId; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public AnimalCategory getCategory() { return category; }
    public void setCategory(AnimalCategory category) { this.category = category; }
    public int getCapacity() { return capacity; }
    public void setCapacity(int capacity) { this.capacity = capacity; }
    public String getLocation() { return location; }
    public void setLocation(String location) { this.location = location; }

    @Override
    public String toString() {
        return name;
    }
}
