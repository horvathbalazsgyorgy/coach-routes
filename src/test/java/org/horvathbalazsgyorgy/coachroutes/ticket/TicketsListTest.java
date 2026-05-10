package org.horvathbalazsgyorgy.coachroutes.ticket;

import org.horvathbalazsgyorgy.coachroutes.route.*;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

/**
 * A TicketsList osztály függvényeinek a tesztelése
 */
class TicketsListTest {
    private TicketsList tickets;
    private RoutesList routes;
    private static String fileName = "testTickets.dat";

    /**
     * A tesztelés során létrehozott tesztfájl törlése.
     */
    @AfterAll
    static void tearDownFile() {
        File testFile = new File(fileName);
        if(testFile.exists()){
            testFile.delete();
        }
    }

    /**
     * A teszteléshez szükséges adatszerkezetek feltöltése adatokkal minden teszt előtt.
     */
    @BeforeEach
    void setUp() {
        tickets = new TicketsList();
        routes = new RoutesList();
        routes.addRoute(new Route("Budapest", "Szeged", 3500, 180,
                150, 1, 70));
        routes.addRoute(new Route("Tatabánya", "Győr", 2000, 90,
                70, 0, 60));
        routes.addRoute(new Route("Sopron", "Győr", 1750, 75,
                70, 0, 52));
        routes.addRoute(new Route("Szeged", "Békéscsaba", 2250, 85,
                75, 1, 58));
        tickets.getTickets().add(new Ticket(routes.getRoutes().getFirst(), new ArrayList<>(List.of(10, 11, 12, 13))));
        tickets.getTickets().add(new Ticket(routes.getRoutes().get(1), new ArrayList<>(List.of(1, 2, 5, 6))));
        tickets.getTickets().add(new Ticket(routes.getRoutes().get(1), new ArrayList<>(List.of(25, 26, 27))));
        tickets.getTickets().add(new Ticket(routes.getRoutes().getLast(), new ArrayList<>(List.of(40, 41, 42, 43, 44))));
    }

    /**
     * Az isThereATicket() függvény tesztelése az alábbi esetekben:
     *      Van a az adott járatra foglalt jegy.
     *      Nincs az adott járatra foglalt jegy.
     *      Egyáltalán nincsenek jegyek.
     */
    @Test
    void testIsThereATicket(){
        TicketsList emptyTickets = new TicketsList();
        assertTrue(tickets.isThereATicket(routes.getRoutes().getFirst()));
        assertFalse(tickets.isThereATicket(routes.getRoutes().get(2)));
        assertFalse(emptyTickets.isThereATicket(routes.getRoutes().getLast()));
    }

    /**
     * A findSeats() metódus tesztelése.
     */
    @Test
    void testFindSeats(){
        TicketsList emptyTickets = new TicketsList();
        assertEquals(new ArrayList<>(List.of(1, 2, 5, 6, 25, 26, 27)), tickets.findSeats(routes.getRoutes().get(1)));
        assertEquals(new ArrayList<>(), emptyTickets.findSeats(routes.getRoutes().getLast()));
        assertEquals(new ArrayList<>(), tickets.findSeats(routes.getRoutes().get(2)));
    }

    /**
     * Egy adott járathoz tartozó jegy törlésének a tesztelése.
     */
    @Test
    void testDeleteTicketsWithRoute(){
        tickets.deleteTicketsWithRoute(routes.getRoutes().get(1));
        assertEquals(2, tickets.getTickets().size());
    }

    /**
     * A betöltés tesztelése abban az esetben, amikor egy nem létező
     * fájlból próbálunk adatokat betölteni.
     */
    @Test
    void testLoadTicketsFileNotFound(){
        assertThrows(IOException.class, () -> tickets.load(fileName));
    }

    /**
     * A mentés és betöltés tesztelése.
     * @throws IOException Ha a megadott fájl nem található, vagy I/O hiba történt a
     *      * deszerializálás során.
     *      * @throws ClassNotFoundException Ha a szerializált objektum osztálya nem található.
     */
    @Test
    void testSaveAndLoadTickets() throws IOException, ClassNotFoundException {
        tickets.save(fileName);
        TicketsList newTickets = new TicketsList();
        newTickets.load(fileName);
        assertEquals(tickets.getTickets(), newTickets.getTickets());
    }
}