package business.animal;

import java.util.ArrayList;

public class ExhibitDirectory {

    private final ArrayList<Exhibit> exhibitList = new ArrayList<>();

    public ArrayList<Exhibit> getExhibitList() {
        return exhibitList;
    }

    // Create
    public Exhibit createExhibit(String name, AnimalCategory category, int capacity, String location) {
        if (name == null || name.trim().isEmpty() || category == null || capacity <= 0) {
            return null;
        }
        Exhibit e = new Exhibit(name.trim(), category, capacity, location);
        exhibitList.add(e);
        return e;
    }

    // Read
    public Exhibit findExhibit(int exhibitId) {
        for (Exhibit e : exhibitList) {
            if (e.getExhibitId() == exhibitId) {
                return e;
            }
        }
        return null;
    }

    public ArrayList<Exhibit> findByCategory(AnimalCategory category) {
        ArrayList<Exhibit> result = new ArrayList<>();
        for (Exhibit e : exhibitList) {
            if (e.getCategory() == category) {
                result.add(e);
            }
        }
        return result;
    }

    // Update
    public boolean updateExhibit(int exhibitId, String name, int capacity, String location) {
        Exhibit e = findExhibit(exhibitId);
        if (e == null || name == null || name.trim().isEmpty() || capacity <= 0) {
            return false;
        }
        e.setName(name.trim());
        e.setCapacity(capacity);
        e.setLocation(location);
        return true;
    }

    // Delete
    public boolean deleteExhibit(int exhibitId) {
        Exhibit e = findExhibit(exhibitId);
        return e != null && exhibitList.remove(e);
    }
}
