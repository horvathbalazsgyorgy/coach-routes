package org.horvathbalazsgyorgy.coachroutes.frame.submenu;

import org.horvathbalazsgyorgy.coachroutes.route.*;
import org.horvathbalazsgyorgy.coachroutes.ticket.*;
import org.horvathbalazsgyorgy.coachroutes.frame.dialog.PopUpDialog;
import org.horvathbalazsgyorgy.coachroutes.utility.ValidateString;

import javax.swing.*;
import javax.swing.border.BevelBorder;
import java.awt.*;
import java.awt.event.*;
import java.util.ArrayList;

/**
 * A felhasználói menüt tartalmazó osztály.
 */
public class UserBuyTicket extends JPanel {
    private JList<String> suitableRoutes;
    private DefaultListModel<String> suitableRoutesModel;
    private JPanel seatMatrixPanel;
    private JLabel selectSeatsLabel;
    private JTextField start;
    private JTextField end;
    private JTextField transfers;
    private JButton listRoutes;
    private JButton buyTicket;
    private ArrayList<JToggleButton> seatMatrix;

    /**
     * Az osztály konstruktora.
     *
     * @param rlist Az egyes járatokat tartalmazó tároló. Ezekből választjuk ki,
     *              hogy melyik járatra vásárolunk jegyet.
     * @param tlist A jegyek tárolója. Ebbe kerül bele az újonnan
     *              megvásárolt jegy is.
     */
    public UserBuyTicket(RoutesList rlist, TicketsList tlist) {
        setLayout(new GridBagLayout());

        seatMatrixPanel = new JPanel();
        seatMatrixPanel.setBorder(BorderFactory.createBevelBorder(BevelBorder.RAISED, Color.BLACK, Color.BLACK));

        start = new JTextField(18);
        end = new JTextField(18);
        transfers = new JTextField(5);
        start.setMinimumSize(new Dimension(100, 20));
        end.setMinimumSize(new Dimension(100, 20));

        suitableRoutesModel = new DefaultListModel<>();
        suitableRoutes = new JList<>(suitableRoutesModel);
        suitableRoutes.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                if (e.getClickCount() == 1) SuitableRoutesListener(rlist, tlist, e);
            }
        });

        listRoutes = new JButton("Keresés");
        listRoutes.addActionListener(x -> ListButtonListener(rlist));

        buyTicket = new JButton("Vásárlás");
        buyTicket.addActionListener(x -> BuyTicketButtonListener(rlist, tlist));

        initBuyPanel();
        //////////////////////////////////////////////////
    }

    /**
     * Segédfüggvény, a panel inicializálását végzi el.
     */
    private void initBuyPanel() {
        JLabel searchLabel = new JLabel("Honna-Hova:");
        JLabel transfersLabel = new JLabel("Legfeljebb ennyi átszállással:");
        selectSeatsLabel = new JLabel("Kérem válasszon ülés(eket):");
        selectSeatsLabel.setVisible(false);
        seatMatrixPanel.setVisible(false);
        buyTicket.setVisible(false);

        JScrollPane suitableRoutesScrollPane = new JScrollPane(suitableRoutes);
        suitableRoutesScrollPane.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_ALWAYS);

        GridBagConstraints buyPanelConstraints = new GridBagConstraints();
        buyPanelConstraints.gridx = 0;
        buyPanelConstraints.gridy = 0;
        buyPanelConstraints.anchor = GridBagConstraints.LINE_START;
        buyPanelConstraints.insets = new Insets(2, 2, 2, 2);
        add(searchLabel, buyPanelConstraints);

        buyPanelConstraints.gridx = 1;
        buyPanelConstraints.weightx = 1;
        buyPanelConstraints.weighty = 0.1;
        buyPanelConstraints.fill = GridBagConstraints.BOTH;
        add(start, buyPanelConstraints);

        buyPanelConstraints.gridx = 2;
        add(end, buyPanelConstraints);

        buyPanelConstraints.gridx = 3;
        buyPanelConstraints.anchor = GridBagConstraints.CENTER;
        add(selectSeatsLabel, buyPanelConstraints);

        buyPanelConstraints.gridx = 0;
        buyPanelConstraints.gridy = 1;
        buyPanelConstraints.weightx = 0;
        buyPanelConstraints.weighty = 0;
        buyPanelConstraints.fill = GridBagConstraints.NONE;
        buyPanelConstraints.anchor = GridBagConstraints.LINE_START;
        add(transfersLabel, buyPanelConstraints);

        buyPanelConstraints.gridx = 1;
        buyPanelConstraints.weightx = 1;
        buyPanelConstraints.weighty = 0.1;
        buyPanelConstraints.fill = GridBagConstraints.BOTH;
        add(transfers, buyPanelConstraints);

        buyPanelConstraints.gridx = 3;
        buyPanelConstraints.gridy = 1;
        buyPanelConstraints.gridheight = 3;
        buyPanelConstraints.anchor = GridBagConstraints.CENTER;
        add(seatMatrixPanel, buyPanelConstraints);

        buyPanelConstraints.gridx = 1;
        buyPanelConstraints.gridy = 2;
        buyPanelConstraints.gridheight = 1;
        buyPanelConstraints.anchor = GridBagConstraints.LINE_START;
        add(listRoutes, buyPanelConstraints);


        buyPanelConstraints.gridx = 0;
        buyPanelConstraints.gridy = 3;
        buyPanelConstraints.weighty = 1.0;
        buyPanelConstraints.gridwidth = 3;
        add(suitableRoutesScrollPane, buyPanelConstraints);

        buyPanelConstraints.gridx = 3;
        buyPanelConstraints.gridy = 4;
        buyPanelConstraints.weighty = 0.1;
        buyPanelConstraints.gridwidth = 1;
        buyPanelConstraints.anchor = GridBagConstraints.CENTER;
        add(buyTicket, buyPanelConstraints);
    }

    /**
     * A grafikus felületen megjeleníti az ülésrendet.
     *
     * @param route Az a járat, aminek az üléseit szeretnénk megjeleníteni.
     * @param tlist A jegyeket tartalmazó tároló, ami tartalmazza azt is, hogy
     *              a paraméterben átadott járatra mely ülések foglaltak.
     */
    private void drawSeatMatrix(Route route, TicketsList tlist) {
        ArrayList<Integer> booked = tlist.findSeats(route);
        int seatRows = (route.getSeatCount() % 4 == 0) ? (route.getSeatCount() / 4) : (route.getSeatCount() / 4 + 1);
        seatMatrix = new ArrayList<>();
        seatMatrixPanel.removeAll();
        seatMatrixPanel.revalidate();
        seatMatrixPanel.repaint();
        seatMatrixPanel.setLayout(new GridLayout(seatRows, 4, 5, 5));
        for (int i = 0; i < (seatRows * 4); i++) {
            if ((route.getSeatCount() % 4 != 0) && (i < 4 - (route.getSeatCount() % 4))) {
                seatMatrixPanel.add(Box.createHorizontalGlue());
                seatMatrix.add(new JToggleButton());
            } else {
                JToggleButton jtb = new JToggleButton();
                jtb.setSelected(false);
                jtb.setPreferredSize(new Dimension(20, 20));
                jtb.setBorder(BorderFactory.createLineBorder(Color.DARK_GRAY));
                if (booked.isEmpty()) {
                    jtb.setBackground(Color.GREEN);
                    jtb.addItemListener(x -> {
                        if (!jtb.isSelected()) jtb.setBackground(Color.GREEN);
                    });
                } else {
                    if (booked.contains(i)) {
                        jtb.setBackground(Color.RED);
                        jtb.addItemListener(x -> {
                            if (!jtb.isSelected()) jtb.setBackground(Color.RED);
                        });
                    } else {
                        jtb.setBackground(Color.GREEN);
                        jtb.addItemListener(x -> {
                            if (!jtb.isSelected()) jtb.setBackground(Color.GREEN);
                        });
                    }
                }
                seatMatrix.add(jtb);
                seatMatrixPanel.add(jtb);
            }
        }
    }

    /**
     * Egy jegy vásárlását valósítja meg.
     *
     * @param route Az a járat, amire jegyet szeretnénk vásárolni.
     * @return A megvásárolt jegy abban az esetben, ha nem próbáltunk meg foglalt ülésre
     * jegyet foglalni.
     */
    private Ticket buyTicket(Route route) {
        ArrayList<Integer> bookedIndices = new ArrayList<>();
        for (int i = 0; i < seatMatrix.size(); i++) {
            if (seatMatrix.get(i).isSelected()) {
                if (seatMatrix.get(i).getBackground() == Color.GREEN) bookedIndices.add(i);
                else {
                    PopUpDialog.showErrorDialog("Csak szabad ülésekre foglalhat jegyet!", UserBuyTicket.this);
                    return null;
                }
            }
        }
        if(bookedIndices.isEmpty()){
            PopUpDialog.showWarningDialog("Kérem válasszon legalább egy ülést!", UserBuyTicket.this);
            return null;
        }
        return new Ticket(route, bookedIndices);
    }

    /**
     * Segédfüggvény a "buyTicket" gombhoz tartozó ActionListener megvalósításához.
     * Egy új jegyet vesz fel a paraméterben átadott tárolóba a grafikus felületen
     * kiválasztott ülésekkel és járatokkal.
     *
     * @param rList A járatokat tartalmazó tároló, amiben az új jegyen lévő járat is benne van.
     * @param tList A jegyeket tartalmazó tároló, amibe az új jegy kerül.
     */
    private void BuyTicketButtonListener(RoutesList rList, TicketsList tList) {
        int i = suitableRoutes.getSelectedIndex();
        if (i != -1) {
            String selectedRow = suitableRoutes.getModel().getElementAt(i);
            Route selectedRoute = Route.stringToRoute(selectedRow);
            Ticket newTicket = buyTicket(selectedRoute);
            if (newTicket != null) {
                tList.getTickets().add(newTicket);
                PopUpDialog.showInfoDialog("Sikeres vásárlás!", this);
                int index = rList.getRoutes().indexOf(selectedRoute);
                drawSeatMatrix(rList.getRoutes().get(index), tList);
            }
        } else {
            PopUpDialog.showErrorDialog("Kérem válasszon járatot!", UserBuyTicket.this);
        }
    }

    /**
     * Segédfüggvény a "suitableRoutes" JList-hez tartozó MouseListener megvalósításához.
     * A függvény megjeleníti az ülésrendet a grafikus felületen kiválasztott járat alapján.
     *
     * @param rList A járatokat tartalmazó tároló.
     * @param tList A jegyeket tartalmazó tároló.
     * @param e     A MouseEvent, ami meghívta ezt a függvényt és tartalmazza az egérinterakció részleteit.
     */
    private void SuitableRoutesListener(RoutesList rList, TicketsList tList, MouseEvent e) {
        int i = suitableRoutes.locationToIndex(e.getPoint());
        String selectedRow = suitableRoutes.getModel().getElementAt(i);
        Route selectedRoute = Route.stringToRoute(selectedRow);
        selectSeatsLabel.setVisible(true);
        seatMatrixPanel.setVisible(true);
        buyTicket.setVisible(true);
        int index = rList.getRoutes().indexOf(selectedRoute);
        drawSeatMatrix(rList.getRoutes().get(index), tList);
    }

    /**
     * Segédfüggvény a "listRoutes" gombhoz tartozó ActionListener-hez.
     * Listázza a grafikus felületen megadott adatoknak megfelelően a járatokat.
     *
     * @param rList A járatokat tartalmazó tároló, amiből listázzuk az adott járatokat.
     */
    private void ListButtonListener(RoutesList rList) {
        if (!start.getText().isEmpty() && !end.getText().isEmpty() && !transfers.getText().isEmpty()) {
            if (ValidateString.isString(start.getText()) &&
                    ValidateString.isString(end.getText()) &&
                    ValidateString.isNumber(transfers.getText())) {
                suitableRoutesModel.clear();
                ArrayList<String> listed = rList.listByRoutes(start.getText(), end.getText(), Integer.parseInt(transfers.getText()));
                for (String s : listed) {
                    suitableRoutesModel.addElement(s);
                }
            } else {
                PopUpDialog.showWarningDialog("Kérem minden mezőbe érvényes értéket írjon!", UserBuyTicket.this);
            }
        } else {
            PopUpDialog.showErrorDialog("Kérem minden mezőt töltsön ki!", UserBuyTicket.this);
        }
    }
}
