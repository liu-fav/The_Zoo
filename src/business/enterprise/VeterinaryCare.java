package business.enterprise;

import business.role.Role;
import java.util.ArrayList;

/**
 * Responsible for: Animal health exams, assigning animal diets, medical care, ordering medicine.
 */
public class VeterinaryCare extends Enterprise {

    public VeterinaryCare(String name, String country) {
        super(name, EnterpriseType.VeterinaryServices, country);
    }

    /**
     * Enterprise-level roles (their accounts live in this enterprise's UserAccountDirectory,
     * not in an organization). The Enterprise Admin is added by AdminOrganization.
     */
    @Override
    public ArrayList<Role> getSupportedRole() {
        ArrayList<Role> roles = new ArrayList<>();
        return roles;
    }
}
