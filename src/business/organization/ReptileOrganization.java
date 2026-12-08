package business.organization;

import business.role.ReptileSpecialist;
import business.role.ReptileKeeper;
import business.role.Role;
import java.util.ArrayList;

public class ReptileOrganization extends Organization {

    public ReptileOrganization() {
        super(Type.Reptile.getValue(), Type.Reptile);
    }

    @Override
    public ArrayList<Role> getSupportRole() {
        ArrayList<Role> roles = new ArrayList<>();
        roles.add(new ReptileSpecialist());
        roles.add(new ReptileKeeper());
        return roles;
    }
}
