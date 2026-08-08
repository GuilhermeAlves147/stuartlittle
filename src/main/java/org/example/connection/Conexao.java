package org.example.connection;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class Conexao {

    private static final String url = "jdbc:mysql://localhost:3306/produtos";
    private static final String user="root";
    private static final String password="SENHAFODA";

    private static Connection conn;

    public static Connection getConnection(){
        try {
            if (conn == null) {
                conn = DriverManager.getConnection(url, user, password);
                return conn;
            }else{
                return conn;
            }
        }catch (SQLException e) {
            throw new RuntimeException(e);
            }
        }
    }

