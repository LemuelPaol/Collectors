package com.ifantastici2.collectors.domain;

import java.util.ArrayList;
import java.util.List;

/** 
 * @author Davide Rossi
 * @author Lemuel Paolini
 */

public class Genere {
    private Integer id;
    private String nome;

    private List<Disco> dischi = new ArrayList<>();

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

    public List<Disco> getDischi() {
        return dischi;
    }

    public void setDischi(List<Disco> dischi) {
        this.dischi = dischi;
    }

    @Override
    public String toString() {
        return nome;
    }
}