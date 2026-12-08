package business.role;

import business.Business;
import business.enterprise.Enterprise;
import business.network.Network;
import business.organization.Organization;
import business.useraccount.UserAccount;
import javax.swing.JPanel;
import ui.workarea.PlaceholderWorkAreaPanel;

/**
 * Responsible for: Route all tasks to the correct Animal Management organization; assign specialists; CRUD specialists and zoo keepers; add and remove animals.
 */
public class HeadZooKeeper extends Role {

    public HeadZooKeeper() {
        super(RoleType.HeadZookeeper);
    }

    @Override
    public JPanel createWorkArea(JPanel userProcessContainer, UserAccount account,
            Organization organization, Enterprise enterprise, Network network, Business business) {
        // TODO: replace with the real work area panel for this role
        return new PlaceholderWorkAreaPanel(getType().getValue(), account,
                "Route all tasks to the correct Animal Management organization; assign specialists; CRUD specialists and zoo keepers; add and remove animals");
    }
}
