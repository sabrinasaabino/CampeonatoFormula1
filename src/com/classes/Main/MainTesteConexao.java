package com.classes.Main;

import java.sql.Connection;
import com.classes.Conexao.Conexao;

public class MainTesteConexao {

    public static void main(String[] args) {

        Connection conn = Conexao.conectar();

        System.out.println("     --TESTE DE CONEXAO--");
        System.out.println(" ");

        if (conn != null) {

            System.out.println("Conexao realizada com sucesso!");
            System.out.println("Banco de dados: automobilismo");

            try {

                conn.close();

                System.out.println("Conexao encerrada.");

            } catch (Exception e) {

                e.printStackTrace();
            }

        } else {

            System.out.println("Erro ao conectar ao banco.");
        }

    }
}
