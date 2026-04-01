package com.ifantastici2.collectors.business.JDBC;

/** 
 * @author Davide Rossi
 * @author Lemuel Paolini
 */

public class ApplicationException extends Exception {
    public ApplicationException(String message) {
        super(message);
    }

    public ApplicationException(String message, Throwable cause) {
        super(message, cause);
    }
}