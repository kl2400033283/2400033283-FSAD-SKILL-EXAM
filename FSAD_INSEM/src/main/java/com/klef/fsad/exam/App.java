package com.klef.fsad.exam;

import java.sql.Connection;
import java.sql.DriverManager;

/**
 * Hello world!
 *
 */
public class App 
{
    public static void main( String[] args )throws Exception
    {
    	 Class.forName("com.mysql.cj.jdbc.Driver");
         Connection cc = DriverManager.getConnection(
             "jdbc:mysql://localhost:3306/fsadexam",
             "root",
             "Brahmani@123"
         );

         if (cc != null) {
             System.out.println("Connected...");
         } else {
             System.out.println("Not connected...");
         }
    }
}
