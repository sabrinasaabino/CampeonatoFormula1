package com.classes.DAO;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import java.util.ArrayList;
import java.util.List;

import com.classes.DTO.Resultado;
import com.classes.DTO.Corrida;
import com.classes.DTO.Piloto;
import com.classes.DTO.Veiculo;
import com.classes.Conexao.Conexao;

public class ResultadoDAO {

    final String NOMEDATABELA = "resultado";

    public boolean inserir(Resultado resultado) {

        try {

            Connection conn = Conexao.conectar();

            String sql = "INSERT INTO " + NOMEDATABELA
                    + " (codigo_corrida, codigo_piloto,"
                    + " codigo_veiculo, posicao, situacao)"
                    + " VALUES (?, ?, ?, ?, ?);";

            PreparedStatement ps = conn.prepareStatement(sql);

            ps.setInt(1, resultado.getCorrida().getCodigo());
            ps.setInt(2, resultado.getPiloto().getCodigo());
            ps.setInt(3, resultado.getVeiculo().getCodigo());
            ps.setInt(4, resultado.getPosicao());
            ps.setString(5, resultado.getSituacao());

            ps.executeUpdate();

            ps.close();
            conn.close();

            return true;

        } catch (Exception e) {

            e.printStackTrace();

            return false;
        }
    }

    public boolean alterar(Resultado resultado) {

        try {

            Connection conn = Conexao.conectar();

            String sql = "UPDATE " + NOMEDATABELA
                    + " SET posicao = ?, situacao = ?"
                    + " WHERE codigo = ?;";

            PreparedStatement ps = conn.prepareStatement(sql);

            ps.setInt(1, resultado.getPosicao());
            ps.setString(2, resultado.getSituacao());
            ps.setInt(3, resultado.getCodigo());

            int linhas = ps.executeUpdate();

            ps.close();
            conn.close();

            return linhas > 0;

        } catch (Exception e) {

            e.printStackTrace();

            return false;
        }
    }

    public boolean excluir(Resultado resultado) {

        try {

            Connection conn = Conexao.conectar();

            String sql = "DELETE FROM " + NOMEDATABELA
                    + " WHERE codigo = ?;";

            PreparedStatement ps = conn.prepareStatement(sql);

            ps.setInt(1, resultado.getCodigo());

            int linhas = ps.executeUpdate();

            ps.close();
            conn.close();

            return linhas > 0;

        } catch (Exception e) {

            e.printStackTrace();

            return false;
        }
    }

    public Resultado procurarPorCodigo(Resultado resultado) {

        try {

            Connection conn = Conexao.conectar();

            String sql = "SELECT * FROM " + NOMEDATABELA
                    + " WHERE codigo = ?;";

            PreparedStatement ps = conn.prepareStatement(sql);

            ps.setInt(1, resultado.getCodigo());

            ResultSet rs = ps.executeQuery();

            List<Resultado> lista = montarLista(rs);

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

    public Resultado procurarPorCorridaPiloto(
            Resultado resultado) {

        try {

            Connection conn = Conexao.conectar();

            String sql = "SELECT * FROM " + NOMEDATABELA
                    + " WHERE codigo_corrida = ?"
                    + " AND codigo_piloto = ?;";

            PreparedStatement ps = conn.prepareStatement(sql);

            ps.setInt(1, resultado.getCorrida().getCodigo());
            ps.setInt(2, resultado.getPiloto().getCodigo());

            ResultSet rs = ps.executeQuery();

            List<Resultado> lista = montarLista(rs);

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

    public boolean existe(Resultado resultado) {

        try {

            Connection conn = Conexao.conectar();

            String sql = "SELECT * FROM " + NOMEDATABELA
                    + " WHERE codigo_corrida = ?"
                    + " AND codigo_piloto = ?;";

            PreparedStatement ps = conn.prepareStatement(sql);

            ps.setInt(1, resultado.getCorrida().getCodigo());
            ps.setInt(2, resultado.getPiloto().getCodigo());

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

    public List<Resultado> pesquisarTodos() {

        try {

            Connection conn = Conexao.conectar();

            String sql = "SELECT * FROM " + NOMEDATABELA
                    + " ORDER BY codigo_corrida, posicao;";

            PreparedStatement ps = conn.prepareStatement(sql);

            ResultSet rs = ps.executeQuery();

            List<Resultado> lista = montarLista(rs);

            rs.close();
            ps.close();
            conn.close();

            return lista;

        } catch (Exception e) {

            e.printStackTrace();

            return null;
        }
    }

    public List<Resultado> pesquisarPorCorrida(Corrida corrida) {

        try {

            Connection conn = Conexao.conectar();

            String sql = "SELECT * FROM " + NOMEDATABELA
                    + " WHERE codigo_corrida = ?"
                    + " ORDER BY posicao;";

            PreparedStatement ps = conn.prepareStatement(sql);

            ps.setInt(1, corrida.getCodigo());

            ResultSet rs = ps.executeQuery();

            List<Resultado> lista = montarLista(rs);

            rs.close();
            ps.close();
            conn.close();

            return lista;

        } catch (Exception e) {

            e.printStackTrace();

            return null;
        }
    }

    public List<Resultado> montarLista(ResultSet rs) {

        List<Resultado> lista = new ArrayList<Resultado>();

        CorridaDAO corridaDAO = new CorridaDAO();
        PilotoDAO pilotoDAO = new PilotoDAO();
        VeiculoDAO veiculoDAO = new VeiculoDAO();

        try {

            while (rs.next()) {

                Resultado obj = new Resultado();

                obj.setCodigo(rs.getInt(1));

                Corrida corrida = new Corrida(rs.getInt(2));

                corrida = corridaDAO.procurarPorCodigo(corrida);

                Piloto piloto = new Piloto(rs.getInt(3));

                piloto = pilotoDAO.procurarPorCodigo(piloto);

                Veiculo veiculo = new Veiculo(rs.getInt(4));

                veiculo = veiculoDAO.procurarPorCodigo(veiculo);

                if (corrida == null || piloto == null
                        || veiculo == null) {

                    return null;
                }

                obj.setCorrida(corrida);
                obj.setPiloto(piloto);
                obj.setVeiculo(veiculo);

                obj.setPosicao(rs.getInt(5));
                obj.setSituacao(rs.getString(6));

                lista.add(obj);
            }

            return lista;

        } catch (Exception e) {

            e.printStackTrace();

            return null;
        }
    }
}
