/*
* File: TuloraSzamitas.java
* Author: Varga Lívia
* Copyright: 2026, Varga Lívia
* Group: Szoft II/E
* Date: 2026-03-22
* Github: https://github.com/VLivia
* Licenc: MIT
*/

package tulora;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public class TuloraSzamitas {
    public Map<String, Double> varosiAtlagFizetesek(List<Dolgozo> dolgozok) {
        Map<String, Integer> osszegVarosonkent = new LinkedHashMap<>();
        Map<String, Integer> darabVarosonkent = new LinkedHashMap<>();

        for (Dolgozo dolgozo : dolgozok) {
            String varos = dolgozo.getVaros();
            int fizetes = dolgozo.getFizetes();

            osszegVarosonkent.put(varos, osszegVarosonkent.getOrDefault(varos, 0) + fizetes);
            darabVarosonkent.put(varos, darabVarosonkent.getOrDefault(varos, 0) + 1);
        }

        Map<String, Double> atlagok = new LinkedHashMap<>();
        for (String varos : osszegVarosonkent.keySet()) {
            double atlag = (double) osszegVarosonkent.get(varos) / darabVarosonkent.get(varos);
            atlagok.put(varos, atlag);
        }

        return atlagok;
    }
}
