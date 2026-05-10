package org.horvathbalazsgyorgy.coachroutes.frame;

import javax.swing.*;
import java.awt.*;

/**
 * Az útvonal előnézetét megvalósító osztály.
 */
public class RoutePreview extends JPanel {
    private final String startPoint;
    private final String endPoint;
    private final String dist;
    private final String time;

    /**
     * Az osztály konstruktora.
     *
     * @param sp A járat kiindulópontja.
     * @param ep A járat úticélja.
     * @param d  Az út távolsága.
     * @param t  Az út megtételéhez szükséges idő.
     */
    public RoutePreview(String sp, String ep, String d, String t) {
        startPoint = sp;
        endPoint = ep;
        dist = d;
        time = t;
    }

    /**
     * Felüldefiniált metódus, kirajzolja az útvonal előnézetét,
     * amikor a tartalmazó osztályt példányosítjuk.
     *
     * @param g Graphics objektum, amibe a kívánt alakzatot megrajzoljuk.
     */
    public void paintComponent(Graphics g) {
        Graphics2D g2d = (Graphics2D) g;
        g2d.setPaint(Color.decode("#FFD700"));

        int startY = (getHeight() / 8) + 10;
        int endY = (getHeight() - getHeight() / 8) - 10;

        g2d.setStroke(new BasicStroke(8));
        g2d.drawLine(getWidth() / 2, startY, getWidth() / 2, endY);

        g2d.fillOval((getWidth() / 2) - 15, startY - 30, 30, 30);
        g2d.fillOval((getWidth() / 2) - 15, endY, 30, 30);
        g2d.setPaint(Color.black);

        g2d.drawString(startPoint, (getWidth() / 2) + 20, startY - 10);
        g2d.drawString(endPoint, (getWidth() / 2) + 20, endY + 20);
        g2d.drawString(dist + " km", (getWidth() / 2) + 20, (getHeight() / 2) - 10);
        g2d.drawString(time + " perc", (getWidth() / 2) + 20, (getHeight() / 2) + 10);
    }
}
