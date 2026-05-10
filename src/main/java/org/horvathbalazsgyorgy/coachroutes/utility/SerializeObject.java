package org.horvathbalazsgyorgy.coachroutes.utility;

import java.io.IOException;

/**
 * Interfész az objektumok mentéséhez és betöltéséhez
 */
public interface SerializeObject {
    /**
     * Szerializáló metódus, a megadott fájlba kimenti az adatokat.
     *
     * @param fileName A fájl neve, amibe menteni szeretnénk.
     * @throws IOException Ha a megadott fájl nem található, vagy I/O hiba történt a
     *                     szerializálás során.
     */
    void save(String fileName) throws IOException;

    /**
     * Deszerializáló metódus, a megadott fájlból betölti az adatokat.
     *
     * @param fileName A fájl, amiből be szeretnénk tölteni az adatokat.
     * @throws IOException            Ha a megadott fájl nem található, vagy I/O hiba történt a
     *                                deszerializálás során.
     * @throws ClassNotFoundException Ha a szerializált objektum osztálya nem található.
     */
    void load(String fileName) throws IOException, ClassNotFoundException;
}
