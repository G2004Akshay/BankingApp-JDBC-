package org.example;

import java.sql.*;

public class Jdbc {
    static Connection getConnection() throws Exception{
        String url="jdbc:mysql://localhost:3306/bank";
        String username="root";
        String password="9080";
        Connection con=DriverManager.getConnection(url,username,password);
        return con;
    }
}
