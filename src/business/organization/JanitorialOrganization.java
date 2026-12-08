package business.organization;

import business.role.JanitorialStaff;
import business.role.Role;
import java.util.ArrayList;

public class JanitorialOrganization extends Organization {

    public JanitorialOrganization() {
        super(Type.Janitorial.getValue(), Type.Janitorial);
    }

    @Override
    public ArrayList<Role> getSupportRole() {
        ArrayList<Role> roles = new ArrayList<>();
        roles.add(new JanitorialStaff());
        return roles;
    }
}
