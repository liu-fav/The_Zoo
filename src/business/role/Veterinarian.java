package business.role;

import business.Business;
import business.enterprise.Enterprise;
import business.network.Network;
import business.organization.Organization;
import business.useraccount.UserAccount;
import javax.swing.JPanel;
import ui.workarea.PlaceholderWorkAreaPanel;

/**
 * Responsible for: Process health exams; assign animal diets; escalate emergencies; request quarantine sanitation.
 */
public class Veterinarian extends Role {

    public Veterinarian() {
        super(RoleType.Veterinarian);
    }

    @Override
    public JPanel createWorkArea(JPanel userProcessContainer, UserAccount account,
            Organization organization, Enterprise enterprise, Network network, Business business) {
        // TODO: replace with the real work area panel for this role
        return new PlaceholderWorkAreaPanel(getType().getValue(), account,
                "Process health exams; assign animal diets; escalate emergencies; request quarantine sanitation");
    }
}
