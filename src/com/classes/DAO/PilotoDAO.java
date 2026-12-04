package com.classes.DAO;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import java.util.ArrayList;
import java.util.List;

import com.classes.DTO.Piloto;
import com.classes.DTO.Equipe;
import com.classes.Conexao.Conexao;

public class PilotoDAO {

    final String NOMEDATABELA = "piloto";

    public boolean inserir(Piloto piloto) {

        try {

            Connection conn = Conexao.conectar();

            String sql = "INSERT INTO " + NOMEDATABELA
                    + " (nome, numero, codigo_equipe)"
                    + " VALUES (?, ?, ?);";

            PreparedStatement ps = conn.prepareStatement(sql);

            ps.setString(1, piloto.getNome());
            ps.setInt(2, piloto.getNumero());
            ps.setInt(3, piloto.getEquipe().getCodigo());

            ps.executeUpdate();

            ps.close();
            conn.close();

            return true;

        } catch (Exception e) {

            e.printStackTrace();

            return false;
        }
    }

    public boolean alterar(Piloto piloto) {

        try {

            Connection conn = Conexao.conectar();

            String sql = "UPDATE " + NOMEDATABELA
                    + " SET nome = ?, numero = ?,"
                    + " codigo_equipe = ?"
                    + " WHERE codigo = ?;";

            PreparedStatement ps = conn.prepareStatement(sql);

            ps.setString(1, piloto.getNome());
            ps.setInt(2, piloto.getNumero());
            ps.setInt(3, piloto.getEquipe().getCodigo());
            ps.setInt(4, piloto.getCodigo());

            int linhas = ps.executeUpdate();

            ps.close();
            conn.close();

            return linhas > 0;

        } catch (Exception e) {

            e.printStackTrace();

            return false;
        }
    }

    public boolean excluir(Piloto piloto) {

        try {

            Connection conn = Conexao.conectar();

            String sql = "DELETE FROM " + NOMEDATABELA
                    + " WHERE codigo = ?;";

            PreparedStatement ps = conn.prepareStatement(sql);

            ps.setInt(1, piloto.getCodigo());

            int linhas = ps.executeUpdate();

            ps.close();
            conn.close();

            return linhas > 0;

        } catch (Exception e) {

            e.printStackTrace();

            return false;
        }
    }

    public Piloto procurarPorCodigo(Piloto piloto) {

        try {

            Connection conn = Conexao.conectar();

            String sql = "SELECT * FROM " + NOMEDATABELA
                    + " WHERE codigo = ?;";

            PreparedStatement ps = conn.prepareStatement(sql);

            ps.setInt(1, piloto.getCodigo());

            ResultSet rs = ps.executeQuery();

            List<Piloto> lista = montarLista(rs);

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

    public Piloto procurarPorNumero(Piloto piloto) {

        try {

            Connection conn = Conexao.conectar();

            String sql = "SELECT * FROM " + NOMEDATABELA
                    + " WHERE numero = ?;";

            PreparedStatement ps = conn.prepareStatement(sql);

            ps.setInt(1, piloto.getNumero());

            ResultSet rs = ps.executeQuery();

            List<Piloto> lista = montarLista(rs);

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

    public boolean existe(Piloto piloto) {

        try {

            Connection conn = Conexao.conectar();

            String sql = "SELECT * FROM " + NOMEDATABELA
                    + " WHERE numero = ?;";

            PreparedStatement ps = conn.prepareStatement(sql);

            ps.setInt(1, piloto.getNumero());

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

    public List<Piloto> pesquisarTodos() {

        try {

            Connection conn = Conexao.conectar();

            String sql = "SELECT * FROM " + NOMEDATABELA
                    + " ORDER BY codigo;";

            PreparedStatement ps = conn.prepareStatement(sql);

            ResultSet rs = ps.executeQuery();

            List<Piloto> lista = montarLista(rs);

            rs.close();
            ps.close();
            conn.close();

            return lista;

        } catch (Exception e) {

            e.printStackTrace();

            return null;
        }
    }

    public List<Piloto> montarLista(ResultSet rs) {

        List<Piloto> lista = new ArrayList<Piloto>();

        EquipeDAO equipeDAO = new EquipeDAO();

        try {

            while (rs.next()) {

                Piloto obj = new Piloto();

                obj.setCodigo(rs.getInt(1));
                obj.setNome(rs.getString(2));
                obj.setNumero(rs.getInt(3));

                Equipe equipe = new Equipe(rs.getInt(4));

                equipe = equipeDAO.procurarPorCodigo(equipe);

                if (equipe == null) {
                    return null;
                }

                obj.setEquipe(equipe);

                lista.add(obj);
            }

            return lista;

        } catch (Exception e) {

            e.printStackTrace();

            return null;
        }
    }
}
