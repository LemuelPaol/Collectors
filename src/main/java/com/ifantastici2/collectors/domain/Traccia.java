package com.ifantastici2.collectors.domain;

import java.time.LocalTime;

/** 
 * @author Davide Rossi
 * @author Lemuel Paolini
 */

public class Traccia {
    private Integer id;
    private String ISRC;
    private String titolo;
    private LocalTime durata;
    private String testo;

    private Disco disco;

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getISRC() {
        return ISRC;
    }

    public void setISRC(String iSRC) {
        ISRC = iSRC;
    }

    public String getTitolo() {
        return titolo;
    }

    public void setTitolo(String titolo) {
        this.titolo = titolo;
    }

    public LocalTime getDurata() {
        return durata;
    }

    public void setDurata(LocalTime durata) {
        this.durata = durata;
    }

    public String getTesto() {
        return testo;
    }

    public void setTesto(String testo) {
        this.testo = testo;
    }

    public Disco getDisco() {
        return disco;
    }

    public void setDisco(Disco disco) {
        this.disco = disco;
    }
}