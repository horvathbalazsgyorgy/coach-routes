package org.horvathbalazsgyorgy.coachroutes.frame.submenu;

import org.horvathbalazsgyorgy.coachroutes.route.*;
import org.horvathbalazsgyorgy.coachroutes.frame.dialog.PopUpDialog;
import org.horvathbalazsgyorgy.coachroutes.frame.RoutePreview;
import org.horvathbalazsgyorgy.coachroutes.utility.ValidateString;

import javax.swing.*;
import java.awt.*;

/**
 * A "Járat létrehozása" menüpont-hoz tartozó panel. Egy új járat létrehozását kezeli.
 */
public class AdminNewRoute extends JPanel {
    private JPanel previewPanel;
    private JTextField[] routeInformations;
    private JButton createRoute;
    private JLabel previewLabel;
    private JLabel nameLabel;

    /**
     * Az osztály konstruktora.
     *
     * @param list A járatokat tartalmazó tároló, ebbe kerülnek az újonnan létrehozott járatok.
     */
    public AdminNewRoute(RoutesList list) {
        setLayout(new GridBagLayout());

        previewPanel = new JPanel();
        previewPanel.setLayout(new BorderLayout());
        previewPanel.setBorder(BorderFactory.createStrokeBorder(new BasicStroke(3)));

        previewLabel = new JLabel("Útvonal előnézete");
        previewLabel.setFont(new Font("Calibri", Font.BOLD, 15));

        nameLabel = new JLabel("Coach Routes");
        nameLabel.setFont(new Font("Calibri", Font.ITALIC, 15));

        routeInformations = new JTextField[7];
        for (int i = 0; i < routeInformations.length; i++) {
            routeInformations[i] = new JTextField(25);
            routeInformations[i].setPreferredSize(new Dimension(150, 25));
        }

        createRoute = new JButton("Útvonal létrehozása");
        createRoute.addActionListener(x -> CreateButtonListener(list));

        GridBagConstraints panelConstraints = new GridBagConstraints();
        initLabels(panelConstraints);
        initTextFields(panelConstraints);
        initRoutePreview(panelConstraints);
    }

    /**
     * Segédfüggvény, a cimkék inicializálását végzi el.
     *
     * @param gbc Az a GridBagConstraints, amit a címék elhelyezésére
     *            alkalmazunk.
     */
    private void initLabels(GridBagConstraints gbc) {
        JLabel felirat = new JLabel("Kérem adja meg a járat adatait: ");
        felirat.setFont(new Font("Calibri", Font.BOLD, 20));

        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.ipady = 25;
        gbc.gridwidth = 2;
        gbc.anchor = GridBagConstraints.LINE_START;
        gbc.insets = new Insets(0, 5, 5, 10);
        add(felirat, gbc);

        gbc.gridy = 1;
        gbc.ipady = 0;
        gbc.gridwidth = 1;
        add(new JLabel("Kiindulópont: "), gbc);

        gbc.gridy = 2;
        add(new JLabel("Úticél: "), gbc);

        gbc.gridy = 3;
        add(new JLabel("Jegyár: "), gbc);

        gbc.gridy = 4;
        add(new JLabel("Utazási idő (min): "), gbc);

        gbc.gridy = 5;
        add(new JLabel("Távolság (km): "), gbc);

        gbc.gridy = 6;
        add(new JLabel("Átszállások: "), gbc);

        gbc.gridy = 7;
        add(new JLabel("Ülések száma: "), gbc);
    }

    /**
     * Segédfüggvény, a JTextField-eket inicializálja.
     *
     * @param gbc Az a GridBagConstraints, amit a JTextField-ek elhelyezésére
     *            alkalmazunk.
     */
    private void initTextFields(GridBagConstraints gbc) {
        gbc.gridx = 1;
        gbc.gridy = 1;
        gbc.weightx = 0.8;
        gbc.weighty = 1.0;
        gbc.anchor = GridBagConstraints.CENTER;
        gbc.fill = GridBagConstraints.BOTH;
        gbc.insets = new Insets(0, 5, 5, 10);

        add(routeInformations[0], gbc);

        gbc.gridy = 2;
        add(routeInformations[1], gbc);

        gbc.gridy = 3;
        add(routeInformations[2], gbc);

        gbc.gridy = 4;
        add(routeInformations[3], gbc);

        gbc.gridy = 5;
        add(routeInformations[4], gbc);

        gbc.gridy = 6;
        add(routeInformations[5], gbc);

        gbc.gridy = 7;
        add(routeInformations[6], gbc);

        gbc.gridy = 8;
        gbc.ipady = 12;
        gbc.weighty = 0;
        gbc.anchor = GridBagConstraints.LINE_END;
        gbc.fill = GridBagConstraints.VERTICAL;
        add(createRoute, gbc);
    }

