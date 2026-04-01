package com.ifantastici2.collectors.domain;

import java.util.ArrayList;
import java.util.List;

/** 
 * @author Davide Rossi
 * @author Lemuel Paolini
 */

public class Disco {
    private Integer id;
    private String titolo;
    private Formato formato;
    private int anno;
    private String barcode;

    private Musicista musicista;
    private Genere genere;
    private List<Immagine> immagini = new ArrayList<>();
    private List<Traccia> tracce = new ArrayList<>();
    private List<Include> include = new ArrayList<>();

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getTitolo() {
        return titolo;
    }

    public void setTitolo(String titolo) {
        this.titolo = titolo;
    }

    public Formato getFormato() {
        return formato;
    }

    public void setFormato(Formato formato) {
        this.formato = formato;
    }

    public int getAnno() {
        return anno;
    }

    public void setAnno(int anno) {
        this.anno = anno;
    }

    public String getBarcode() {
        return barcode;
    }

    public void setBarcode(String barcode) {
        this.barcode = barcode;
    }

    public Musicista getMusicista() {
        return musicista;
    }

    public void setMusicista(Musicista musicista) {
        this.musicista = musicista;
    }

    public Genere getGenere() {
        return genere;
    }

    public void setGenere(Genere genere) {
        this.genere = genere;
    }

    public List<Immagine> getImmagini() {
        return immagini;
    }

    public void setImmagini(List<Immagine> immagini) {
        this.immagini = immagini;
    }

    public List<Traccia> getTracce() {
        return tracce;
    }

    public void setTracce(List<Traccia> tracce) {
        this.tracce = tracce;
    }

    public List<Include> getInclude() {
        return include;
    }

    public void setInclude(List<Include> include) {
        this.include = include;
    }
}