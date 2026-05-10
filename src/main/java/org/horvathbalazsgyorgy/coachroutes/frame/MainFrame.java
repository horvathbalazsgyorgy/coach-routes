package org.horvathbalazsgyorgy.coachroutes.frame;

import org.horvathbalazsgyorgy.coachroutes.route.RoutesList;
import org.horvathbalazsgyorgy.coachroutes.ticket.TicketsList;
import org.horvathbalazsgyorgy.coachroutes.frame.submenu.*;
import org.horvathbalazsgyorgy.coachroutes.frame.dialog.PopUpDialog;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.io.IOException;

/**
 * Fő GUI osztály, ami az ablakot kezeli.
 */
public class MainFrame extends JFrame {
    private RoutesList routes;
    private TicketsList tickets;
    ////////////////////////////////////////////////
    private JMenuBar Menu;
    private JMenu editMenu;
    ////////////////////////////////////////////////
    private CardLayout mainCardLayout;
    private CardLayout adminCardLayout;
    ////////////////////////////////////////////////
    private JPanel mainPanel; //Main panel
    private JPanel adminPanel; //Admin panel
    ////////////////////////////////////////////////
    private static String[] cardNames = {"main", "admin", "user", "createRoute", "listRoute", "deleteRoute"};

    /**
     * A MainFrame osztály konstruktora.
     */
    public MainFrame() {
        addWindowListener(new WindowAdapter() {
            @Override
            public void windowClosing(WindowEvent e) {
                try {
                    routes.save("routes.dat");
                    tickets.save("tickets.dat");
                    dispose();
                    System.exit(0);
                } catch (IOException ex) {
                    ex.printStackTrace();
                }
            }
        });

        //Adatstruktúrák inicalizálása
        routes = new RoutesList();
        tickets = new TicketsList();
        try {
            routes.load("routes.dat");
            tickets.load("tickets.dat");
        } catch (IOException | ClassNotFoundException ex) {
            ex.printStackTrace();
        }

        //Initialization of frame
        setTitle("Coach Routes");
        setResizable(true);


        ////////////////////////////////////////////////

        //Ikon beállítása az ablaknak
        ImageIcon logo = new ImageIcon(getClass().getResource("/images/coach_icon.png"));
        //Source for the base icon: https://www.cleanpng.com/png-airport-bus-bus-stop-transit-bus-school-bus-4630647/download-png.html - Last seen: 2024.11.05
        setIconImage(logo.getImage());

        //A menüsáv inicalizálása és beállítása
        ////////////////////////////////////////////////

        initMenu();
        setJMenuBar(Menu);

        //A főmenü inicalizálása és hozzáadása az ablakhoz
        ////////////////////////////////////////////////

        mainCardLayout = new CardLayout();
        mainPanel = new JPanel(mainCardLayout);
        JPanel mainMenuPanel = new JPanel(new GridBagLayout());

        initImage(mainMenuPanel);
        initButtons(mainMenuPanel);

        mainPanel.add(mainMenuPanel, cardNames[0]);

        //Az adminisztrációs menü inicalizálása, a 3 almenüvel együtt, majd hozzáadás az ablakhoz
        ////////////////////////////////////////////////

        adminCardLayout = new CardLayout();
        adminPanel = new JPanel(adminCardLayout);
        AdminNewRoute adminNewRoute = new AdminNewRoute(routes);
        AdminListRoute adminListRoute = new AdminListRoute(routes);
        AdminDeleteRoute adminDeleteRoute = new AdminDeleteRoute(routes, tickets);
        adminPanel.add(adminNewRoute, cardNames[3]);
        adminPanel.add(adminListRoute, cardNames[4]);
        adminPanel.add(adminDeleteRoute, cardNames[5]);
        mainPanel.add(adminPanel, cardNames[1]);

        //A felhasználói menü inicializálása és hozzáadása az ablakhoz
        ////////////////////////////////////////////////

        mainPanel.add(new UserBuyTicket(routes, tickets), cardNames[2]);

        //Komponensek hozzáadása az ablakhoz
        ////////////////////////////////////////////////
        add(mainPanel);
        setSize(1250, 750);
    }

    /**
     * Segédfüggvény, a gombok inicializálását végzi el a megadott panel jobb oldalán.
     *
     * @param panel Az a panel, amin szeretnénk, hogy a gombok szerepeljenek.
     */
    private void initButtons(JPanel panel) {
        GridBagConstraints mainButtonConstraints = new GridBagConstraints();

        JLabel buttonsLabel = new JLabel("Kérem válasszon az alábbiak közül:");
        JButton buttonAdmin = new JButton("Adminisztrációs felület");
        JButton buttonUser = new JButton("Felhasználói felület");
        JButton buttonExit = new JButton("Kilépés");

        buttonAdmin.setPreferredSize(new Dimension(250, 100));
        buttonUser.setPreferredSize(new Dimension(250, 100));
        buttonExit.setPreferredSize(new Dimension(250, 100));

        buttonAdmin.addActionListener(x -> {
            mainCardLayout.show(mainPanel, cardNames[1]);
            adminCardLayout.show(adminPanel, cardNames[3]);
            Menu.setVisible(true);
            editMenu.setVisible(true);
        });
        buttonUser.addActionListener(x -> {
            mainCardLayout.show(mainPanel, cardNames[2]);
            Menu.setVisible(true);
            editMenu.setVisible(false);
        });
        buttonExit.addActionListener(x -> {
            try {
                routes.save("routes.dat");
                tickets.save("tickets.dat");
                dispose();
                System.exit(0);
            } catch (IOException ex) {
                ex.printStackTrace();
            }
        });

        mainButtonConstraints.gridx = 1;
        mainButtonConstraints.gridy = 0;
        mainButtonConstraints.insets = new Insets(10, 10, 10, 10);
        mainButtonConstraints.weightx = 1.0;
        mainButtonConstraints.weighty = 0.1;
        panel.add(buttonsLabel, mainButtonConstraints);

        mainButtonConstraints.gridy = 1;
        mainButtonConstraints.weighty = 1.0;
        mainButtonConstraints.anchor = GridBagConstraints.CENTER;
        mainButtonConstraints.fill = GridBagConstraints.BOTH;
        panel.add(buttonAdmin, mainButtonConstraints);

        mainButtonConstraints.gridy = 2;
        panel.add(buttonUser, mainButtonConstraints);

        mainButtonConstraints.gridy = 3;
        panel.add(buttonExit, mainButtonConstraints);
    }