    /**
     * Az útvonal előnézetéhez tartozó komponenseket inicializálja.
     *
     * @param gbc Az a GridBagConstraints, amit a JTextField-ek elhelyezésére
     *            alkalmazunk.
     */
    private void initRoutePreview(GridBagConstraints gbc) {
        gbc.gridx = 2;
        gbc.gridy = 0;
        gbc.weightx = 0.6;
        gbc.ipady = 25;
        gbc.anchor = GridBagConstraints.FIRST_LINE_START;
        gbc.insets = new Insets(0, 0, 5, 5);
        add(previewLabel, gbc);

        gbc.gridy = 1;
        gbc.weighty = 1.0;
        gbc.ipady = 0;
        gbc.gridheight = 7;
        gbc.anchor = GridBagConstraints.CENTER;
        gbc.fill = GridBagConstraints.BOTH;
        add(previewPanel, gbc);

        gbc.gridy = 8;
        gbc.gridheight = 1;
        gbc.weighty = 0;
        gbc.anchor = GridBagConstraints.LAST_LINE_END;
        gbc.fill = GridBagConstraints.NONE;
        add(nameLabel, gbc);
    }

    /**
     * Frissíti a panelon megjelenő útvonal előnézetét.
     */
    private void drawRoutePreview() {
        previewPanel.removeAll();
        previewPanel.revalidate();
        previewPanel.repaint();
        RoutePreview routePreview = new RoutePreview(routeInformations[0].getText(), routeInformations[1].getText(),
                routeInformations[4].getText(), routeInformations[3].getText());
        previewPanel.add(routePreview, BorderLayout.CENTER);
    }

    /**
     * Létrehoz egy új útvonalat.
     *
     * @return Az új útvonal, amennyiben a megadott adatok mind megfelelnek
     * a kritériumoknak.
     */
    private Route createRoute() {
        Route temp = null;
        String start = routeInformations[0].getText();
        String end = routeInformations[1].getText();
        String price = routeInformations[2].getText();
        String time = routeInformations[3].getText();
        String distance = routeInformations[4].getText();
        String transfers = routeInformations[5].getText();
        String seats = routeInformations[6].getText();

        if (start.isEmpty() || end.isEmpty() || price.isEmpty() || time.isEmpty() || distance.isEmpty() || transfers.isEmpty() || seats.isEmpty()) {
            PopUpDialog.showErrorDialog("Kérem töltsön ki minden mezőt!", AdminNewRoute.this);
        } else if (!ValidateString.isString(start) || !ValidateString.isString(end) || !ValidateString.isNumber(price) ||
                !ValidateString.isNumber(time) || !ValidateString.isNumber(distance) || !ValidateString.isNumber(transfers) ||
                !ValidateString.isNumber(seats)) {
            PopUpDialog.showWarningDialog("Kérem minden mezőben egy érvényes értékes adjon meg!", AdminNewRoute.this);
        } else {
            temp = new Route(start, end,
                    Integer.parseInt(routeInformations[2].getText()), Integer.parseInt(routeInformations[3].getText()),
                    Integer.parseInt(routeInformations[4].getText()), Integer.parseInt(routeInformations[5].getText()),
                    Integer.parseInt(routeInformations[6].getText()));
        }
        return temp;
    }

    /**
     * ActionListener a "createRoute" gombhoz, amivel egy járatot lehet létrehozni.
     */
    private void CreateButtonListener(RoutesList rList) {
        Route newRoute = createRoute();
        if (newRoute != null) {
            if (rList.addRoute(newRoute)) {
                drawRoutePreview();
                for (JTextField routeInformation : routeInformations) {
                    routeInformation.setText("");
                }
            } else {
                PopUpDialog.showWarningDialog("Már létezik egy ugyanilyen vonal!", AdminNewRoute.this);
            }
        }
    }
}


