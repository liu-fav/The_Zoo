package business.organization;

import business.role.MammalSpecialist;
import business.role.MammalKeeper;
import business.role.Role;
import java.util.ArrayList;

public class MammalOrganization extends Organization {

    public MammalOrganization() {
        super(Type.Mammal.getValue(), Type.Mammal);
    }

    @Override
    public ArrayList<Role> getSupportRole() {
        ArrayList<Role> roles = new ArrayList<>();
        roles.add(new MammalSpecialist());
        roles.add(new MammalKeeper());
        return roles;
    }
}
