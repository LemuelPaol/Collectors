package com.ifantastici2.collectors.business;

import com.ifantastici2.collectors.business.JDBC.DBImplementation;
import com.ifantastici2.collectors.business.JDBC.Query_JDBC;

/** 
 * @author Davide Rossi
 * @author Lemuel Paolini
 */

public abstract class BusinessFactory {
    private static DBImplementation dbImplementation = new DBImplementation();

    public static Query_JDBC getImplementation() {
        return dbImplementation.getImplementation();
    }
}