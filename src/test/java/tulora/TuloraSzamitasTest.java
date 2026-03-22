/*
* File: TuloraSzamitasTest.java
* Author: Varga Lívia
* Copyright: 2026, Varga Lívia
* Group: Szoft II/E
* Date: 2026-03-22
* Github: https://github.com/VLivia
* Licenc: MIT
*/

package tulora;

import org.junit.jupiter.api.Test;

import java.io.IOException;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.assertEquals;

class TuloraSzamitasTest {

    @Test
    void varosokEsAtlagfizetesekHelyesek() throws IOException {
        FajlKezelo fajlKezelo = new FajlKezelo();
        TuloraSzamitas tuloraSzamitas = new TuloraSzamitas();

        Map<String, Double> atlagok = tuloraSzamitas.varosiAtlagFizetesek(
                fajlKezelo.beolvas("tulorabt.txt")
        );

        assertEquals(6, atlagok.size());
        assertEquals(530000.00, atlagok.get("Hatvan"));
        assertEquals(360000.00, atlagok.get("Szeged"));
        assertEquals(407500.00, atlagok.get("Nyíregyháza"));
        assertEquals(255000.00, atlagok.get("Győr"));
        assertEquals(225000.00, atlagok.get("Szolnok"));
        assertEquals(256666.66666666666, atlagok.get("Budapest"));
    }
}
