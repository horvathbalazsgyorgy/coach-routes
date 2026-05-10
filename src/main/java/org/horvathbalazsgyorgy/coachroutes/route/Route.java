package org.horvathbalazsgyorgy.coachroutes.route;

import java.io.Serializable;

/**
 * Egy darab járatot modellező osztály, implementálja a Serializable interfészt.
 */
public class Route implements Serializable {
    private String routeStart;
    private String routeEnd;
    private int ticketPrice;
    private int travelTime;
    private int distance;
    private int transfers;
    private int seatCount;

    /**
     * A Route osztály konstruktora. Létrehoz egy járatot.
     *
     * @param routeStart  A járat kiindulópontja. Nem lehet üres String.
     * @param routeEnd    A járat úticélja. Nem lehet üres String.
     * @param ticketPrice A jegyár.
     * @param travelTime  Az út megtételéhez szükséges idő percben.
     * @param distance    A kiindulóponttól a végállomásig megtett távolság km-ben.
     * @param transfers   A szükséges átszállások száma.
     * @param seats       Az ülések száma.
     */
    public Route(String routeStart, String routeEnd, int ticketPrice, int travelTime, int distance, int transfers, int seats) {
        this.routeStart = routeStart;
        this.routeEnd = routeEnd;
        this.ticketPrice = ticketPrice;
        this.travelTime = travelTime;
        this.distance = distance;
        this.transfers = transfers;
        this.seatCount = seats;
    }

    public String getRouteStart() {
        return routeStart;
    }

    public String getRouteEnd() {
        return routeEnd;
    }

    public int getTicketPrice() {
        return ticketPrice;
    }

    public int getTravelTime() {
        return travelTime;
    }

    public int getDistance() {
        return distance;
    }

    public int getTransfers() {
        return transfers;
    }

    public int getSeatCount() {
        return seatCount;
    }

    /**
     * A megadott String-ből egy járatot készít.
     *
     * @param route A járat egy String formájában.
     * @return Egy új Route példány, ami a megadott paraméterből lett elő állítva.
     */
    public static Route stringToRoute(String route) {
        String[] selected = route.split(" ");
        return new Route(selected[1], selected[2], Integer.parseInt(selected[3]),
                Integer.parseInt(selected[4]), Integer.parseInt(selected[5]), Integer.parseInt(selected[6]),
                Integer.parseInt(selected[7].trim()));
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Route route = (Route) obj;
        return (route.getRouteStart().equals(routeStart) && route.getRouteEnd().equals(routeEnd) && route.getTicketPrice() == ticketPrice &&
                route.getTravelTime() == travelTime && route.getDistance() == distance && route.getTransfers() == transfers &&
                route.getSeatCount() == seatCount);
    }

    @Override
    public String toString() {
        return routeStart + " " + routeEnd + " " + ticketPrice + " " +
                travelTime + " " + distance + " " + transfers + " " + seatCount;
    }
}
