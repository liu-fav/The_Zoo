package business.role;

import business.Business;
import business.enterprise.Enterprise;
import business.network.Network;
import business.organization.Organization;
import business.useraccount.UserAccount;
import javax.swing.JPanel;
import ui.workarea.PlaceholderWorkAreaPanel;

/**
 * Responsible for: Give tasks to reptile keepers; manage and train keepers; register animals; create/update exhibits.
 */
public class ReptileSpecialist extends Role {

    public ReptileSpecialist() {
        super(RoleType.ReptileSpecialist);
    }

    @Override
    public JPanel createWorkArea(JPanel userProcessContainer, UserAccount account,
            Organization organization, Enterprise enterprise, Network network, Business business) {
        // TODO: replace with the real work area panel for this role
        return new PlaceholderWorkAreaPanel(getType().getValue(), account,
                "Give tasks to reptile keepers; manage and train keepers; register animals; create/update exhibits");
    }
}
