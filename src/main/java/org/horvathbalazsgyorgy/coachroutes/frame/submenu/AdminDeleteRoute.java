package org.horvathbalazsgyorgy.coachroutes.frame.submenu;

import org.horvathbalazsgyorgy.coachroutes.route.*;
import org.horvathbalazsgyorgy.coachroutes.ticket.TicketsList;
import org.horvathbalazsgyorgy.coachroutes.frame.dialog.PopUpDialog;

import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;

/**
 * A "Járat törlése" menüpont alatt elérhető panel. Járatok törlését lehet itt elvégezni.
 */
public class AdminDeleteRoute extends JPanel {
    private JList<String> routesToDelete;
    private DefaultListModel<String> routesToDeleteModel;
    private JTextField start;
    private JTextField end;
    private JButton listRoutes;
    private JButton deleteRoute;

    /**
     * Az osztály konstruktora.
     *
     * @param rlist A járatokat tartalmazó tároló, amiből törlünk egy járatot.
     * @param tlist A jegyeket tartalmazó tároló, amiből töröljük az adott
     *              járathoz tartozó jegyeket.
     */
    public AdminDeleteRoute(RoutesList rlist, TicketsList tlist) {
        setLayout(new GridBagLayout());

        routesToDeleteModel = new DefaultListModel<>();
        routesToDelete = new JList<>(routesToDeleteModel);

        start = new JTextField(24);
        end = new JTextField(24);

        listRoutes = new JButton("Listázz!");
        listRoutes.setPreferredSize(new Dimension(125, 25));
        listRoutes.addActionListener(x -> {
            routesToDeleteModel.clear();
            ArrayList<String> listed = rlist.listByRoutes(start.getText(), end.getText());
            for (String str : listed) {
                routesToDeleteModel.addElement(str);
            }
        });

        deleteRoute = new JButton("Törlés");
        deleteRoute.setPreferredSize(new Dimension(125, 25));
        deleteRoute.addActionListener(x -> DeleteRouteButtonListener(rlist, tlist));

        initPanel();
    }

    /**
     * Elvégzi a panel inicializálását.
     */
    private void initPanel() {
        JLabel listToDelete = new JLabel("Kiindulópont-Úticél (opcionális): ");
        JLabel sloganLabel = new JLabel("Coach Routes");
        sloganLabel.setFont(new Font("Calibri", Font.ITALIC, 15));

        JScrollPane routesScrollPane = new JScrollPane(routesToDelete);
        routesScrollPane.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_ALWAYS);

        GridBagConstraints deleteRouteConstraints = new GridBagConstraints();
        deleteRouteConstraints.gridx = 0;
        deleteRouteConstraints.gridy = 0;
        deleteRouteConstraints.weightx = 1.0;
        deleteRouteConstraints.weighty = 1.0;
        deleteRouteConstraints.gridwidth = 3;
        deleteRouteConstraints.insets = new Insets(2, 2, 2, 2);
        deleteRouteConstraints.anchor = GridBagConstraints.CENTER;
        deleteRouteConstraints.fill = GridBagConstraints.BOTH;
        add(routesScrollPane, deleteRouteConstraints);

        deleteRouteConstraints.gridx = 0;
        deleteRouteConstraints.gridy = 1;
        deleteRouteConstraints.gridwidth = 1;
        deleteRouteConstraints.weighty = 0;
        deleteRouteConstraints.weightx = 0;
        deleteRouteConstraints.anchor = GridBagConstraints.LINE_START;
        deleteRouteConstraints.fill = GridBagConstraints.NONE;
        add(listToDelete, deleteRouteConstraints);

        deleteRouteConstraints.gridx = 1;
        deleteRouteConstraints.weighty = 0.1;
        deleteRouteConstraints.weightx = 1.0;
        deleteRouteConstraints.fill = GridBagConstraints.BOTH;
        add(start, deleteRouteConstraints);

        deleteRouteConstraints.gridy = 2;
        add(listRoutes, deleteRouteConstraints);

        deleteRouteConstraints.gridy = 3;
        add(deleteRoute, deleteRouteConstraints);

        deleteRouteConstraints.gridx = 2;
        deleteRouteConstraints.gridy = 1;
        add(end, deleteRouteConstraints);

        deleteRouteConstraints.gridy = 3;
        deleteRouteConstraints.anchor = GridBagConstraints.LAST_LINE_END;
        deleteRouteConstraints.fill = GridBagConstraints.NONE;
        add(sloganLabel, deleteRouteConstraints);
    }

    /**
     * Segédfüggvény egy járat törléséhez tartozó ActionListener megvalósításához.
     *
     * @param rList A járatokat tartalmazó tároló, amiből törlünk egy járatot.
     * @param tList A járatokhoz tartozó jegyek tárolója, amiből töröljük a törölt járathoz
     *              tartozó jegyeket is.
     */
    private void DeleteRouteButtonListener(RoutesList rList, TicketsList tList) {
        int i = routesToDelete.getSelectedIndex();
        if (i != -1) {
            Route toDeleteRoute = Route.stringToRoute(routesToDeleteModel.get(i));
            rList.deleteRoute(toDeleteRoute, tList);
            PopUpDialog.showInfoDialog("Sikeres törlés!", this);
            routesToDeleteModel.clear();
            ArrayList<String> listedNew = rList.listByRoutes(start.getText(), end.getText());
            for (String str : listedNew) {
                routesToDeleteModel.addElement(str);
            }
        } else {
            PopUpDialog.showErrorDialog("Kérem válassza ki a törölni kívánt járatot!", AdminDeleteRoute.this);
        }
    }
}
