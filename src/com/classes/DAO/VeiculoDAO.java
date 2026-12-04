package com.classes.DAO;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import java.util.ArrayList;
import java.util.List;

import com.classes.DTO.Veiculo;
import com.classes.DTO.Equipe;
import com.classes.Conexao.Conexao;

public class VeiculoDAO {

    final String NOMEDATABELA = "veiculo";

    public boolean inserir(Veiculo veiculo) {

        try {

            Connection conn = Conexao.conectar();

            String sql = "INSERT INTO " + NOMEDATABELA
                    + " (identificacao, codigo_equipe)"
                    + " VALUES (?, ?);";

            PreparedStatement ps = conn.prepareStatement(sql);

            ps.setString(1, veiculo.getIdentificacao());
            ps.setInt(2, veiculo.getEquipe().getCodigo());

            ps.executeUpdate();

            ps.close();
            conn.close();

            return true;

        } catch (Exception e) {

            e.printStackTrace();

            return false;
        }
    }

    public boolean alterar(Veiculo veiculo) {

        try {

            Connection conn = Conexao.conectar();

            String sql = "UPDATE " + NOMEDATABELA
                    + " SET identificacao = ?"
                    + " WHERE codigo = ?;";

            PreparedStatement ps = conn.prepareStatement(sql);

            ps.setString(1, veiculo.getIdentificacao());
            ps.setInt(2, veiculo.getCodigo());

            int linhas = ps.executeUpdate();

            ps.close();
            conn.close();

            return linhas > 0;

        } catch (Exception e) {

            e.printStackTrace();

            return false;
        }
    }

    public boolean excluir(Veiculo veiculo) {

        try {

            Connection conn = Conexao.conectar();

            String sql = "DELETE FROM " + NOMEDATABELA
                    + " WHERE codigo = ?;";

            PreparedStatement ps = conn.prepareStatement(sql);

            ps.setInt(1, veiculo.getCodigo());

            int linhas = ps.executeUpdate();

            ps.close();
            conn.close();

            return linhas > 0;

        } catch (Exception e) {

            e.printStackTrace();

            return false;
        }
    }

    public Veiculo procurarPorCodigo(Veiculo veiculo) {

        try {

            Connection conn = Conexao.conectar();

            String sql = "SELECT * FROM " + NOMEDATABELA
                    + " WHERE codigo = ?;";

            PreparedStatement ps = conn.prepareStatement(sql);

            ps.setInt(1, veiculo.getCodigo());

            ResultSet rs = ps.executeQuery();

            List<Veiculo> lista = montarLista(rs);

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

    public Veiculo procurarPorIdentificacao(Veiculo veiculo) {

        try {

            Connection conn = Conexao.conectar();

            String sql = "SELECT * FROM " + NOMEDATABELA
                    + " WHERE identificacao = ?"
                    + " AND codigo_equipe = ?;";

            PreparedStatement ps = conn.prepareStatement(sql);

            ps.setString(1, veiculo.getIdentificacao());
            ps.setInt(2, veiculo.getEquipe().getCodigo());

            ResultSet rs = ps.executeQuery();

            List<Veiculo> lista = montarLista(rs);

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

    public boolean existe(Veiculo veiculo) {

        try {

            Connection conn = Conexao.conectar();

            String sql = "SELECT * FROM " + NOMEDATABELA
                    + " WHERE identificacao = ?"
                    + " AND codigo_equipe = ?;";

            PreparedStatement ps = conn.prepareStatement(sql);

            ps.setString(1, veiculo.getIdentificacao());
            ps.setInt(2, veiculo.getEquipe().getCodigo());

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

    public List<Veiculo> pesquisarTodos() {

        try {

            Connection conn = Conexao.conectar();

            String sql = "SELECT * FROM " + NOMEDATABELA
                    + " ORDER BY codigo;";

            PreparedStatement ps = conn.prepareStatement(sql);

            ResultSet rs = ps.executeQuery();

            List<Veiculo> lista = montarLista(rs);

            rs.close();
            ps.close();
            conn.close();

            return lista;

        } catch (Exception e) {

            e.printStackTrace();

            return null;
        }
    }

    public List<Veiculo> montarLista(ResultSet rs) {

        List<Veiculo> lista = new ArrayList<Veiculo>();

        EquipeDAO equipeDAO = new EquipeDAO();

        try {

            while (rs.next()) {

                Veiculo obj = new Veiculo();

                obj.setCodigo(rs.getInt(1));
                obj.setIdentificacao(rs.getString(2));

                Equipe equipe = new Equipe(rs.getInt(3));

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
