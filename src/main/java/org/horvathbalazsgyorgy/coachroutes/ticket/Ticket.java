package org.horvathbalazsgyorgy.coachroutes.ticket;

import org.horvathbalazsgyorgy.coachroutes.route.Route;

import java.io.Serializable;
import java.util.ArrayList;

/**
 * Egy darab jegyet modellező osztály, ami implementálja a Serializable interfészt.
 */
public class Ticket implements Serializable {
    private Route route;
    private ArrayList<Integer> bookedSeats;

    /**
     * A Ticket osztály konstruktora. Létrehoz egy új jegyet.
     *
     * @param route       A járat, amire az adott jegy szól.
     * @param bookedSeats A járatra lefoglalt ülések.
     */
    public Ticket(Route route, ArrayList<Integer> bookedSeats) {
        this.route = route;
        this.bookedSeats = bookedSeats;
    }

    public Route getRoute() {
        return route;
    }

    public ArrayList<Integer> getBookedSeats() {
        return bookedSeats;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Ticket ticket = (Ticket) obj;
        return (route.equals(ticket.getRoute()) && bookedSeats.containsAll(ticket.bookedSeats));
    }
}
