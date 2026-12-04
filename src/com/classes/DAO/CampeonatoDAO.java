package com.classes.DAO;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import java.util.ArrayList;
import java.util.List;

import com.classes.DTO.Campeonato;
import com.classes.Conexao.Conexao;

public class CampeonatoDAO {

    final String NOMEDATABELA = "campeonato";

    public boolean inserir(Campeonato campeonato) {

        try {

            Connection conn = Conexao.conectar();

            String sql = "INSERT INTO " + NOMEDATABELA
                    + " (descricao, temporada)"
                    + " VALUES (?, ?);";

            PreparedStatement ps = conn.prepareStatement(sql);

            ps.setString(1, campeonato.getDescricao());
            ps.setInt(2, campeonato.getTemporada());

            ps.executeUpdate();

            ps.close();
            conn.close();

            return true;

        } catch (Exception e) {

            e.printStackTrace();

            return false;
        }
    }

    public boolean alterar(Campeonato campeonato) {

        try {

            Connection conn = Conexao.conectar();

            String sql = "UPDATE " + NOMEDATABELA
                    + " SET descricao = ?, temporada = ?"
                    + " WHERE codigo = ?;";

            PreparedStatement ps = conn.prepareStatement(sql);

            ps.setString(1, campeonato.getDescricao());
            ps.setInt(2, campeonato.getTemporada());
            ps.setInt(3, campeonato.getCodigo());

            int linhas = ps.executeUpdate();

            ps.close();
            conn.close();

            return linhas > 0;

        } catch (Exception e) {

            e.printStackTrace();

            return false;
        }
    }

    public boolean excluir(Campeonato campeonato) {

        try {

            Connection conn = Conexao.conectar();

            String sql = "DELETE FROM " + NOMEDATABELA
                    + " WHERE codigo = ?;";

            PreparedStatement ps = conn.prepareStatement(sql);

            ps.setInt(1, campeonato.getCodigo());

            int linhas = ps.executeUpdate();

            ps.close();
            conn.close();

            return linhas > 0;

        } catch (Exception e) {

            e.printStackTrace();

            return false;
        }
    }

    public Campeonato procurarPorCodigo(Campeonato campeonato) {

        try {

            Connection conn = Conexao.conectar();

            String sql = "SELECT * FROM " + NOMEDATABELA
                    + " WHERE codigo = ?;";

            PreparedStatement ps = conn.prepareStatement(sql);

            ps.setInt(1, campeonato.getCodigo());

            ResultSet rs = ps.executeQuery();

            List<Campeonato> lista = montarLista(rs);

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

    public Campeonato procurarPorDescricaoTemporada(
            Campeonato campeonato) {

        try {

            Connection conn = Conexao.conectar();

            String sql = "SELECT * FROM " + NOMEDATABELA
                    + " WHERE descricao = ?"
                    + " AND temporada = ?;";

            PreparedStatement ps = conn.prepareStatement(sql);

            ps.setString(1, campeonato.getDescricao());
            ps.setInt(2, campeonato.getTemporada());

            ResultSet rs = ps.executeQuery();

            List<Campeonato> lista = montarLista(rs);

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

    public boolean existe(Campeonato campeonato) {

        try {

            Connection conn = Conexao.conectar();

            String sql = "SELECT * FROM " + NOMEDATABELA
                    + " WHERE descricao = ?"
                    + " AND temporada = ?;";

            PreparedStatement ps = conn.prepareStatement(sql);

            ps.setString(1, campeonato.getDescricao());
            ps.setInt(2, campeonato.getTemporada());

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

    public List<Campeonato> pesquisarTodos() {

        try {

            Connection conn = Conexao.conectar();

            String sql = "SELECT * FROM " + NOMEDATABELA
                    + " ORDER BY temporada, codigo;";

            PreparedStatement ps = conn.prepareStatement(sql);

            ResultSet rs = ps.executeQuery();

            List<Campeonato> lista = montarLista(rs);

            rs.close();
            ps.close();
            conn.close();

            return lista;

        } catch (Exception e) {

            e.printStackTrace();

            return null;
        }
    }

    public List<Campeonato> montarLista(ResultSet rs) {

        List<Campeonato> lista = new ArrayList<Campeonato>();

        try {

            while (rs.next()) {

                Campeonato obj = new Campeonato();

                obj.setCodigo(rs.getInt(1));
                obj.setDescricao(rs.getString(2));
                obj.setTemporada(rs.getInt(3));

                lista.add(obj);
            }

            return lista;

        } catch (Exception e) {

            e.printStackTrace();

            return null;
        }
    }
}