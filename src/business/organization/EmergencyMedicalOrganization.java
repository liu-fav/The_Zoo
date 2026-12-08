package business.organization;

import business.role.EmergencyMedicalStaff;
import business.role.Role;
import java.util.ArrayList;

public class EmergencyMedicalOrganization extends Organization {

    public EmergencyMedicalOrganization() {
        super(Type.EmergencyMedical.getValue(), Type.EmergencyMedical);
    }

    @Override
    public ArrayList<Role> getSupportRole() {
        ArrayList<Role> roles = new ArrayList<>();
        roles.add(new EmergencyMedicalStaff());
        return roles;
    }
}
