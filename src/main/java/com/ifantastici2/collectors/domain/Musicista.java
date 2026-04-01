package com.ifantastici2.collectors.domain;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/** 
 * @author Davide Rossi
 * @author Lemuel Paolini
 */

public class Musicista extends Persona {
    private long pIVA;
    private String nome;
    private String cognome;
    private LocalDate dataNascita;
    private String luogoNascita;
    private Set<String> tipo = new HashSet<>();

    private InfoMusicista info;
    private Amministratore amministratore;
    private List<Disco> dischi = new ArrayList<>();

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

    public String getCognome() {
        return cognome;
    }

    public void setCognome(String cognome) {
        this.cognome = cognome;
    }

    public LocalDate getDataNascita() {
        return dataNascita;
    }

    public void setDataNascita(LocalDate dataNascita) {
        this.dataNascita = dataNascita;
    }

    public String getLuogoNascita() {
        return luogoNascita;
    }

    public void setLuogoNascita(String luogoNascita) {
        this.luogoNascita = luogoNascita;
    }

    public Set<String> getTipo() {
        return tipo;
    }

    public void setTipo(Set<String> tipo) {
        this.tipo = tipo;
    }

    public InfoMusicista getInfo() {
        return info;
    }

    public void setInfo(InfoMusicista info) {
        this.info = info;
    }

    public Amministratore getAmministratore() {
        return amministratore;
    }

    public void setAmministratore(Amministratore amministratore) {
        this.amministratore = amministratore;
    }

    public List<Disco> getDischi() {
        return dischi;
    }

    public void setDischi(List<Disco> dischi) {
        this.dischi = dischi;
    }

    @Override
    public String toString() {
        return this.info.getNomeArte();
    }
}