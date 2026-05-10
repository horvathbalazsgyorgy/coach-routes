package org.horvathbalazsgyorgy.coachroutes.frame.submenu;

import org.horvathbalazsgyorgy.coachroutes.route.*;

import javax.swing.*;
import java.awt.*;

/**
 * A "Járatok listázása" menüpont alatt elérhető panel. A járatok listázását kezeli.
 */
public class AdminListRoute extends JPanel {
    private JComboBox<String> sortOptions;
    private JButton listButton;
    private JTextArea listedRoutes;

    /**
     * Az osztály konstruktora.
     *
     * @param list A járatokat tartalmazó tároló, a listázáshoz szükséges.
     */
    public AdminListRoute(RoutesList list) {
        setLayout(new GridBagLayout());

        String[] options = {"Nincs", "Kiindulópont", "Úticél", "Jegyár", "Utazási idő", "Távolság", "Átszállások", "Ülések száma"};
        sortOptions = new JComboBox<>(options);
        listButton = new JButton("Listázz!");
        listButton.setPreferredSize(new Dimension(106, 30));
        listButton.addActionListener(x -> {
            listedRoutes.setText(list.sortRoutes(sortOptions.getSelectedItem().toString()));
        });
        listedRoutes = new JTextArea(20, 52);
        listedRoutes.setLineWrap(true);
        listedRoutes.setWrapStyleWord(true);
        listedRoutes.setEditable(false);

        initPanel();
    }

    /**
     * A panelon lévő komponensek inicializálása.
     */
    private void initPanel() {
        JLabel sortLabel = new JLabel("Rendezés:");
        JLabel sloganLabel = new JLabel("Coach Routes");
        sloganLabel.setFont(new Font("Calibri", Font.ITALIC, 15));

        JScrollPane listedRoutesScrollPane = new JScrollPane(listedRoutes);
        listedRoutesScrollPane.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_ALWAYS);

        GridBagConstraints listRouteConstraints = new GridBagConstraints();
        listRouteConstraints.gridx = 0;
        listRouteConstraints.gridy = 0;
        listRouteConstraints.anchor = GridBagConstraints.LINE_START;
        listRouteConstraints.insets = new Insets(5, 5, 5, 5);
        add(sortLabel, listRouteConstraints);

        listRouteConstraints.gridy = 1;
        listRouteConstraints.weightx = 0.1;
        listRouteConstraints.weighty = 1.0;
        listRouteConstraints.anchor = GridBagConstraints.PAGE_START;
        listRouteConstraints.fill = GridBagConstraints.HORIZONTAL;
        add(sortOptions, listRouteConstraints);

        listRouteConstraints.gridy = 2;
        listRouteConstraints.anchor = GridBagConstraints.PAGE_START;
        listRouteConstraints.fill = GridBagConstraints.HORIZONTAL;
        add(listButton, listRouteConstraints);

        listRouteConstraints.gridy = 3;
        listRouteConstraints.fill = GridBagConstraints.NONE;
        listRouteConstraints.anchor = GridBagConstraints.PAGE_END;
        add(sloganLabel, listRouteConstraints);

        listRouteConstraints.gridx = 1;
        listRouteConstraints.gridy = 0;
        listRouteConstraints.weightx = 1.0;
        listRouteConstraints.gridheight = 4;
        listRouteConstraints.anchor = GridBagConstraints.CENTER;
        listRouteConstraints.fill = GridBagConstraints.BOTH;
        add(listedRoutesScrollPane, listRouteConstraints);
    }
}
