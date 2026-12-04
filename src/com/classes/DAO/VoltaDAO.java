package com.classes.DAO;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import java.util.ArrayList;
import java.util.List;

import com.classes.DTO.Volta;
import com.classes.DTO.Resultado;
import com.classes.Conexao.Conexao;

public class VoltaDAO {

    final String NOMEDATABELA = "volta";

    public boolean inserir(Volta volta) {

        try {

            Connection conn = Conexao.conectar();

            String sql = "INSERT INTO " + NOMEDATABELA
                    + " (codigo_resultado, numero, tempo_ms)"
                    + " VALUES (?, ?, ?);";

            PreparedStatement ps = conn.prepareStatement(sql);

            ps.setInt(1, volta.getResultado().getCodigo());
            ps.setInt(2, volta.getNumero());
            ps.setInt(3, volta.getTempoMs());

            ps.executeUpdate();

            ps.close();
            conn.close();

            return true;

        } catch (Exception e) {

            e.printStackTrace();

            return false;
        }
    }

    public boolean alterar(Volta volta) {

        try {

            Connection conn = Conexao.conectar();

            String sql = "UPDATE " + NOMEDATABELA
                    + " SET numero = ?, tempo_ms = ?"
                    + " WHERE codigo = ?;";

            PreparedStatement ps = conn.prepareStatement(sql);

            ps.setInt(1, volta.getNumero());
            ps.setInt(2, volta.getTempoMs());
            ps.setInt(3, volta.getCodigo());

            int linhas = ps.executeUpdate();

            ps.close();
            conn.close();

            return linhas > 0;

        } catch (Exception e) {

            e.printStackTrace();

            return false;
        }
    }

    public boolean excluir(Volta volta) {

        try {

            Connection conn = Conexao.conectar();

            String sql = "DELETE FROM " + NOMEDATABELA
                    + " WHERE codigo = ?;";

            PreparedStatement ps = conn.prepareStatement(sql);

            ps.setInt(1, volta.getCodigo());

            int linhas = ps.executeUpdate();

            ps.close();
            conn.close();

            return linhas > 0;

        } catch (Exception e) {

            e.printStackTrace();

            return false;
        }
    }

    public Volta procurarPorCodigo(Volta volta) {

        try {

            Connection conn = Conexao.conectar();

            String sql = "SELECT * FROM " + NOMEDATABELA
                    + " WHERE codigo = ?;";

            PreparedStatement ps = conn.prepareStatement(sql);

            ps.setInt(1, volta.getCodigo());

            ResultSet rs = ps.executeQuery();

            List<Volta> lista = montarLista(rs);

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

    public Volta procurarPorResultadoNumero(Volta volta) {

        try {

            Connection conn = Conexao.conectar();

            String sql = "SELECT * FROM " + NOMEDATABELA
                    + " WHERE codigo_resultado = ?"
                    + " AND numero = ?;";

            PreparedStatement ps = conn.prepareStatement(sql);

            ps.setInt(1, volta.getResultado().getCodigo());
            ps.setInt(2, volta.getNumero());

            ResultSet rs = ps.executeQuery();

            List<Volta> lista = montarLista(rs);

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

    public boolean existe(Volta volta) {

        try {

            Connection conn = Conexao.conectar();

            String sql = "SELECT * FROM " + NOMEDATABELA
                    + " WHERE codigo_resultado = ?"
                    + " AND numero = ?;";

            PreparedStatement ps = conn.prepareStatement(sql);

            ps.setInt(1, volta.getResultado().getCodigo());
            ps.setInt(2, volta.getNumero());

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

    public List<Volta> pesquisarTodos() {

        try {

            Connection conn = Conexao.conectar();

            String sql = "SELECT * FROM " + NOMEDATABELA
                    + " ORDER BY codigo_resultado, numero;";

            PreparedStatement ps = conn.prepareStatement(sql);

            ResultSet rs = ps.executeQuery();

            List<Volta> lista = montarLista(rs);

            rs.close();
            ps.close();
            conn.close();

            return lista;

        } catch (Exception e) {

            e.printStackTrace();

            return null;
        }
    }

    public List<Volta> pesquisarPorResultado(
            Resultado resultado) {

        try {

            Connection conn = Conexao.conectar();

            String sql = "SELECT * FROM " + NOMEDATABELA
                    + " WHERE codigo_resultado = ?"
                    + " ORDER BY numero;";

            PreparedStatement ps = conn.prepareStatement(sql);

            ps.setInt(1, resultado.getCodigo());

            ResultSet rs = ps.executeQuery();

            List<Volta> lista = montarLista(rs);

            rs.close();
            ps.close();
            conn.close();

            return lista;

        } catch (Exception e) {

            e.printStackTrace();

            return null;
        }
    }

    public List<Volta> montarLista(ResultSet rs) {

        List<Volta> lista = new ArrayList<Volta>();

        ResultadoDAO resultadoDAO = new ResultadoDAO();

        try {

            while (rs.next()) {

                Volta obj = new Volta();

                obj.setCodigo(rs.getInt(1));

                Resultado resultado =
                        new Resultado(rs.getInt(2));

                resultado =
                        resultadoDAO.procurarPorCodigo(resultado);

                if (resultado == null) {
                    return null;
                }

                obj.setResultado(resultado);
                obj.setNumero(rs.getInt(3));
                obj.setTempoMs(rs.getInt(4));

                lista.add(obj);
            }

            return lista;

        } catch (Exception e) {

            e.printStackTrace();

            return null;
        }
    }
}
