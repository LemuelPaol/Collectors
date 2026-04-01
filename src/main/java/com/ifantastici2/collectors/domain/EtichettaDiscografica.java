package com.ifantastici2.collectors.domain;

/** 
 * @author Davide Rossi
 * @author Lemuel Paolini
 */

public class EtichettaDiscografica {
    private Integer id;
    private long pIVA;
    private String nome;
    private String fondatore;
    private int annoFondazione;
    private int annoChiusura;

    private Amministratore amministratore;

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public long getpIVA() {
        return pIVA;
    }

    public void setpIVA(long pIVA) {
        this.pIVA = pIVA;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getFondatore() {
        return fondatore;
    }

    public void setFondatore(String fondatore) {
        this.fondatore = fondatore;
    }

    public int getAnnoFondazione() {
        return annoFondazione;
    }

    public void setAnnoFondazione(int annoFondazione) {
        this.annoFondazione = annoFondazione;
    }

    public int getAnnoChiusura() {
        return annoChiusura;
    }

    public void setAnnoChiusura(int annoChiusura) {
        this.annoChiusura = annoChiusura;
    }

    public Amministratore getAmministratore() {
        return amministratore;
    }

    public void setAmministratore(Amministratore amministratore) {
        this.amministratore = amministratore;
    }

    @Override
    public String toString() {
        return nome;
    }
}