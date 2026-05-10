package org.horvathbalazsgyorgy.coachroutes.route;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

/**
 * A Route osztály "stringToRoute()" függvényének a tesztelése.
 */
class RouteTest {

    @Test
    void testStringToRoute(){
        String routeString = "3. Budapest Székesfehérvár 1850 91 67 0 60\n";
        Route route = new Route("Budapest", "Székesfehérvár", 1850, 91,
                67, 0, 60);
        assertEquals(route, Route.stringToRoute(routeString));
    }
}