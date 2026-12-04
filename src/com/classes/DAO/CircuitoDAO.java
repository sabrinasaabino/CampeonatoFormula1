package com.classes.DAO;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import java.util.ArrayList;
import java.util.List;

import com.classes.DTO.Circuito;
import com.classes.Conexao.Conexao;

public class CircuitoDAO {

    final String NOMEDATABELA = "circuito";

    public boolean inserir(Circuito circuito) {

        try {

            Connection conn = Conexao.conectar();

            String sql = "INSERT INTO " + NOMEDATABELA
                    + " (nome, pais)"
                    + " VALUES (?, ?);";

            PreparedStatement ps = conn.prepareStatement(sql);

            ps.setString(1, circuito.getNome());
            ps.setString(2, circuito.getPais());

            ps.executeUpdate();

            ps.close();
            conn.close();

            return true;

        } catch (Exception e) {

            e.printStackTrace();

            return false;
        }
    }

    public boolean alterar(Circuito circuito) {

        try {

            Connection conn = Conexao.conectar();

            String sql = "UPDATE " + NOMEDATABELA
                    + " SET nome = ?, pais = ?"
                    + " WHERE codigo = ?;";

            PreparedStatement ps = conn.prepareStatement(sql);

            ps.setString(1, circuito.getNome());
            ps.setString(2, circuito.getPais());
            ps.setInt(3, circuito.getCodigo());

            int linhas = ps.executeUpdate();

            ps.close();
            conn.close();

            return linhas > 0;

        } catch (Exception e) {

            e.printStackTrace();

            return false;
        }
    }

    public boolean excluir(Circuito circuito) {

        try {

            Connection conn = Conexao.conectar();

            String sql = "DELETE FROM " + NOMEDATABELA
                    + " WHERE codigo = ?;";

            PreparedStatement ps = conn.prepareStatement(sql);

            ps.setInt(1, circuito.getCodigo());

            int linhas = ps.executeUpdate();

            ps.close();
            conn.close();

            return linhas > 0;

        } catch (Exception e) {

            e.printStackTrace();

            return false;
        }
    }

    public Circuito procurarPorCodigo(Circuito circuito) {

        try {

            Connection conn = Conexao.conectar();

            String sql = "SELECT * FROM " + NOMEDATABELA
                    + " WHERE codigo = ?;";

            PreparedStatement ps = conn.prepareStatement(sql);

            ps.setInt(1, circuito.getCodigo());

            ResultSet rs = ps.executeQuery();

            List<Circuito> lista = montarLista(rs);

            rs.close();
            ps.close();
            conn.close();

            if (lista != null && lista.size() > 0) {

                return lista.get(0);
            }

            return null;

        } catch (Exception e) {

            e.printStackTrace();

            return null;
        }
    }

    public Circuito procurarPorNomePais(Circuito circuito) {

        try {

            Connection conn = Conexao.conectar();

            String sql = "SELECT * FROM " + NOMEDATABELA
                    + " WHERE nome = ?"
                    + " AND pais = ?;";

            PreparedStatement ps = conn.prepareStatement(sql);

            ps.setString(1, circuito.getNome());
            ps.setString(2, circuito.getPais());

            ResultSet rs = ps.executeQuery();

            List<Circuito> lista = montarLista(rs);

            rs.close();
            ps.close();
            conn.close();

            if (lista != null && lista.size() > 0) {

                return lista.get(0);
            }

            return null;

        } catch (Exception e) {

            e.printStackTrace();

            return null;
        }
    }

    public boolean existe(Circuito circuito) {

        try {

            Connection conn = Conexao.conectar();

            String sql = "SELECT * FROM " + NOMEDATABELA
                    + " WHERE nome = ?"
                    + " AND pais = ?;";

            PreparedStatement ps = conn.prepareStatement(sql);

            ps.setString(1, circuito.getNome());
            ps.setString(2, circuito.getPais());

            ResultSet rs = ps.executeQuery();

            boolean encontrou = rs.next();

            rs.close();
            ps.close();
            conn.close();

            return encontrou;

        } catch (Exception e) {

            e.printStackTrace();

            return false;
        }
    }

    public List<Circuito> pesquisarTodos() {

        try {

            Connection conn = Conexao.conectar();

            String sql = "SELECT * FROM " + NOMEDATABELA
                    + " ORDER BY nome, codigo;";

            PreparedStatement ps = conn.prepareStatement(sql);

            ResultSet rs = ps.executeQuery();

            List<Circuito> lista = montarLista(rs);

            rs.close();
            ps.close();
            conn.close();

            return lista;

        } catch (Exception e) {

            e.printStackTrace();

            return null;
        }
    }

    public List<Circuito> montarLista(ResultSet rs) {

        List<Circuito> lista = new ArrayList<Circuito>();

        try {

            while (rs.next()) {

                Circuito obj = new Circuito();

                obj.setCodigo(rs.getInt(1));
                obj.setNome(rs.getString(2));
                obj.setPais(rs.getString(3));

                lista.add(obj);
            }

            return lista;

        } catch (Exception e) {

            e.printStackTrace();

            return null;
        }
    }
}
