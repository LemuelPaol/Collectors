package com.ifantastici2.collectors.domain;

/** 
 * @author Davide Rossi
 * @author Lemuel Paolini
 */

public class Strumento {
    private Integer id;
    private String nome;
    private String estensioneVocale;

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

    public String getEstensioneVocale() {
        return estensioneVocale;
    }

    public void setEstensioneVocale(String estensioneVocale) {
        this.estensioneVocale = estensioneVocale;
    }
}