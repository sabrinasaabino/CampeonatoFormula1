package com.classes.DAO;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import java.util.ArrayList;
import java.util.List;

import com.classes.DTO.Penalidade;
import com.classes.DTO.Resultado;
import com.classes.Conexao.Conexao;

public class PenalidadeDAO {

    final String NOMEDATABELA = "penalidade";

    public boolean inserir(Penalidade penalidade) {

        try {

            Connection conn = Conexao.conectar();

            String sql = "INSERT INTO " + NOMEDATABELA
                    + " (codigo_resultado, descricao, segundos)"
                    + " VALUES (?, ?, ?);";

            PreparedStatement ps = conn.prepareStatement(sql);

            ps.setInt(1, penalidade.getResultado().getCodigo());
            ps.setString(2, penalidade.getDescricao());
            ps.setInt(3, penalidade.getSegundos());

            ps.executeUpdate();

            ps.close();
            conn.close();

            return true;

        } catch (Exception e) {

            e.printStackTrace();

            return false;
        }
    }

    public boolean alterar(Penalidade penalidade) {

        try {

            Connection conn = Conexao.conectar();

            String sql = "UPDATE " + NOMEDATABELA
                    + " SET descricao = ?, segundos = ?"
                    + " WHERE codigo = ?;";

            PreparedStatement ps = conn.prepareStatement(sql);

            ps.setString(1, penalidade.getDescricao());
            ps.setInt(2, penalidade.getSegundos());
            ps.setInt(3, penalidade.getCodigo());

            int linhas = ps.executeUpdate();

            ps.close();
            conn.close();

            return linhas > 0;

        } catch (Exception e) {

            e.printStackTrace();

            return false;
        }
    }

    public boolean excluir(Penalidade penalidade) {

        try {

            Connection conn = Conexao.conectar();

            String sql = "DELETE FROM " + NOMEDATABELA
                    + " WHERE codigo = ?;";

            PreparedStatement ps = conn.prepareStatement(sql);

            ps.setInt(1, penalidade.getCodigo());

            int linhas = ps.executeUpdate();

            ps.close();
            conn.close();

            return linhas > 0;

        } catch (Exception e) {

            e.printStackTrace();

            return false;
        }
    }

    public Penalidade procurarPorCodigo(
            Penalidade penalidade) {

        try {

            Connection conn = Conexao.conectar();

            String sql = "SELECT * FROM " + NOMEDATABELA
                    + " WHERE codigo = ?;";

            PreparedStatement ps = conn.prepareStatement(sql);

            ps.setInt(1, penalidade.getCodigo());

            ResultSet rs = ps.executeQuery();

            List<Penalidade> lista = montarLista(rs);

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

    public boolean existe(Penalidade penalidade) {

        try {

            Connection conn = Conexao.conectar();

            String sql = "SELECT * FROM " + NOMEDATABELA
                    + " WHERE codigo = ?;";

            PreparedStatement ps = conn.prepareStatement(sql);

            ps.setInt(1, penalidade.getCodigo());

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

    public List<Penalidade> pesquisarTodos() {

        try {

            Connection conn = Conexao.conectar();

            String sql = "SELECT * FROM " + NOMEDATABELA
                    + " ORDER BY codigo_resultado, codigo;";

            PreparedStatement ps = conn.prepareStatement(sql);

            ResultSet rs = ps.executeQuery();

            List<Penalidade> lista = montarLista(rs);

            rs.close();
            ps.close();
            conn.close();

            return lista;

        } catch (Exception e) {

            e.printStackTrace();

            return null;
        }
    }

    public List<Penalidade> pesquisarPorResultado(
            Resultado resultado) {

        try {

            Connection conn = Conexao.conectar();

            String sql = "SELECT * FROM " + NOMEDATABELA
                    + " WHERE codigo_resultado = ?"
                    + " ORDER BY codigo;";

            PreparedStatement ps = conn.prepareStatement(sql);

            ps.setInt(1, resultado.getCodigo());

            ResultSet rs = ps.executeQuery();

            List<Penalidade> lista = montarLista(rs);

            rs.close();
            ps.close();
            conn.close();

            return lista;

        } catch (Exception e) {

            e.printStackTrace();

            return null;
        }
    }

    public List<Penalidade> montarLista(ResultSet rs) {

        List<Penalidade> lista = new ArrayList<Penalidade>();

        ResultadoDAO resultadoDAO = new ResultadoDAO();

        try {

            while (rs.next()) {

                Penalidade obj = new Penalidade();

                obj.setCodigo(rs.getInt(1));

                Resultado resultado =
                        new Resultado(rs.getInt(2));

                resultado =
                        resultadoDAO.procurarPorCodigo(resultado);

                if (resultado == null) {
                    return null;
                }

                obj.setResultado(resultado);
                obj.setDescricao(rs.getString(3));
                obj.setSegundos(rs.getInt(4));

                lista.add(obj);
            }

            return lista;

        } catch (Exception e) {

            e.printStackTrace();

            return null;
        }
    }
}