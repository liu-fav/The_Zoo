package business.role;

import business.Business;
import business.enterprise.Enterprise;
import business.network.Network;
import business.organization.Organization;
import business.useraccount.UserAccount;
import javax.swing.JPanel;
import ui.workarea.PlaceholderWorkAreaPanel;

/**
 * Responsible for: Feed and transport birds; manage assigned exhibits; request vet/cleaning/repairs.
 */
public class BirdKeeper extends Role {

    public BirdKeeper() {
        super(RoleType.BirdKeeper);
    }

    @Override
    public JPanel createWorkArea(JPanel userProcessContainer, UserAccount account,
            Organization organization, Enterprise enterprise, Network network, Business business) {
        // TODO: replace with the real work area panel for this role
        return new PlaceholderWorkAreaPanel(getType().getValue(), account,
                "Feed and transport birds; manage assigned exhibits; request vet/cleaning/repairs");
    }
}
