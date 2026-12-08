package business.organization;

import business.role.Veterinarian;
import business.role.Role;
import java.util.ArrayList;

public class VeterinaryOrganization extends Organization {

    public VeterinaryOrganization() {
        super(Type.Veterinary.getValue(), Type.Veterinary);
    }

    @Override
    public ArrayList<Role> getSupportRole() {
        ArrayList<Role> roles = new ArrayList<>();
        roles.add(new Veterinarian());
        return roles;
    }
}
