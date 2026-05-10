package org.horvathbalazsgyorgy.coachroutes.ticket;

import org.horvathbalazsgyorgy.coachroutes.route.Route;
import org.horvathbalazsgyorgy.coachroutes.utility.SerializeObject;

import java.io.*;
import java.util.ArrayList;

/**
 * A jegyeket tartalmazó osztály.
 */
public class TicketsList implements SerializeObject {
    private ArrayList<Ticket> tickets;

    /**
     * A TicketsList osztály konstruktora, létrehoz egy üres ArrayList-et.
     */
    public TicketsList() {
        tickets = new ArrayList<>();
    }

    /**
     * Getter metódus, visszadja az eltárolt jegyeket.
     *
     * @return A tároló.
     */
    public ArrayList<Ticket> getTickets() {
        return tickets;
    }

    /**
     * Ellenőrzi, hogy a megadott járatra szól-e legalább egy jegy.
     *
     * @param route A járat, amire keressük, hogy szól-e jegy.
     * @return Szól-e jegy az adott járatra. Ha a tároló üres (vagyis nincsenek vásárolt jegyek),
     * akkor nincsen jegy az adott járatra.
     */
    public boolean isThereATicket(Route route) {
        if (tickets.isEmpty()) return false;
        for (Ticket ticket : tickets) {
            if (ticket.getRoute().equals(route)) return true;
        }
        return false;
    }

    /**
     * Megkeresi, hogy az adott járatra mely ülések vannak lefoglalva.
     *
     * @param route A megadott járat, aminek szeretnénk tudni az ülések foglaltságát.
     * @return Egy ArrayList, amiben benne vannak a foglalt ülések sorszámai. Ha üres a tároló
     * vagy egy jegy sem szól az adott járatra, akkor egy üres ArrayList-et ad vissza.
     */
    public ArrayList<Integer> findSeats(Route route) {
        if (tickets.isEmpty() || !isThereATicket(route)) return new ArrayList<>();
        ArrayList<Integer> foundSeats = new ArrayList<>();
        for (Ticket ticket : tickets) {
            if (ticket.getRoute().equals(route)) {
                foundSeats.addAll(ticket.getBookedSeats());
            }
        }
        return foundSeats;
    }

    /**
     * Törli azokat a jegyeket a tárolóból, amelyek az adott járatra szólnak.
     *
     * @param route Az a járat, amiről az összes oda szóló jegyet törölni szeretnénk.
     */
    public void deleteTicketsWithRoute(Route route) {
        tickets.removeIf(ticket -> ticket.getRoute().equals(route));
    }

    /**
     * Felüldefiniálja a SerializeObject interfész "save()" metódusát,
     * a megadott fájlba kimenti az összes jegyet.
     *
     * @param fileName A fájl neve, amibe menteni szeretnénk.
     * @throws IOException Ha a megadott fájl nem található, vagy I/O hiba történt a
     *                     szerializálás során.
     */
    public void save(String fileName) throws IOException {
        FileOutputStream fos = new FileOutputStream(fileName);
        ObjectOutputStream out = new ObjectOutputStream(fos);
        out.writeObject(tickets);
        out.close();
    }

    /**
     * Felüldefiniálja a SerializeObject interfész "load()" metódusát,
     * a megadott fájlból betölti a jegyeket.
     *
     * @param fileName A fájl, amiből be szeretnénk tölteni az adatokat.
     * @throws IOException            Ha a megadott fájl nem található, vagy I/O hiba történt a
     *                                deszerializálás során.
     * @throws ClassNotFoundException Ha a szerializált objektum osztálya nem található.
     */
    public void load(String fileName) throws IOException, ClassNotFoundException {
        FileInputStream fis = new FileInputStream(fileName);
        ObjectInputStream in = new ObjectInputStream(fis);
        tickets = (ArrayList<Ticket>) in.readObject();
        in.close();
    }
}
