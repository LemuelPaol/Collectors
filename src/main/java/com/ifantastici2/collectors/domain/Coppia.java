package com.ifantastici2.collectors.domain;

/** 
 * @author Davide Rossi
 * @author Lemuel Paolini
 */

public class Coppia<F, S> {
    private F primo;
    private S secondo;

    public F getPrimo() {
        return primo;
    }

    public void setPrimo(F primo) {
        this.primo = primo;
    }

    public S getSecondo() {
        return secondo;
    }

    public void setSecondo(S secondo) {
        this.secondo = secondo;
    }
}