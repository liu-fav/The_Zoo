package ui.workarea;

import business.useraccount.UserAccount;
import java.awt.BorderLayout;
import java.awt.Font;
import javax.swing.BorderFactory;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.SwingConstants;

/**
 * Temporary panel so every role can log in before its real work area exists.
 * Delete once all role work areas are built in NetBeans.
 */
public class PlaceholderWorkAreaPanel extends JPanel {

    public PlaceholderWorkAreaPanel(String roleName, UserAccount account, String todo) {
        setLayout(new BorderLayout());
        setBorder(BorderFactory.createEmptyBorder(24, 24, 24, 24));
        String user = (account != null && account.getUsername() != null) ? account.getUsername() : "unknown";
        JLabel title = new JLabel(roleName + " Work Area  (" + user + ")", SwingConstants.CENTER);
        title.setFont(title.getFont().deriveFont(Font.BOLD, 20f));
        add(title, BorderLayout.NORTH);
        add(new JLabel("<html><b>TODO:</b> " + todo + "</html>", SwingConstants.CENTER), BorderLayout.CENTER);
    }
}
