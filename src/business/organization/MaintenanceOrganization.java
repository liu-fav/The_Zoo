package business.organization;

import business.role.MaintenanceWorker;
import business.role.Role;
import java.util.ArrayList;

public class MaintenanceOrganization extends Organization {

    public MaintenanceOrganization() {
        super(Type.Maintenance.getValue(), Type.Maintenance);
    }

    @Override
    public ArrayList<Role> getSupportRole() {
        ArrayList<Role> roles = new ArrayList<>();
        roles.add(new MaintenanceWorker());
        return roles;
    }
}
