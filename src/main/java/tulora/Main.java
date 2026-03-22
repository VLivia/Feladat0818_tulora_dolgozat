/*
* File: Main.java
* Author: Varga Lívia
* Copyright: 2026, Varga Lívia
* Group: Szoft II/E
* Date: 2026-03-22
* Github: https://github.com/VLivia
* Licenc: MIT
*/

package tulora;

import java.io.IOException;
import java.util.List;
import java.util.Map;

public class Main {
    public static void main(String[] args) {
        String fajlNev = "tulorabt.txt";

        FajlKezelo fajlKezelo = new FajlKezelo();
        TuloraSzamitas szamitas = new TuloraSzamitas();

        try {
            List<Dolgozo> dolgozok = fajlKezelo.beolvas(fajlNev);
            Map<String, Double> atlagok = szamitas.varosiAtlagFizetesek(dolgozok);

            System.out.println("Városok és átlagfizetések:");
            atlagok.forEach((varos, atlag) ->
                    System.out.printf("%s - %.2f Ft%n", varos, atlag)
            );
        } catch (IOException e) {
            System.out.println("Hiba a fájl beolvasásakor: " + e.getMessage());
        } catch (NumberFormatException e) {
            System.out.println("Hibás számformátum a fájlban: " + e.getMessage());
        }
    }
}
