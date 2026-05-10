package org.horvathbalazsgyorgy.coachroutes.route;

import org.horvathbalazsgyorgy.coachroutes.ticket.TicketsList;
import org.horvathbalazsgyorgy.coachroutes.utility.SerializeObject;

import java.io.*;
import java.util.*;

/**
 * A járatokat tartalmazó osztály.
 */
public class RoutesList implements SerializeObject {
    private static Map<String, Comparator<Route>> routeComparator = new HashMap<>();
    private ArrayList<Route> routes;

    static {
        routeComparator.put("Kiindulópont", Comparator.comparing(Route::getRouteStart));
        routeComparator.put("Úticél", Comparator.comparing(Route::getRouteEnd));
        routeComparator.put("Jegyár", Comparator.comparing(Route::getTicketPrice));
        routeComparator.put("Utazási idő", Comparator.comparing(Route::getTravelTime));
        routeComparator.put("Távolság", Comparator.comparing(Route::getDistance));
        routeComparator.put("Átszállások", Comparator.comparing(Route::getTransfers));
        routeComparator.put("Ülések száma", Comparator.comparing(Route::getSeatCount));
    }

    /**
     * A RoutesList osztály konstruktora, létrehoz egy üres tárolót.
     */
    public RoutesList() {
        routes = new ArrayList<>();
    }

    /**
     * Getter metódus, visszadja a tárolót.
     *
     * @return A tároló.
     */
    public ArrayList<Route> getRoutes() {
        return routes;
    }

    /**
     * Egy adott útvonal felvétele a tárolóba, ha az még nem nincs benne.
     *
     * @param route Az útvonal, amit fel szeretnénk venni
     * @return Be került-e az útvonal a tárolóba.
     */
    public boolean addRoute(Route route) {
        if (routes.contains(route)) return false;
        else {
            routes.add(route);
            return true;
        }
    }

    /**
     * A megadott paraméter alapján rendezi a tároló elemeit.
     *
     * @param str A rendezés alapja. Ha ez "Nincs", akkor nincs rendezés.
     * @return A rendezett tároló egy String formájában.
     */
    public String sortRoutes(String str) {
        StringBuilder listed = new StringBuilder();
        if (!str.equals("Nincs")) Collections.sort(routes, routeComparator.get(str));
        for (Route route : routes) {
            listed.append(route.toString()).append("\n");
        }
        return listed.toString();
    }

    /**
     * A megadott paraméterektől függően listázza a tároló elemeit.
     *
     * @param start A kiindulópont, lehet üres String is.
     * @param end   Az úticél, szintén lehet üres String.
     * @return A listázott tároló egy ArrayList formájában.
     */
    public ArrayList<String> listByRoutes(String start, String end) {
        ArrayList<String> listedRoutes = new ArrayList<>();
        int index = 1;
        for (Route route : routes) {
            if (!start.isEmpty() && !end.isEmpty()) {
                if (route.getRouteStart().equals(start) && route.getRouteEnd().equals(end)) {
                    listedRoutes.add((index++) + ". " + route + "\n");
                }
            } else if (start.isEmpty() && end.isEmpty()) {
                listedRoutes.add((index++) + ". " + route + "\n");
            } else if (route.getRouteStart().equals(start) || route.getRouteEnd().equals(end)) {
                listedRoutes.add((index++) + ". " + route + "\n");
            }
        }
        return listedRoutes;
    }

    /**
     * Túlterhelt függvény, a megadott paraméterektől függően listázza a tároló elemeit.
     *
     * @param start Kiindulópont, nem lehet üres String.
     * @param end   Úticél, nem lehet üres String.
     * @param trs   Az átszállások száma, 0 vagy annál nagyobbnak kell lennie.
     * @return A listázott tároló egy ArrayList formájában.
     */
    public ArrayList<String> listByRoutes(String start, String end, int trs) {
        ArrayList<String> routesToBuy = new ArrayList<>();
        int index = 1;
        for (Route route : routes) {
            if (route.getRouteStart().equals(start) && route.getRouteEnd().equals(end) && route.getTransfers() <= trs) {
                routesToBuy.add((index++) + ". " + route + "\n");
            }
        }
        return routesToBuy;
    }

    /**
     * A megadott járatot törli, a járatra szóló jegyekkel együtt.
     *
     * @param route   A törlendő járat.
     * @param tickets A jegyek tárolója, amiben megkeressük a járatra szóló jegyeket.
     */
    public void deleteRoute(Route route, TicketsList tickets) {
        tickets.deleteTicketsWithRoute(route);
        routes.remove(route);
    }

    /**
     * Felüldefiniálja a SerializeObject interfész "save()" metódusát,
     * a megadott fájlba kimenti a járatokat.
     *
     * @param fileName A fájl neve, amibe menteni szeretnénk.
     * @throws IOException Ha a megadott fájl nem található, vagy I/O hiba történt a
     *                     szerializálás során.
     */
    public void save(String fileName) throws IOException {
        FileOutputStream fos = new FileOutputStream(fileName);
        ObjectOutputStream out = new ObjectOutputStream(fos);
        out.writeObject(routes);
        out.close();
    }

    /**
     * Felüldefiniálja a SerializeObject interfész "load()" metódusát,
     * a megadott fájlból betölti a járatokat.
     *
     * @param fileName A fájl, amiből be szeretnénk tölteni az adatokat.
     * @throws IOException            Ha a megadott fájl nem található, vagy I/O hiba történt a
     *                                deszerializálás során.
     * @throws ClassNotFoundException Ha a szerializált objektum osztálya nem található.
     */
    public void load(String fileName) throws IOException, ClassNotFoundException {
        FileInputStream fis = new FileInputStream(fileName);
        ObjectInputStream in = new ObjectInputStream(fis);
        routes = (ArrayList<Route>) in.readObject();
        in.close();
    }
}
