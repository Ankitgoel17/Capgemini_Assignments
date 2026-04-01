package org.example;

import java.sql.Connection;

public class Main {
    public static void main(String[] args) {

        Connection con = DBConnection.getConnection();

        if (con != null) {
            System.out.println("Connected successfully!");

            // Step 1: Create table (run only once)
            DBConnection.createTable("person");

            // Step 2: Create Person object
            Person p = new Person("Ankush", "Dhiman", 22);

            // Step 3: Insert data
            DBConnection.insertPerson(p);

            // Step 4: Close connection
            DBConnection.closeConnection();

        } else {
            System.out.println("Connection failed!");
        }
    }
}