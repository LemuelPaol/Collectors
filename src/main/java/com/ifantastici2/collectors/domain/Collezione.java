package com.ifantastici2.collectors.domain;

import java.util.ArrayList;
import java.util.List;

/** 
 * @author Davide Rossi
 * @author Lemuel Paolini
 */

public class Collezione {
    private Integer id;
    private String nome;
    private Visibilita visibilita;

    private Collezionista collezionista;
    private List<Include> include = new ArrayList<>();

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public Visibilita getVisibilita() {
        return visibilita;
    }

    public void setVisibilita(Visibilita visibilita) {
        this.visibilita = visibilita;
    }

    public Collezionista getCollezionista() {
        return collezionista;
    }

    public void setCollezionista(Collezionista collezionista) {
        this.collezionista = collezionista;
    }

    public List<Include> getInclude() {
        return include;
    }

    public void setInclude(List<Include> include) {
        this.include = include;
    }

    @Override
    public String toString() {
        return nome;
    }
}