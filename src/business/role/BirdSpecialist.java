package business.role;

import business.Business;
import business.enterprise.Enterprise;
import business.network.Network;
import business.organization.Organization;
import business.useraccount.UserAccount;
import javax.swing.JPanel;
import ui.workarea.PlaceholderWorkAreaPanel;

/**
 * Responsible for: Give tasks to bird keepers; manage and train keepers; register animals; create/update exhibits.
 */
public class BirdSpecialist extends Role {

    public BirdSpecialist() {
        super(RoleType.BirdSpecialist);
    }

    @Override
    public JPanel createWorkArea(JPanel userProcessContainer, UserAccount account,
            Organization organization, Enterprise enterprise, Network network, Business business) {
        // TODO: replace with the real work area panel for this role
        return new PlaceholderWorkAreaPanel(getType().getValue(), account,
                "Give tasks to bird keepers; manage and train keepers; register animals; create/update exhibits");
    }
}
