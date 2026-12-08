package business.enterprise;

import business.animal.AnimalDirectory;
import business.animal.ExhibitDirectory;
import business.role.HeadZooKeeper;
import business.role.Role;
import java.util.ArrayList;

/**
 * Responsible for: Animal care (feeding, transporting) and exhibit management (registering animals to exhibits).
 */
public class AnimalManagement extends Enterprise {

    private final AnimalDirectory animalDirectory = new AnimalDirectory();
    private final ExhibitDirectory exhibitDirectory = new ExhibitDirectory();

    public AnimalDirectory getAnimalDirectory() {
        return animalDirectory;
    }

    public ExhibitDirectory getExhibitDirectory() {
        return exhibitDirectory;
    }

    public AnimalManagement(String name, String country) {
        super(name, EnterpriseType.AnimalCare, country);
    }

    /**
     * Enterprise-level roles (their accounts live in this enterprise's UserAccountDirectory,
     * not in an organization). The Enterprise Admin is added by AdminOrganization.
     */
    @Override
    public ArrayList<Role> getSupportedRole() {
        ArrayList<Role> roles = new ArrayList<>();
        roles.add(new HeadZooKeeper());
        return roles;
    }
}
