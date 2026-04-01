package com.ifantastici2.collectors.domain;

/** 
 * @author Davide Rossi
 * @author Lemuel Paolini
 */

public class Include {
    private Collezione collezione;
    private Disco disco;
    
    private int numeroDoppioni;
    private Stato stato;

    public Collezione getCollezione() {
        return collezione;
    }

    public void setCollezione(Collezione collezione) {
        this.collezione = collezione;
    }

    public Disco getDisco() {
        return disco;
    }

    public void setDisco(Disco disco) {
        this.disco = disco;
    }

    public int getNumeroDoppioni() {
        return numeroDoppioni;
    }

    public void setNumeroDoppioni(int numeroDoppioni) {
        this.numeroDoppioni = numeroDoppioni;
    }

    public Stato getStato() {
        return stato;
    }

    public void setStato(Stato stato) {
        this.stato = stato;
    }
}