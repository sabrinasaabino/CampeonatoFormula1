package com.classes.Conexao;

import java.sql.DriverManager;
import java.sql.Connection;

public class Conexao {

    final static String NOME_DO_BANCO = "automobilismo";

    public static Connection conectar() {

        try {

            Class.forName("com.mysql.cj.jdbc.Driver");

            String url = "jdbc:mysql://localhost/"
                    + NOME_DO_BANCO;

            return DriverManager.getConnection(
                    url, "root", "@Nicoboco12");

        } catch (Exception e) {

            e.printStackTrace();

            return null;
        }
    }
}
