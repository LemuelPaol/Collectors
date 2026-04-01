package com.ifantastici2.collectors.business;

/** 
 * @author Davide Rossi
 * @author Lemuel Paolini
 */

public class PersonaNotFoundException extends Exception {
	public PersonaNotFoundException() {
	}

	public PersonaNotFoundException(String message, Throwable cause, boolean enableSuppression, boolean writableStackTrace) {
		super(message, cause, enableSuppression, writableStackTrace);
	}

	public PersonaNotFoundException(String message, Throwable cause) {
		super(message, cause);
	}

	public PersonaNotFoundException(String message) {
		super(message);
	}

	public PersonaNotFoundException(Throwable cause) {
		super(cause);
	}
}
