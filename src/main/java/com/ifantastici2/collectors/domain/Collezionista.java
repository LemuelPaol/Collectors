package com.ifantastici2.collectors.domain;

import java.util.ArrayList;
import java.util.List;

/** 
 * @author Davide Rossi
 * @author Lemuel Paolini
 */

public class Collezionista extends Persona {
    private List<Collezione> collezioni = new ArrayList<>();
    private Amministratore amministratore;

    public List<Collezione> getCollezioni() {
        return collezioni;
    }

    public void setCollezioni(List<Collezione> collezioni) {
        this.collezioni = collezioni;
    }

    public Amministratore getAmministratore() {
        return amministratore;
    }

    public void setAmministratore(Amministratore amministratore) {
        this.amministratore = amministratore;
    }

    @Override
    public String toString() {
        return super.toString();
    }
}