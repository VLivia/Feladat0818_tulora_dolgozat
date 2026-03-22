/*
* File: Dolgozo.java
* Author: Varga Lívia
* Copyright: 2026, Varga Lívia
* Group: Szoft II/E
* Date: 2026-03-22
* Github: https://github.com/VLivia
* Licenc: MIT
*/

package tulora;

public class Dolgozo {
    private final String vezetekNev;
    private final String anyaNeve;
    private final String varos;
    private final String cim;
    private final String szuletes;
    private final int fizetes;
    private final int jutalom;

    public Dolgozo(String vezetekNev, String anyaNeve, String varos, String cim, String szuletes, int fizetes, int jutalom) {
        this.vezetekNev = vezetekNev;
        this.anyaNeve = anyaNeve;
        this.varos = varos;
        this.cim = cim;
        this.szuletes = szuletes;
        this.fizetes = fizetes;
        this.jutalom = jutalom;
    }

    public String getVaros() {
        return varos;
    }

    public int getFizetes() {
        return fizetes;
    }
}
