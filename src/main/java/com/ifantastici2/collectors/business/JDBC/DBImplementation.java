package com.ifantastici2.collectors.business.JDBC;

/** 
 * @author Davide Rossi
 * @author Lemuel Paolini
 */

public class DBImplementation {
    private static final String DB_NAME = "collectors";
    private static final String CONNECTION_STRING = "jdbc:mysql://localhost:3306/" + DB_NAME + "?serverTimezone=Europe/Rome";
    private static final String DB_USER = "collectorsUser";
    private static final String DB_PASSWORD = "collectorsPwd";
    private Connect_JDBC connect = new Connect_JDBC(CONNECTION_STRING, DB_USER, DB_PASSWORD);
    private Query_JDBC queryJdbc;

    public DBImplementation() {
        try {
            queryJdbc = new Query_JDBC(connect.getConnection());
        } catch (Exception e){
            e.printStackTrace();
        }
    }

    public Query_JDBC getImplementation() {
        return queryJdbc;
    }
}