    /**
     * Segédfüggvény, a megadott panel bal oldalát inicializálja.
     *
     * @param panel A panel, amin inicializálni szeretnénk a komponenseket.
     */
    private void initImage(JPanel panel) {
        ImageIcon imageLeft = new ImageIcon(getClass().getResource("/images/coach_image.png"));
        JLabel welcomeLabel = new JLabel("Üdvözöljük a Coach Routes-nál - Az óperenciás tengeren túlra és vissza...");
        JLabel imageLabel = new JLabel();
        imageLabel.setIcon(imageLeft);

        GridBagConstraints mainImageConstraints = new GridBagConstraints();
        mainImageConstraints.gridx = 0;
        mainImageConstraints.gridy = 0;
        mainImageConstraints.insets = new Insets(5, 10, 0, 10);
        mainImageConstraints.weightx = 1.0;
        mainImageConstraints.weighty = 0.1;
        panel.add(welcomeLabel, mainImageConstraints);

        mainImageConstraints.gridy = 1;
        mainImageConstraints.gridheight = 3;
        mainImageConstraints.weightx = 1.0;
        mainImageConstraints.weighty = 1.0;
        panel.add(imageLabel, mainImageConstraints);
        panel.addComponentListener(new ComponentAdapter() {
            @Override
            public void componentResized(ComponentEvent e) {
                if (panel.getWidth() > 0 && panel.getHeight() > 0) {
                    ImageIcon imageResized = new ImageIcon(imageLeft.getImage().
                            getScaledInstance((int) (panel.getWidth() * 0.4),
                                    (int) (panel.getHeight() * 0.6), Image.SCALE_SMOOTH));
                    imageLabel.setIcon(imageResized);
                }
            }
        });
    }

    /**
     * Segédfüggvény, a menüsáv inicializálása a feladata.
     */
    private void initMenu() {
        Menu = new JMenuBar();
        JMenu navigationMenu = new JMenu("Navigáció");
        editMenu = new JMenu("Szerkesztés");
        JMenu helpMenu = new JMenu("Súgó");

        JMenuItem navigateBack = new JMenuItem("Vissza");
        JMenuItem navigateExit = new JMenuItem("Kilépés");

        JMenuItem editCreateRoute = new JMenuItem("Járat létrehozása");
        JMenuItem editListRoute = new JMenuItem("Járatok listázása");
        JMenuItem editDeleteRoute = new JMenuItem("Járat törlése");

        JMenuItem about = new JMenuItem("Névjegy");

        navigateBack.addActionListener(x -> {
            mainCardLayout.show(mainPanel, cardNames[0]);
            Menu.setVisible(false);
        });
        navigateExit.addActionListener(x -> {
            try {
                routes.save("routes.dat");
                tickets.save("tickets.dat");
                dispose();
                System.exit(0);
            } catch (IOException ex) {
                ex.printStackTrace();
            }
        });
        editCreateRoute.addActionListener(x -> switchToAdmin(cardNames[3]));
        editListRoute.addActionListener(x -> switchToAdmin(cardNames[4]));
        editDeleteRoute.addActionListener(x -> switchToAdmin(cardNames[5]));
        about.addActionListener(x -> PopUpDialog.showInfoDialog("Fejlesztő: Horváth Balázs György\n" +
                "E-mail: horvath.balazs.gyorgy@gmail.com", mainPanel));

        navigationMenu.add(navigateBack);
        navigationMenu.add(navigateExit);

        editMenu.add(editCreateRoute);
        editMenu.add(editListRoute);
        editMenu.add(editDeleteRoute);

        helpMenu.add(about);

        Menu.add(navigationMenu);
        Menu.add(editMenu);
        Menu.add(helpMenu);

        Menu.setVisible(false);
    }

    /**
     * Segédfüggvény, átirányít az adminisztrációs felület megfelelő részére
     *
     * @param cardName A CardLayout kívánt nézetéhez tartozó kártyanév.
     */
    private void switchToAdmin(String cardName) {
        adminCardLayout.show(adminPanel, cardName);
    }

    //////////////////////////////////////////////////////////////

    public static void main(String[] args) {
        MainFrame frame = new MainFrame();
        frame.setVisible(true);
    }
}
