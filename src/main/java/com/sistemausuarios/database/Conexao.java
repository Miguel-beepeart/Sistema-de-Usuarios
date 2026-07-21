package com.sistemausuarios.database;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class Conexao {

    private static final String URL =
            System.getenv().getOrDefault(
                    "DATABASE_URL",
                    "jdbc:sqlite:banco.db"
            );

    private Conexao() {

    }

    public static Connection conectar() throws SQLException {

        return DriverManager.getConnection(URL);
    }
}