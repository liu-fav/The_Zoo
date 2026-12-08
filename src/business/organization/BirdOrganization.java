package business.organization;

import business.role.BirdSpecialist;
import business.role.BirdKeeper;
import business.role.Role;
import java.util.ArrayList;

public class BirdOrganization extends Organization {

    public BirdOrganization() {
        super(Type.Bird.getValue(), Type.Bird);
    }

    @Override
    public ArrayList<Role> getSupportRole() {
        ArrayList<Role> roles = new ArrayList<>();
        roles.add(new BirdSpecialist());
        roles.add(new BirdKeeper());
        return roles;
    }
}
