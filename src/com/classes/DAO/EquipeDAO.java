package com.classes.DAO;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import java.util.ArrayList;
import java.util.List;

import com.classes.DTO.Equipe;
import com.classes.Conexao.Conexao;

public class EquipeDAO {

    final String NOMEDATABELA = "equipe";

    public boolean inserir(Equipe equipe) {
        try {
            Connection conn = Conexao.conectar();

            String sql = "INSERT INTO " + NOMEDATABELA
                    + " (descricao) VALUES (?);";

            PreparedStatement ps = conn.prepareStatement(sql);

            ps.setString(1, equipe.getDescricao());

            ps.executeUpdate();

            ps.close();
            conn.close();

            return true;

        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    public boolean alterar(Equipe equipe) {
        try {
            Connection conn = Conexao.conectar();

            String sql = "UPDATE " + NOMEDATABELA
                    + " SET descricao = ? WHERE codigo = ?;";

            PreparedStatement ps = conn.prepareStatement(sql);

            ps.setString(1, equipe.getDescricao());
            ps.setInt(2, equipe.getCodigo());

            int linhas = ps.executeUpdate();

            ps.close();
            conn.close();

            return linhas > 0;

        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    public boolean excluir(Equipe equipe) {
        try {
            Connection conn = Conexao.conectar();

            String sql = "DELETE FROM " + NOMEDATABELA
                    + " WHERE codigo = ?;";

            PreparedStatement ps = conn.prepareStatement(sql);

            ps.setInt(1, equipe.getCodigo());

            int linhas = ps.executeUpdate();

            ps.close();
            conn.close();

            return linhas > 0;

        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    public Equipe procurarPorCodigo(Equipe equipe) {
        try {
            Connection conn = Conexao.conectar();

            String sql = "SELECT * FROM " + NOMEDATABELA
                    + " WHERE codigo = ?;";

            PreparedStatement ps = conn.prepareStatement(sql);

            ps.setInt(1, equipe.getCodigo());

            ResultSet rs = ps.executeQuery();

            Equipe obj = null;

            if (rs.next()) {
                obj = new Equipe();

                obj.setCodigo(rs.getInt(1));
                obj.setDescricao(rs.getString(2));
            }

            rs.close();
            ps.close();
            conn.close();

            return obj;

        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    public Equipe procurarPorDescricao(Equipe equipe) {
        try {
            Connection conn = Conexao.conectar();

            String sql = "SELECT * FROM " + NOMEDATABELA
                    + " WHERE descricao = ?;";

            PreparedStatement ps = conn.prepareStatement(sql);

            ps.setString(1, equipe.getDescricao());

            ResultSet rs = ps.executeQuery();

            Equipe obj = null;

            if (rs.next()) {
                obj = new Equipe();

                obj.setCodigo(rs.getInt(1));
                obj.setDescricao(rs.getString(2));
            }

            rs.close();
            ps.close();
            conn.close();

            return obj;

        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    public boolean existe(Equipe equipe) {
        try {
            Connection conn = Conexao.conectar();

            String sql = "SELECT * FROM " + NOMEDATABELA
                    + " WHERE descricao = ?;";

            PreparedStatement ps = conn.prepareStatement(sql);

            ps.setString(1, equipe.getDescricao());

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

    public List<Equipe> pesquisarTodos() {
        try {
            Connection conn = Conexao.conectar();

            String sql = "SELECT * FROM " + NOMEDATABELA
                    + " ORDER BY codigo;";

            PreparedStatement ps = conn.prepareStatement(sql);

            ResultSet rs = ps.executeQuery();

            List<Equipe> listObj = montarLista(rs);

            rs.close();
            ps.close();
            conn.close();

            return listObj;

        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    public List<Equipe> montarLista(ResultSet rs) {

        List<Equipe> listObj = new ArrayList<Equipe>();

        try {
            while (rs.next()) {

                Equipe obj = new Equipe();

                obj.setCodigo(rs.getInt(1));
                obj.setDescricao(rs.getString(2));

                listObj.add(obj);
            }

            return listObj;

        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }
}
