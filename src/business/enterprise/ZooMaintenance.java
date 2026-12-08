package business.enterprise;

import business.role.Role;
import java.util.ArrayList;

/**
 * Responsible for: Repairs, cleaning, ordering and managing equipment.
 */
public class ZooMaintenance extends Enterprise {

    public ZooMaintenance(String name, String country) {
        super(name, EnterpriseType.FacilitiesOperations, country);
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
