package com.classes.DAO;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import java.util.ArrayList;
import java.util.List;

import com.classes.DTO.Corrida;
import com.classes.DTO.Campeonato;
import com.classes.DTO.Circuito;
import com.classes.Conexao.Conexao;

public class CorridaDAO {

    final String NOMEDATABELA = "corrida";

    public boolean inserir(Corrida corrida) {

        try {

            Connection conn = Conexao.conectar();

            String sql = "INSERT INTO " + NOMEDATABELA
                    + " (etapa, data_corrida,"
                    + " codigo_campeonato, codigo_circuito)"
                    + " VALUES (?, ?, ?, ?);";

            PreparedStatement ps = conn.prepareStatement(sql);

            ps.setInt(1, corrida.getEtapa());
            ps.setString(2, corrida.getDataCorrida());
            ps.setInt(3, corrida.getCampeonato().getCodigo());
            ps.setInt(4, corrida.getCircuito().getCodigo());

            ps.executeUpdate();

            ps.close();
            conn.close();

            return true;

        } catch (Exception e) {

            e.printStackTrace();

            return false;
        }
    }

    public boolean alterar(Corrida corrida) {

        try {

            Connection conn = Conexao.conectar();

            String sql = "UPDATE " + NOMEDATABELA
                    + " SET etapa = ?, data_corrida = ?,"
                    + " codigo_circuito = ?"
                    + " WHERE codigo = ?;";

            PreparedStatement ps = conn.prepareStatement(sql);

            ps.setInt(1, corrida.getEtapa());
            ps.setString(2, corrida.getDataCorrida());
            ps.setInt(3, corrida.getCircuito().getCodigo());
            ps.setInt(4, corrida.getCodigo());

            int linhas = ps.executeUpdate();

            ps.close();
            conn.close();

            return linhas > 0;

        } catch (Exception e) {

            e.printStackTrace();

            return false;
        }
    }

    public boolean excluir(Corrida corrida) {

        try {

            Connection conn = Conexao.conectar();

            String sql = "DELETE FROM " + NOMEDATABELA
                    + " WHERE codigo = ?;";

            PreparedStatement ps = conn.prepareStatement(sql);

            ps.setInt(1, corrida.getCodigo());

            int linhas = ps.executeUpdate();

            ps.close();
            conn.close();

            return linhas > 0;

        } catch (Exception e) {

            e.printStackTrace();

            return false;
        }
    }

    public Corrida procurarPorCodigo(Corrida corrida) {

        try {

            Connection conn = Conexao.conectar();

            String sql = "SELECT * FROM " + NOMEDATABELA
                    + " WHERE codigo = ?;";

            PreparedStatement ps = conn.prepareStatement(sql);

            ps.setInt(1, corrida.getCodigo());

            ResultSet rs = ps.executeQuery();

            List<Corrida> lista = montarLista(rs);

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

    public Corrida procurarPorEtapaCampeonato(Corrida corrida) {

        try {

            Connection conn = Conexao.conectar();

            String sql = "SELECT * FROM " + NOMEDATABELA
                    + " WHERE etapa = ?"
                    + " AND codigo_campeonato = ?;";

            PreparedStatement ps = conn.prepareStatement(sql);

            ps.setInt(1, corrida.getEtapa());
            ps.setInt(2, corrida.getCampeonato().getCodigo());

            ResultSet rs = ps.executeQuery();

            List<Corrida> lista = montarLista(rs);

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

    public boolean existe(Corrida corrida) {

        try {

            Connection conn = Conexao.conectar();

            String sql = "SELECT * FROM " + NOMEDATABELA
                    + " WHERE etapa = ?"
                    + " AND codigo_campeonato = ?;";

            PreparedStatement ps = conn.prepareStatement(sql);

            ps.setInt(1, corrida.getEtapa());
            ps.setInt(2, corrida.getCampeonato().getCodigo());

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

    public List<Corrida> pesquisarTodos() {

        try {

            Connection conn = Conexao.conectar();

            String sql = "SELECT * FROM " + NOMEDATABELA
                    + " ORDER BY codigo_campeonato, etapa;";

            PreparedStatement ps = conn.prepareStatement(sql);

            ResultSet rs = ps.executeQuery();

            List<Corrida> lista = montarLista(rs);

            rs.close();
            ps.close();
            conn.close();

            return lista;

        } catch (Exception e) {

            e.printStackTrace();

            return null;
        }
    }

    public List<Corrida> pesquisarPorCampeonato(
            Campeonato campeonato) {

        try {

            Connection conn = Conexao.conectar();

            String sql = "SELECT * FROM " + NOMEDATABELA
                    + " WHERE codigo_campeonato = ?"
                    + " ORDER BY etapa;";

            PreparedStatement ps = conn.prepareStatement(sql);

            ps.setInt(1, campeonato.getCodigo());

            ResultSet rs = ps.executeQuery();

            List<Corrida> lista = montarLista(rs);

            rs.close();
            ps.close();
            conn.close();

            return lista;

        } catch (Exception e) {

            e.printStackTrace();

            return null;
        }
    }

    public List<Corrida> montarLista(ResultSet rs) {

        List<Corrida> lista = new ArrayList<Corrida>();

        CampeonatoDAO campeonatoDAO = new CampeonatoDAO();

        CircuitoDAO circuitoDAO = new CircuitoDAO();

        try {

            while (rs.next()) {

                Corrida obj = new Corrida();

                obj.setCodigo(rs.getInt(1));
                obj.setEtapa(rs.getInt(2));
                obj.setDataCorrida(rs.getString(3));

                Campeonato campeonato =
                        new Campeonato(rs.getInt(4));

                campeonato =
                        campeonatoDAO.procurarPorCodigo(campeonato);

                Circuito circuito =
                        new Circuito(rs.getInt(5));

                circuito =
                        circuitoDAO.procurarPorCodigo(circuito);

                if (campeonato == null || circuito == null) {

                    return null;
                }

                obj.setCampeonato(campeonato);
                obj.setCircuito(circuito);

                lista.add(obj);
            }

            return lista;

        } catch (Exception e) {

            e.printStackTrace();

            return null;
        }
    }
}