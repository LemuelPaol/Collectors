package com.ifantastici2.collectors.domain;

/** 
 * @author Davide Rossi
 * @author Lemuel Paolini
 */

public class Persona {
    private Integer id;
    private String nickname;
    private String email;

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getNickname() {
        return nickname;
    }

    public void setNickname(String nickname) {
        this.nickname = nickname;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    @Override
    public String toString() {
        return this.nickname + " - " + this.email;
    }
}