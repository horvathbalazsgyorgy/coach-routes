package org.horvathbalazsgyorgy.coachroutes.frame.dialog;

import javax.swing.JOptionPane;
import javax.swing.JPanel;

/**
 * Segédosztály a felugró párbeszéd ablakok kezelésére.
 */
public class PopUpDialog extends JOptionPane {

    /**
     * Az osztály privát konstruktora, vagyis nem lehet példányosítani az osztályt.
     */
    private PopUpDialog() {
    }

    /**
     * Felugró párbeszéd ablak, ami egy hibát jelez.
     *
     * @param message Az üzenet/hiba, amit közölni szeretnénk a felhasználóval.
     * @param panel   A panel, amihez hozzá csatoljuk a felugró ablakot.
     */
    public static void showErrorDialog(String message, JPanel panel) {
        showMessageDialog(panel, message, "Hiba", JOptionPane.ERROR_MESSAGE);
    }

    /**
     * Felugró párbeszéd ablak, ami egy figyelmeztetést tartalmaz.
     *
     * @param message Az üzenet/figyelmeztetés, amit közölni szeretnénk a felhasználóval.
     * @param panel   A panel, amihez hozzácsatoljuk a felugró ablakot.
     */
    public static void showWarningDialog(String message, JPanel panel) {
        showMessageDialog(panel, message, "Figyelmeztetés", JOptionPane.WARNING_MESSAGE);
    }

    /**
     * Felugró párbeszéd ablak, ami általános információkról ad tájékoztatást.
     *
     * @param message Az információ, amit a felhasználóval közölni szeretnénk.
     * @param panel   A panel, amihez hozzácsatoljuk a felugró ablakot.
     */
    public static void showInfoDialog(String message, JPanel panel) {
        showMessageDialog(panel, message, "Információ", JOptionPane.INFORMATION_MESSAGE);
    }
}
