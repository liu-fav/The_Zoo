package business.organization;

import business.role.EnterpriseAdmin;
import business.role.Role;
import java.util.ArrayList;

public class AdminOrganization extends Organization {

    public AdminOrganization() {
        super(Type.Admin.getValue(), Type.Admin);
    }

    @Override
    public ArrayList<Role> getSupportRole() {
        ArrayList<Role> roles = new ArrayList<>();
        roles.add(new EnterpriseAdmin());
        return roles;
    }
}
