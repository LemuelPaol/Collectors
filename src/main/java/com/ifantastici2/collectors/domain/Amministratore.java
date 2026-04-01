package com.ifantastici2.collectors.domain;

import java.util.ArrayList;
import java.util.List;

/** 
 * @author Davide Rossi
 * @author Lemuel Paolini
 */

public class Amministratore extends Persona {
    private String username;
    private String password;

    private List<Collezionista> collezionisti = new ArrayList<>();
    private List<Musicista> musicisti = new ArrayList<>();
    private List<EtichettaDiscografica> etichetteDiscografiche = new ArrayList<>();

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public List<Collezionista> getCollezionisti() {
        return collezionisti;
    }

    public void setCollezionisti(List<Collezionista> collezionisti) {
        this.collezionisti = collezionisti;
    }

    public List<Musicista> getMusicisti() {
        return musicisti;
    }

    public void setMusicisti(List<Musicista> musicisti) {
        this.musicisti = musicisti;
    }

    public List<EtichettaDiscografica> getEtichetteDiscografiche() {
        return etichetteDiscografiche;
    }

    public void setEtichetteDiscografiche(List<EtichettaDiscografica> etichetteDiscografiche) {
        this.etichetteDiscografiche = etichetteDiscografiche;
    }
}