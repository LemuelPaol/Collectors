package com.ifantastici2.collectors.controller;

/** 
 * @author Davide Rossi
 * @author Lemuel Paolini
 */

public interface DataInitializable<T> {
	default void initializeData(T t) {}
}