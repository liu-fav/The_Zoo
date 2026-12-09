package ui;

import java.awt.CardLayout;
import java.awt.Component;
import java.awt.Container;

public class LoggingCardLayout extends CardLayout {

    @Override
    public void addLayoutComponent(Component component, Object constraints) {
        super.addLayoutComponent(component, constraints);
            component.setName((String) constraints);

    }

    @Override
    public void show(Container parent, String name) {
        super.show(parent, name);

        Component[] cards = parent.getComponents();
        for (int i = 0; i < cards.length; i++) {
            Component card = cards[i];
            System.out.printf(
                    "%d: %s, name=%s, visible=%s%n",
                    i,
                    card.getClass().getSimpleName(),
                    card.getName(),
                    card.isVisible()
            );
        }
    }
}
