package org.horvathbalazsgyorgy.coachroutes.route;

import org.horvathbalazsgyorgy.coachroutes.ticket.*;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

/**
 * A RoutesList osztály függvényeinek a tesztelése
 */
class RoutesListTest {
    private RoutesList list;
    private static String fileName = "testRoutes.dat";

    /**
     * A tesztelés során létrehozott tesztfájl törlése.
     */
    @AfterAll
    static void tearDownFile(){
        File testFile = new File(fileName);
        if(testFile.exists()){
            testFile.delete();
        }
    }

    /**
     * A teszteléshez szükséges adatszerkezet feltöltése adatokkal minden teszt előtt.
     */
    @BeforeEach
    void setUp(){
        list = new RoutesList();
        list.addRoute(new Route("Budapest", "Esztergom", 1850, 80,
                65,0 , 50));
        list.addRoute(new Route("Székesfehérvár", "Veszprém", 1500, 50,
                35,0 , 55));
        list.addRoute(new Route("Vác", "Szob", 990, 40,
                25, 0, 40));
        list.addRoute(new Route("Debrecen", "Nyíregyháza", 1250,
                55, 40,1, 60));
        list.addRoute(new Route("Budapest", "Hatvan", 1400, 60,
                50,0, 48));
    }

    /**
     * Az addRoute() tesztelése két esetet vizsgál:
     *      A hozzáadni kívánt járat még nincs benne a tárolóban.
     *      A hozzáadni kívánt járat már benne van a tárolóban.
     */
    @Test
    void testAddRoute() {
        Route routeOne = new Route("Budapest", "Székesfehérvár", 2000, 90,
                70,0 , 70);
        Route routeTwo = new Route("Székesfehérvár", "Veszprém", 1500, 50,
                35,0 , 55);

        assertTrue(list.addRoute(routeOne));
        assertFalse(list.addRoute(routeTwo));
    }

    /**
     * A sortRoutes() tesztelése abban az esetben, amikor nincs rendezés.
     */
    @Test
    void testSortRoutesNoSort(){
        StringBuilder sorted = new StringBuilder();
        for(Route route : list.getRoutes()){
            sorted.append(route.toString()).append("\n");
        }
        assertEquals(sorted.toString(), list.sortRoutes("Nincs"));
    }

    /**
     * A sortRoutes() tesztelése egy adott rendezési szempont szerint.
     */
    @Test
    void testSortRoutesSort(){
        String sorted = "Budapest Esztergom 1850 80 65 0 50\n" +
                "Budapest Hatvan 1400 60 50 0 48\n" +
                "Debrecen Nyíregyháza 1250 55 40 1 60\n" +
                "Székesfehérvár Veszprém 1500 50 35 0 55\n" +
                "Vác Szob 990 40 25 0 40\n";

        assertEquals(sorted, list.sortRoutes("Kiindulópont"));
    }

    /**
     * A teszt a következő eseteket vizsgálja:
     *      Mindkét paraméter meg van adva.
     *      Az egyik paraméter üres String.
     */
    @Test
    void testListByRoutes(){
        assertEquals(new ArrayList<String>(List.of("1. Budapest Esztergom 1850 80 65 0 50\n")),
                list.listByRoutes("Budapest", "Esztergom"));
        assertEquals(new ArrayList<String>(List.of("1. Debrecen Nyíregyháza 1250 55 40 1 60\n")),
                list.listByRoutes("", "Nyíregyháza"));
        assertEquals(new ArrayList<String>(List.of("1. Budapest Esztergom 1850 80 65 0 50\n",
                "2. Budapest Hatvan 1400 60 50 0 48\n")),
                    list.listByRoutes("Budapest", ""));

    }

    /**
     * A teszt azt az esetet teszteli, amikor a listByRoutes()
     * metódus mindkét paramétere az üres String.
     */
    @Test
    void testListByRoutesNoParameters(){
        ArrayList<String> listed = new ArrayList<>();
        for(int i = 0; i < list.getRoutes().size(); i++){
            listed.add((i + 1) + ". " + list.getRoutes().get(i) + "\n");
        }

        assertEquals(listed, list.listByRoutes("", ""));
    }

    /**
     * A három paraméteres listByRoutes() függvény tesztelése.
     */
    @Test
    void testListByRoutesThreeParameters(){
        ArrayList<String> listed = new ArrayList<>();
        listed.add("1. Vác Szob 990 40 25 0 40\n");

        assertEquals(listed, list.listByRoutes("Vác", "Szob", 1));
        assertEquals(new ArrayList<>(), list.listByRoutes("Budapest", "Siófok", 0));
    }

    /**
     * Egy járat (és a hozzá tartozó jegyek) törlésének a tesztelése.
     */
    @Test
    void testDeleteRoute(){
        ArrayList<Integer> seats = new ArrayList<>();
        seats.add(3);
        seats.add(4);
        TicketsList ticketslist = new TicketsList();
        ticketslist.getTickets().add(new Ticket(list.getRoutes().get(2), seats));
        list.deleteRoute(list.getRoutes().get(2), ticketslist);

        assertTrue(ticketslist.getTickets().isEmpty());
        assertEquals(4, list.getRoutes().size());
    }

    /**
     * A betöltés tesztelése abban az esetben, amikor egy nem létező
     * fájlból próbálunk adatokat betölteni.
     */
    @Test
    void testLoadRoutesFileNotFound() {
        assertThrows(IOException.class, () -> list.load("test.dat"));
    }

    /**
     * A mentés és betöltés tesztelése.
     * @throws IOException Ha a megadott fájl nem található, vagy I/O hiba történt a
     *      * deszerializálás során.
     *      * @throws ClassNotFoundException Ha a szerializált objektum osztálya nem található.
     */
    @Test
    void testSaveAndLoadRoutes() throws IOException, ClassNotFoundException{
        list.save(fileName);
        RoutesList newList = new RoutesList();
        newList.load(fileName);
        assertEquals(list.getRoutes(), newList.getRoutes());
    }
}