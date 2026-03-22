/*
* File: FajlKezelo.java
* Author: Varga Lívia
* Copyright: 2026, Varga Lívia
* Group: Szoft II/E
* Date: 2026-03-22
* Github: https://github.com/VLivia
* Licenc: MIT
*/

package tulora;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

public class FajlKezelo {
    public List<Dolgozo> beolvas(String fajlNev) throws IOException {
        List<Dolgozo> dolgozok = new ArrayList<>();
        List<String> sorok = Files.readAllLines(Path.of(fajlNev));

        for (String sor : sorok) {
            if (sor == null || sor.isBlank()) {
                continue;
            }

            String[] mezo = sor.split(":");
            if (mezo.length < 7) {
                continue;
            }

            Dolgozo dolgozo = new Dolgozo(
                    mezo[0].trim(),
                    mezo[1].trim(),
                    mezo[2].trim(),
                    mezo[3].trim(),
                    mezo[4].trim(),
                    Integer.parseInt(mezo[5].trim()),
                    Integer.parseInt(mezo[6].trim())
            );
            dolgozok.add(dolgozo);
        }

        return dolgozok;
    }
}
